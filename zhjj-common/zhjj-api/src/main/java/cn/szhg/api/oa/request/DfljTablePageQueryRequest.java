package cn.szhg.api.oa.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 档案流转表分页查询请求
 * @author system
 * @since 2025-08-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DfljTablePageQueryRequest extends PageRequest {

    /**
     * 申请部门ID
     */
    private String appDeptId;

    /**
     * 编号
     */
    private String number;

    /**
     * 海关编号
     */
    private String customsNumber;

    /**
     * 申请部门
     */
    private String applicationDept;

    /**
     * 开始时间-起始
     */
    private LocalDate startTimeBegin;

    /**
     * 开始时间-结束
     */
    private LocalDate startTimeEnd;

    /**
     * 状态
     */
    private String state;

    /**
     * 申请人ID
     */
    private String appId;

    /**
     * 申请人姓名
     */
    private String appName;

    /**
     * 部门ID
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;
}
