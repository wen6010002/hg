package cn.szhg.api.oa.service;

import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.base.response.MultiResponse;

/**
 * 问题线索服务接口
 *
 * @author jinwuang
 * @since 2025-04-14 14:25
 */
public interface XfProblemFacadeService {

    /**
     * 获取列表
     */
    MultiResponse<XfProblemInfo> getList(String code);
}



