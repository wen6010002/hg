package cn.szhg.api.oa.service;

import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.base.response.MultiResponse;

/**
 * Description
 *
 * @author jinwuang
 * @since 2025-04-14 14:45
 */
public interface DfljTableFacadeService {

    /**
     * 根据code和status查询
     */
    MultiResponse<BusDfljTable> getDataByCodeAndStatus(String code, String statusFinish);
}
