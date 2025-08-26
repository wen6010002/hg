package cn.szhg.api.neo4j.service;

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

}