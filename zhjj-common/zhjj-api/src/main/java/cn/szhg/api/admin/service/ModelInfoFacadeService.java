package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.ModelInfoWithMenuId;
import cn.szhg.base.response.MultiResponse;

/**
 * 模型信息（数据权限）接口
 *
 * @author 30597
 * @since 2025-04-14 14:25
 */
public interface ModelInfoFacadeService {


    /**
     * 查询所有的模型信息
     */
    MultiResponse<ModelInfoWithMenuId> selectModelInfoWithMenuId();

    /**
     * 查询所有的模型信息
     */
    MultiResponse<String> getModelTableNameList();
}
