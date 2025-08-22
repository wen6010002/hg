package cn.szhg.api.oa.service;

import cn.szhg.api.admin.response.data.Integrity;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.SingleResponse;

/**
 * 问题线索服务接口
 *
 * @author jinwuang
 * @since 2025-04-14 14:25
 */
public interface XfProblemFacadeService {
    /**
     * 统计问题线索摘要数量、党纪处分数量、党纪处分数量
     *
     * @param code 关号
     */
    SingleResponse<Integrity> countAllDisciplines(String code);

    /**
     * 获取列表
     */
    MultiResponse<XfProblemInfo> getList(String code);
}



