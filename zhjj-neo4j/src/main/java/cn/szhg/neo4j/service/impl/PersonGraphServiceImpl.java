package cn.szhg.neo4j.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.Relation;
import cn.szhg.api.neo4j.response.data.RelationLine;
import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.neo4j.domain.constant.Neo4jConstant;
import cn.szhg.neo4j.domain.entity.PersonRelationShip;
import cn.szhg.neo4j.domain.enums.RelationTypeEnums;
import cn.szhg.neo4j.service.PersonGraphService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.neo4j.driver.Record;
import org.neo4j.driver.*;
import org.neo4j.driver.types.Node;
import org.neo4j.driver.types.Relationship;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 人员关系图服务实现
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Service
@RequiredArgsConstructor
public class PersonGraphServiceImpl implements PersonGraphService {

    private final ExecutorService executorService = Executors.newCachedThreadPool();

    private final Driver neo4jDriver;

    private final MinioFacadeService minioFacadeService;

    @Override
    public RelationNum getRelationNum(String code) {
        // 创建所有异步任务
        List<CompletableFuture<Integer>> futures = Arrays.stream(RelationTypeEnums.values())
                .map(type -> CompletableFuture
                        .supplyAsync(() -> getRelationNumByCode(code, type), executorService)
                        .exceptionally(ex -> 0)
                )
                .toList();

        // 等待所有任务完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // 获取结果
        Map<RelationTypeEnums, Integer> resultMap = new HashMap<>();
        RelationTypeEnums[] types = RelationTypeEnums.values();
        for (int i = 0; i < futures.size(); i++) {
            resultMap.put(types[i], futures.get(i).join());
        }

        // 构造返回对象
        RelationNum result = new RelationNum();
        result.setClassMate(resultMap.get(RelationTypeEnums.CLASSMATE));
        result.setColleague(resultMap.get(RelationTypeEnums.COLLEAGUE));
        result.setRelatives(resultMap.get(RelationTypeEnums.RELATIVE));
        result.setFellowTownsmen(resultMap.get(RelationTypeEnums.FELLOWTOWNSMAN));
        result.setSameManner(resultMap.get(RelationTypeEnums.SAME_MANNER));

        return result;
    }

    @Override
    public Atlas getClassMateInfo(String code) {
        String cql = String.format(Neo4jConstant.RELATION_QUERY_INFO, RelationTypeEnums.CLASSMATE.getRelation(), code, code);
        Result result = runCql(cql);
        return processQueryResult(result, code, RelationTypeEnums.CLASSMATE.getRelation());
    }

    @Override
    public Atlas getTownsmenInfo(String code) {
        String cql = String.format(Neo4jConstant.RELATION_QUERY_INFO, RelationTypeEnums.FELLOWTOWNSMAN.getRelation(), code, code);
        Result result = runCql(cql);
        return processQueryResult(result, code, RelationTypeEnums.FELLOWTOWNSMAN.getRelation());
    }

    @Override
    public Atlas getSameMannerInfo(String code) {
        String cql = String.format(Neo4jConstant.RELATION_QUERY_INFO, RelationTypeEnums.SAME_MANNER.getRelation(), code, code);
        Result result = runCql(cql);
        return processQueryResult(result, code, RelationTypeEnums.SAME_MANNER.getRelation());
    }

    @Override
    public Atlas getRelativesInfo(String code) {
        String cql = String.format(Neo4jConstant.RELATION_QUERY_INFO, RelationTypeEnums.RELATIVE.getRelation(), code, code);
        Result result = runCql(cql);
        return processQueryResult(result, code, RelationTypeEnums.RELATIVE.getRelation());
    }

    @Override
    public Atlas getColleagueUnit(String code) {
        //       获取 code所有信息
        String mainCql = String.format(Neo4jConstant.PERSON_INFO_QUERY, code);
        Result mainResult = runCql(mainCql);
        Relation mainPerson = new Relation();
        while (mainResult.hasNext()) {
            Record record = mainResult.next();
            for (Value value : record.values()) {
                Node node = value.asNode();
                mainPerson = processMainPersonNode(node, code);
            }
        }
//        获取 单位信息
        String unitCql = String.format(Neo4jConstant.COLLEAGUE_UNIT_QUERY, code, Neo4jConstant.EXCLUDE_DEPARTMENT_TRAINING, code);
        Result unitResult = runCql(unitCql);
        List<Relation> unitRelations = new ArrayList<>();
        List<RelationLine> relationLines = new ArrayList<>();
        while (unitResult.hasNext()) {
            Record record = unitResult.next();
            for (Value value : record.values()) {
                Node node = value.asNode();
                Relation relation = processDepartmentNode(node);
                String id = relation.getId();
                if(StrUtil.isNotBlank(id) && id.split(Neo4jConstant.SEPARATOR).length < 3) {
                    continue;
                }
                unitRelations.add(relation);
                RelationLine relationLine = new RelationLine(Neo4jConstant.COLLEGE_UNIT, code, id);
                relationLines.add(relationLine);
            }
        }
        List<Relation> relations = new ArrayList<>();
        relations.add(mainPerson);
        relations.addAll(unitRelations);
        return new Atlas(relations, relationLines);
    }

