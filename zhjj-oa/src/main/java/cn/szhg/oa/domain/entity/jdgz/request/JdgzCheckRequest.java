package cn.szhg.oa.domain.entity.jdgz.request;

import cn.szhg.base.request.BaseRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 监督工作审批请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class JdgzCheckRequest extends BaseRequest {
    /**
     * 主表id
     */
    private String mainId;

    /**
     * 流转方向
     */
    private String result;

    /**
     * 审批意见
     */
    private String remarks;

    /**
     * 下一个审批人id
     */
    private String checkManId;

    /**
     * 下一个审批人姓名
     */
    private String checkManName;

    /**
     * 下一个审批人部门id
     */
    private String checkManDeptId;

}
