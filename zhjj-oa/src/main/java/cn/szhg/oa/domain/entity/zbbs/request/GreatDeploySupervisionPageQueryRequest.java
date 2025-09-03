package cn.szhg.oa.domain.entity.zbbs.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * 重大部署监督检查表分页查询请求
 * @author system
 * @since 2025-08-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GreatDeploySupervisionPageQueryRequest extends PageRequest {

    /**
     * 开展监督检查单位及部门名称
     */
    private String supervisionUnitName;

    /**
     * 被监督检查的单位（组织）名称
     */
    private String bySupervisionUnitName;

    /**
     * 当前状态
     */
    private String flag;

    /**
     * 报送起始时间
     */
    private LocalDate createTimeStart;

    /**
     * 报送结束时间
     */
    private LocalDate createTimeEnd;

    /**
     * 审批起始时间
     */
    private LocalDate auditTimeStart;

    /**
     * 审批结束时间
     */
    private LocalDate auditTimeEnd;
}