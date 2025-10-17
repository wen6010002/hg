package cn.szhg.oa.domain.entity.xczg.request;

import cn.szhg.base.request.BaseRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审批请求参数
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExamineCheckRequest extends BaseRequest {

    /**
     * 主表id
     */
    private String mainId;

    /**
     * 文件路径
     */
    private String url;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * minio文件名
     */
    private String minioFileName;

    /**
     * 审批结果
     */
    private String result;

    /**
     * 审批意见
     */
    private String opinion;

    /**
     * 下一个审批人Id
     */
    private String checkManId;

    /**
     * 下一个审批人姓名
     */
    private String checkManName;

    /**
     * 下一个审批人部门Id
     */
    private String checkManDeptId;
}
