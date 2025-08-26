package cn.szhg.neo4j.service;

import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.neo4j.domain.dto.PersonDto;
import cn.szhg.neo4j.vo.PersonGraphVo;

import java.util.List;

/**
 * 人员关系图服务接口
 *
 * @author jinwuang
 * @since 2025-08-22
 */
public interface PersonGraphService {
    
    /**
     * 创建人员节点
     */
    Long createPerson(PersonDto personDto);

    /**
     * 更新人员信息
     */
    Boolean updatePerson(Long personId, PersonDto personDto);
    
    /**
     * 删除人员节点
     */
    Boolean deletePerson(Long personId);
    
    /**
     * 根据姓名查找人员
     */
    PersonGraphVo findPersonByName(String name);
    
    /**
     * 根据身份证查找人员
     */
    PersonGraphVo findPersonByIdCard(String idCard);
    
    /**
     * 查找人员关系网络
     */
    PersonGraphVo findPersonNetwork(Long personId, Integer depth);
    
    /**
     * 查找两个人之间的关系路径
     */
    List<PersonGraphVo> findRelationshipPath(Long person1Id, Long person2Id);
    
    /**
     * 根据部门查找人员列表
     */
    List<PersonGraphVo> findPersonsByDepartment(String department);
    
    /**
     * 创建人员之间的关系
     */
    Boolean createPersonRelationship(Long person1Id, Long person2Id, String relationshipType);
    
    /**
     * 分析人员影响力
     */
    List<PersonGraphVo> analyzePersonInfluence(Integer limit);

    /**
     * 获取人员关系图关系数量
     *
     * @param code 关员编号
     * @return {@link RelationNum}
     */
    RelationNum getRelationNum(String code);
}