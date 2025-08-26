package cn.szhg.neo4j.service.impl;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.neo4j.domain.constant.Neo4jConstant;
import cn.szhg.neo4j.domain.dto.PersonDto;
import cn.szhg.neo4j.domain.enums.RelationTypeEnums;
import cn.szhg.neo4j.service.PersonGraphService;
import cn.szhg.neo4j.vo.GraphNodeVo;
import cn.szhg.neo4j.vo.GraphRelationshipVo;
import cn.szhg.neo4j.vo.PersonGraphVo;
import lombok.RequiredArgsConstructor;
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
    
    @Override
    public Long createPerson(PersonDto personDto) {
        String cypher = """
            CREATE (p:Person {
                name: $name,
                idCard: $idCard,
                department: $department,
                position: $position,
                email: $email,
                phone: $phone
            })
            RETURN id(p) as personId
            """;
        
        Map<String, Object> parameters = Map.of(
            "name", personDto.getName(),
            "idCard", personDto.getIdCard(),
            "department", personDto.getDepartment(),
            "position", personDto.getPosition(),
            "email", personDto.getEmail() != null ? personDto.getEmail() : "",
            "phone", personDto.getPhone() != null ? personDto.getPhone() : ""
        );
        
        try (Session session = neo4jDriver.session()) {
            return session.executeWrite(tx -> {
                Result result = tx.run(cypher, parameters);
                if (result.hasNext()) {
                    return result.next().get("personId").asLong();
                }
                return null;
            });
        }
    }
    
    @Override
    public Boolean updatePerson(Long personId, PersonDto personDto) {
        String cypher = """
            MATCH (p:Person)
            WHERE id(p) = $personId
            SET p.name = $name,
                p.idCard = $idCard,
                p.department = $department,
                p.position = $position,
                p.email = $email,
                p.phone = $phone
            """;
        
        Map<String, Object> parameters = Map.of(
            "personId", personId,
            "name", personDto.getName(),
            "idCard", personDto.getIdCard(),
            "department", personDto.getDepartment(),
            "position", personDto.getPosition(),
            "email", personDto.getEmail() != null ? personDto.getEmail() : "",
            "phone", personDto.getPhone() != null ? personDto.getPhone() : ""
        );
        
        try (Session session = neo4jDriver.session()) {
            session.executeWrite(tx -> {
                tx.run(cypher, parameters);
                return true;
            });
        }
        return true;
    }
    
    @Override
    public Boolean deletePerson(Long personId) {
        String cypher = "MATCH (p:Person) WHERE id(p) = $personId DETACH DELETE p";
        Map<String, Object> parameters = Map.of("personId", personId);
        
        try (Session session = neo4jDriver.session()) {
            session.executeWrite(tx -> {
                tx.run(cypher, parameters);
                return true;
            });
        }
        return true;
    }
    
    @Override
    public PersonGraphVo findPersonByName(String name) {
        String cypher = """
            MATCH (p:Person {name: $name})
            OPTIONAL MATCH (p)-[r]-(related:Person)
            RETURN p, collect(DISTINCT related) as relatedPersons,
                   collect(DISTINCT r) as relationships,
                   size((p)--()) as totalConnections
           """;
        
        Map<String, Object> parameters = Map.of("name", name);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                if (result.hasNext()) {
                    Record record = result.next();
                    return buildPersonGraphVo(record);
                }
                return null;
            });
        }
    }
    
    @Override
    public PersonGraphVo findPersonByIdCard(String idCard) {
        String cypher = """
            MATCH (p:Person {idCard: $idCard})
            OPTIONAL MATCH (p)-[r]-(related:Person)
            RETURN p, collect(DISTINCT related) as relatedPersons,
                   collect(DISTINCT r) as relationships,
                   size((p)--()) as totalConnections
            """;
        
        Map<String, Object> parameters = Map.of("idCard", idCard);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                if (result.hasNext()) {
                    Record record = result.next();
                    return buildPersonGraphVo(record);
                }
                return null;
            });
        }
    }
    
    @Override
    public PersonGraphVo findPersonNetwork(Long personId, Integer depth) {
        String cypher = String.format("""
            MATCH (p:Person)
            WHERE id(p) = $personId
            OPTIONAL MATCH (p)-[r*1..%d]-(related:Person)
            RETURN p, collect(DISTINCT related) as relatedPersons,
                   size((p)--()) as totalConnections
            """, depth);
        
        Map<String, Object> parameters = Map.of("personId", personId);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                if (result.hasNext()) {
                    Record record = result.next();
                    return buildPersonGraphVo(record);
                }
                return null;
            });
        }
    }
    
    @Override
    public List<PersonGraphVo> findRelationshipPath(Long person1Id, Long person2Id) {
        String cypher = """
            MATCH (p1:Person), (p2:Person)
            WHERE id(p1) = $person1Id AND id(p2) = $person2Id
            MATCH path = shortestPath((p1)-[*]-(p2))
            UNWIND nodes(path) as node
            RETURN node
            """;
        
        Map<String, Object> parameters = Map.of(
            "person1Id", person1Id,
            "person2Id", person2Id
        );
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                List<PersonGraphVo> path = new ArrayList<>();
                while (result.hasNext()) {
                    Node node = result.next().get("node").asNode();
                    PersonGraphVo personVo = new PersonGraphVo();
                    personVo.setPerson(convertNodeToVo(node));
                    path.add(personVo);
                }
                return path;
            });
        }
    }
    
    @Override
    public List<PersonGraphVo> findPersonsByDepartment(String department) {
        String cypher = """
            MATCH (p:Person {department: $department})
            OPTIONAL MATCH (p)-[r]-(related:Person)
            RETURN p, collect(DISTINCT related) as relatedPersons,
                   collect(DISTINCT r) as relationships,
                   size((p)--()) as totalConnections
            """;
        
        Map<String, Object> parameters = Map.of("department", department);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                List<PersonGraphVo> persons = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    persons.add(buildPersonGraphVo(record));
                }
                return persons;
            });
        }
    }
    
    @Override
    public Boolean createPersonRelationship(Long person1Id, Long person2Id, String relationshipType) {
        String cypher = """
            MATCH (p1:Person), (p2:Person)
            WHERE id(p1) = $person1Id AND id(p2) = $person2Id
            CREATE (p1)-[r:%s]->(p2)
            """.formatted(relationshipType);
        
        Map<String, Object> parameters = Map.of(
            "person1Id", person1Id,
            "person2Id", person2Id
        );
        
        try (Session session = neo4jDriver.session()) {
            session.executeWrite(tx -> {
                tx.run(cypher, parameters);
                return true;
            });
        }
        return true;
    }
    
    @Override
    public List<PersonGraphVo> analyzePersonInfluence(Integer limit) {
        String cypher = """
            MATCH (p:Person)
            WITH p, size((p)--()) as connections
            ORDER BY connections DESC
            LIMIT $limit
            OPTIONAL MATCH (p)-[r]-(related:Person)
            RETURN p, collect(DISTINCT related) as relatedPersons,
                   collect(DISTINCT r) as relationships,
                   connections as totalConnections
            """;
        
        Map<String, Object> parameters = Map.of("limit", limit);
        
        try (Session session = neo4jDriver.session()) {
            return session.executeRead(tx -> {
                Result result = tx.run(cypher, parameters);
                List<PersonGraphVo> influential = new ArrayList<>();
                while (result.hasNext()) {
                    Record record = result.next();
                    influential.add(buildPersonGraphVo(record));
                }
                return influential;
            });
        }
    }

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

    private Integer getRelationNumByCode(String code, RelationTypeEnums relationName) {
        //开启session
        Session session = neo4jDriver.session();
        String cql = String.format(Neo4jConstant.RELATION_COUNT_QUERY_TEMPLATE, relationName.getRelation(), code,  code);
        Result result = session.run(cql);
        Record record = result.single();
        return record.get("count").asInt();
    }

    /**
     * 构建PersonGraphVo
     */
    private PersonGraphVo buildPersonGraphVo(Record record) {
        PersonGraphVo vo = new PersonGraphVo();

        // 设置主要人员信息
        Node person = record.get("p").asNode();
        vo.setPerson(convertNodeToVo(person));

        // 设置关联人员
        List<GraphNodeVo> relatedPersons = new ArrayList<>();
        if (record.containsKey("relatedPersons")) {
            List<Node> nodes = record.get("relatedPersons")
                    .asList(Value::asNode); // 每个 Value 转成 Node

            for (Node node : nodes) {
                relatedPersons.add(convertNodeToVo(node));
            }
        }
        vo.setRelatedPersons(relatedPersons);

        // 设置关系
        List<GraphRelationshipVo> relationships = new ArrayList<>();
        if (record.containsKey("relationships")) {
            List<Relationship> rels = record.get("relationships")
                    .asList(Value::asRelationship);

            for (Relationship rel : rels) {
                relationships.add(convertRelationshipToVo(rel));
            }
        }
        vo.setRelationships(relationships);
        
        // 设置总连接数
        if (record.containsKey("totalConnections")) {
            vo.setTotalConnections(record.get("totalConnections").asInt());
        }
        
        return vo;
    }
    
    /**
     * 将Neo4j Node转换为GraphNodeVo
     */
    private GraphNodeVo convertNodeToVo(Node node) {
        GraphNodeVo vo = new GraphNodeVo();
        vo.setId(node.id());
        vo.setLabels(new ArrayList<>());
        node.labels().forEach(vo.getLabels()::add);
        vo.setProperties(node.asMap());
        return vo;
    }
    
    /**
     * 将Neo4j Relationship转换为GraphRelationshipVo
     */
    private GraphRelationshipVo convertRelationshipToVo(Relationship rel) {
        GraphRelationshipVo vo = new GraphRelationshipVo();
        vo.setId(rel.id());
        vo.setType(rel.type());
        vo.setStartNodeId(rel.startNodeId());
        vo.setEndNodeId(rel.endNodeId());
        vo.setProperties(rel.asMap());
        return vo;
    }
}