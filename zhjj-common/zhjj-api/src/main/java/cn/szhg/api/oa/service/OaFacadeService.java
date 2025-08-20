package cn.szhg.api.oa.service;

import cn.szhg.api.oa.request.DfljTablePageQueryRequest;
import cn.szhg.api.oa.response.data.DfljTableInfo;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;

/**
 * OA模块远程调用服务接口
 * @author system
 * @since 2025-08-20
 */
public interface OaFacadeService {

    /**
     * 根据ID获取档案流转信息
     *
     * @param id 档案ID
     * @return 档案流转信息
     */
    SingleResponse<DfljTableInfo> getDfljTableById(String id);

    /**
     * 分页查询档案流转信息
     *
     * @param request 查询请求参数
     * @return 档案流转信息列表
     */
    PageResponse<DfljTableInfo> pageQueryDfljTable(DfljTablePageQueryRequest request);

    /**
     * 根据申请部门ID获取档案流转信息
     *
     * @param appDeptId 申请部门ID
     * @return 档案流转信息列表
     */
    List<DfljTableInfo> getDfljTableByAppDeptId(String appDeptId);

    /**
     * 根据状态获取档案流转信息
     *
     * @param state 状态
     * @return 档案流转信息列表
     */
    List<DfljTableInfo> getDfljTableByState(String state);

    /**
     * 根据申请人ID获取档案流转信息
     *
     * @param appId 申请人ID
     * @return 档案流转信息列表
     */
    List<DfljTableInfo> getDfljTableByAppId(String appId);
}