    @Override
    public Atlas getColleagueInfoByUnitId(String code, String unitId) {
        //       获取 同事所有信息
        String colleagueCql = String.format(Neo4jConstant.COLLEAGUE_INFO_QUERY, code, code, unitId);
        Result colleagueResult = runCql(colleagueCql);
        Relation mainUnit = new Relation();
        mainUnit.setName(unitId);
        mainUnit.setId(unitId);
        mainUnit.setType(Neo4jConstant.RELATION_TYPE_UNIT);
        List<Relation> colleagueRelations = new ArrayList<>();
        List<RelationLine> relationLines = new ArrayList<>();
        while (colleagueResult.hasNext()) {
            Record record = colleagueResult.next();
            for (Value value : record.values()) {
                Node node = value.asNode();
                Relation relation = processPersonNode(node, code, RelationTypeEnums.COLLEAGUE.getRelation());
                colleagueRelations.add(relation);
                RelationLine relationLine = new RelationLine(RelationTypeEnums.COLLEAGUE.getRelation(), unitId, relation.getId());
                relationLines.add(relationLine);
            }
        }
        List<Relation> relations = new ArrayList<>();
        relations.add(mainUnit);
        relations.addAll(colleagueRelations);
        return new Atlas(relations, relationLines);
     }


    private Integer getRelationNumByCode(String code, RelationTypeEnums relationName) {
        String cql = String.format(Neo4jConstant.RELATION_COUNT_QUERY_TEMPLATE, relationName.getRelation(), code,  code);
        Result result = runCql(cql);
        return result == null ? 0 : result.list().size();
    }

    /**
     * 执行cql语句
     */
    private Result runCql(String cql){
        Session session = neo4jDriver.session();
        return session.run(cql);
    }

    /**
     * 关员关系图谱连线
     */
    protected List<RelationLine> getRelationLines(HashMap<Long, Relation> mapPerson, Collection<PersonRelationShip> personRelationShip) {
        Iterator<PersonRelationShip> iterator = personRelationShip.iterator();
        List<RelationLine> lines = new ArrayList<>();
        while (iterator.hasNext()) {
            PersonRelationShip relationShip = iterator.next();
            RelationLine relationLine = new RelationLine(relationShip.getRelationDesc(),
                    mapPerson.get(relationShip.getSourceId()).getId(), mapPerson.get(relationShip.getTargetId()).getId());
            lines.add(relationLine);
        }
        return lines;
    }

    private String getImageAddr() {
        return Neo4jConstant.PROTOCOL_HTTP + Neo4jConstant.DEFAULT_IMAGE_IP + Neo4jConstant.SEPARATOR + Neo4jConstant.MINIO_BUCKET_NAME + Neo4jConstant.SEPARATOR + Neo4jConstant.IMAGE_URI;
    }

    /**
     * 处理关系节点数据，创建PersonRelationShip对象
     */
    private PersonRelationShip processRelationshipNode(Relationship relationship) {
        Map<String, Object> map = relationship.asMap();
        PersonRelationShip personRelationShip = new PersonRelationShip();
        personRelationShip.setId(relationship.id());
        personRelationShip.setRelationDesc(map.containsKey(Neo4jConstant.FIELD_RELATION_DESC) ? map.get(Neo4jConstant.FIELD_RELATION_DESC).toString() : "");
        personRelationShip.setSourceId(relationship.startNodeId());
        personRelationShip.setTargetId(relationship.endNodeId());
        return personRelationShip;
    }

