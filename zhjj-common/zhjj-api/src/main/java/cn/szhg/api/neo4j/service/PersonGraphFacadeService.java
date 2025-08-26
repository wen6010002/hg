package cn.szhg.api.neo4j.service;

import cn.szhg.api.neo4j.response.data.Atlas;
import cn.szhg.api.neo4j.response.data.RelationNum;
import cn.szhg.base.response.SingleResponse;

/**
 * 人员关系图门面服务接口
 *
 * @author 30597
 * @since 2025-08-22
 */
public interface PersonGraphFacadeService {

    /**
     * 获取人员关系图关系数量
     *
     * @param code 关员编号
     * @return {@link RelationNum}
     */
    SingleResponse<RelationNum> getRelationNum(String code);

    /**
     * 同学关系图谱
     */
    SingleResponse<Atlas> getClassMateInfo(String code);

    /**
     * 同乡关系图谱
     */
    SingleResponse<Atlas> getTownsmenInfo(String code);

    /**
     * 同榜关系图谱
     */
    SingleResponse<Atlas> getSameMannerInfo(String code);

    /**
     * 亲属关系图谱
     */
    SingleResponse<Atlas> getRelativesInfo(String code);

    /**
     * 同事单位关系图谱
     */
    SingleResponse<Atlas> getColleagueUnit(String code);

    /**
     * 根据单位获得同事关系图谱
     */
    SingleResponse<Atlas> getColleagueInfoByUnitId(String code, String unitId);
}