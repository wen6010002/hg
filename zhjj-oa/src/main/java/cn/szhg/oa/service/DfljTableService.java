package cn.szhg.oa.service;

import cn.szhg.api.oa.request.DfljTablePageQueryRequest;
import cn.szhg.base.response.PageResponse;
import cn.szhg.oa.domain.entity.DfljTable;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 档案流转表服务接口
 * @author system
 * @since 2025-08-20
 */
public interface DfljTableService extends IService<DfljTable> {

    /**
     * 分页查询档案流转信息
     *
     * @param request 查询请求参数
     * @return 分页结果
     */
    PageResponse<DfljTable> pageQuery(DfljTablePageQueryRequest request);

    /**
     * 根据申请部门ID获取档案流转信息
     *
     * @param appDeptId 申请部门ID
     * @return 档案流转信息列表
     */
    List<DfljTable> getByAppDeptId(String appDeptId);

    /**
     * 根据状态获取档案流转信息
     *
     * @param state 状态
     * @return 档案流转信息列表
     */
    List<DfljTable> getByState(String state);

    /**
     * 根据申请人ID获取档案流转信息
     *
     * @param appId 申请人ID
     * @return 档案流转信息列表
     */
    List<DfljTable> getByAppId(String appId);
}