package cn.szhg.oa.domain.entity.jdgz.request;

import lombok.Data;

import java.util.List;

/**
 * 政治监督反馈请求实体
 */
@Data
public class ZzjdFeedbackRequest {

    /**
     * 主表id
     */
    private String mainId;

    /**
     * 反馈材料文件id
     */
    private String feedbackFileId;

    /**
     * 反馈内容列表
     */
    private List<String> contents;

    /**
     * 审核人id
     */
    private String checkManId;

    /**
     * 审核人名称
     */
    private String checkManName;

    /**
     * 审核人部门id
     */
    private String checkManDeptId;

}