    /**
     * 处理人员节点数据，创建Relation对象
     */
    private Relation processPersonNode(Node node, String code, String relationName) {
        Map<String, Object> map = node.asMap();
        Relation relation = new Relation();
        
        relation.setName(map.containsKey(Neo4jConstant.FIELD_NAME) ? map.get(Neo4jConstant.FIELD_NAME).toString() : Neo4jConstant.DEFAULT_VALUE_NOT_FOUND);
        relation.setGender(map.containsKey(Neo4jConstant.FIELD_GENDER) ? map.get(Neo4jConstant.FIELD_GENDER).toString() : Neo4jConstant.DEFAULT_VALUE_NOT_FOUND);
        
        if (map.containsKey(Neo4jConstant.FIELD_CODE)) {
            String nodeCode = map.get(Neo4jConstant.FIELD_CODE).toString();
            relation.setId(nodeCode);
            if (code.equals(nodeCode)) {
                relation.setRelationName(null);
                relation.setClickEnable(false);
            } else {
                relation.setRelationName(relationName);
                relation.setClickEnable(true);
            }
            String avatar = getImageAddr();
            Boolean data = minioFacadeService.isExist(Neo4jConstant.MINIO_BUCKET_NAME, nodeCode + Neo4jConstant.IMAGE_PATH_SUFFIX, Neo4jConstant.IMAGE_URI).getData();
            if(data) {
                avatar += nodeCode;
            } else {
                avatar += Neo4jConstant.DEFAULT_IMAGE_CODE;
            }
            avatar += Neo4jConstant.IMAGE_PATH_SUFFIX;
            relation.setAvatar(avatar);
        } else {
            relation.setId(Neo4jConstant.DEFAULT_VALUE_NOT_FOUND);
            relation.setAvatar(getImageAddr() + Neo4jConstant.DEFAULT_IMAGE_CODE + Neo4jConstant.IMAGE_PATH_SUFFIX);
            relation.setRelationName(null);
            relation.setClickEnable(false);
        }
        relation.setType(Neo4jConstant.RELATION_TYPE_PERSON);
        
        return relation;
    }

    /**
     * 处理单个人员节点，创建主人员Relation对象
     */
    private Relation processMainPersonNode(Node node, String code) {
        Map<String, Object> map = node.asMap();
        Relation mainPerson = new Relation();
        
        mainPerson.setId(map.get(Neo4jConstant.FIELD_CODE) == null ? "" : map.get(Neo4jConstant.FIELD_CODE).toString());
        mainPerson.setName(map.get(Neo4jConstant.FIELD_NAME) == null ? "" : map.get(Neo4jConstant.FIELD_NAME).toString());
        mainPerson.setRelationName(code.equals(map.get(Neo4jConstant.FIELD_CODE)) ? null : Neo4jConstant.COLLEGE_UNIT);
        mainPerson.setGender(map.get(Neo4jConstant.FIELD_GENDER) == null ? Neo4jConstant.DEFAULT_GENDER : map.get(Neo4jConstant.FIELD_GENDER).toString());
        mainPerson.setClickEnable(!code.equals(map.get(Neo4jConstant.FIELD_CODE)));
        mainPerson.setType(Neo4jConstant.RELATION_TYPE_PERSON);

        String avatar = getImageAddr();
        if(minioFacadeService.isExist(Neo4jConstant.MINIO_BUCKET_NAME, map.get(Neo4jConstant.FIELD_CODE) + Neo4jConstant.IMAGE_PATH_SUFFIX, Neo4jConstant.IMAGE_URI).getData()) {
            avatar += map.get(Neo4jConstant.FIELD_CODE);
        } else {
            avatar += Neo4jConstant.DEFAULT_IMAGE_CODE;
        }
        avatar += Neo4jConstant.IMAGE_PATH_SUFFIX;
        mainPerson.setAvatar(avatar);
        
        return mainPerson;
    }

    /**
     * 处理部门节点，创建部门关系UnitRelation对象
     */
    private Relation processDepartmentNode(Node node) {
        Map<String, Object> map = node.asMap();
        String departmentName = map.get(Neo4jConstant.FIELD_DEPARTMENT) == null ? "" : map.get(Neo4jConstant.FIELD_DEPARTMENT).toString();
        
        Relation relation = new Relation();
        relation.setId(departmentName);
        relation.setName(departmentName);
        relation.setRelationName(Neo4jConstant.COLLEGE_UNIT);
        relation.setType(Neo4jConstant.RELATION_TYPE_UNIT);
        
        return relation;
    }

    /**
     * 处理Neo4j查询结果，提取人员关系和连接关系
     */
    private Atlas processQueryResult(Result result, String code, String relationName) {
        if (result == null) {
            return new Atlas(new ArrayList<>(), new ArrayList<>());
        }

        HashMap<Long, Relation> mapPerson = new HashMap<>();
        HashMap<Long, PersonRelationShip> mapPersonRelationShip = new HashMap<>();

        while (result.hasNext()) {
            Record record = result.next();
            for (Value value : record.values()) {
                if (StringUtils.equals(value.type().name(), Neo4jConstant.NODE_TYPE_RELATIONSHIP)) {
                    Relationship relationship = value.asRelationship();
                    PersonRelationShip personRelationShip = processRelationshipNode(relationship);
                    mapPersonRelationShip.putIfAbsent(personRelationShip.getId(), personRelationShip);
                } else {
                    Node node = value.asNode();
                    Relation relation = processPersonNode(node, code, relationName);
                    mapPerson.putIfAbsent(node.id(), relation);
                }
            }
        }
        List<Relation> objectList = new ArrayList<>(mapPerson.values());
        List<RelationLine> lineList = getRelationLines(mapPerson, mapPersonRelationShip.values());
        return new Atlas(objectList, lineList);
    }

}