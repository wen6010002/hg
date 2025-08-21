package cn.szhg.oa.domain.entity.dflj.request;

import cn.szhg.base.request.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 信访问题表分页查询请求
 * @author system
 * @since 2025-08-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class XfProblemPageQueryRequest extends PageRequest {

    /**
     * 问题编号
     */
    private String problemCode;

    /**
     * 关号
     */
    private String customsCode;

    /**
     * 人员姓名
     */
    private String personName;

    /**
     * 人员身份证号
     */
    private String personIdCard;

    /**
     * 问题类型(1:问题线索 2:党纪处分 3:政务处分)
     */
    private Integer problemType;

    /**
     * 处理状态(0:未处理 1:处理中 2:已处理)
     */
    private Integer handleStatus;

    /**
     * 处理人ID
     */
    private String handlerId;

    /**
     * 是否需要回复(0:不需要 1:需要)
     */
    private Integer needReply;

    /**
     * 回复状态(0:未回复 1:已回复)
     */
    private Integer replyStatus;

    /**
     * 部门ID
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 创建时间-起始
     */
    private LocalDateTime createDateBegin;

    /**
     * 创建时间-结束
     */
    private LocalDateTime createDateEnd;
}
