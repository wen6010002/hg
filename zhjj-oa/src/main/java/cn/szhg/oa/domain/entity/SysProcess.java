package cn.szhg.oa.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 系统流程表
 * @TableName sys_process
 */
@Data
@TableName(value = "sys_process")
public class SysProcess extends BaseEntity implements Serializable {



    /**
     * 主表ID
     */
    @TableField(value = "main_id")
    private String mainId;

    /**
     * 当前实际操作对象id
     */
    @TableField(value = "current_obj_id")
    private String currentObjId;

    /**
     * 当前实际操作对象名称
     */
    @TableField(value = "current_obj_name")
    private String currentObjName;

    /**
     * 预期的操作对象id
     */
    @TableField(value = "expect_obj_id")
    private String expectObjId;

    /**
     * 预期的操作对象名称
     */
    @TableField(value = "expect_obj_name")
    private String expectObjName;

    /**
     * 预期的操作对象的部门id
     */
    @TableField(value = "expect_obj_dept_id")
    private String expectObjDeptId;

    /**
     * 主表类型
     */
    @TableField(value = "main_type")
    private String mainType;

    /**
     * 审批对象类型（分为。部门。个人 等）
     */
    @TableField(value = "check_type")
    private Integer checkType;

    /**
     * 操作类型（0：未操作（可撤回）；200：已结束（不可撤回）；1：通过；2：不通过；3：流转到上级单位）;11: 一般操作，如提交，修改，反馈等等
     */
    @TableField(value = "operate_type")
    private String operateType;

    /**
     * 操作意见
     */
    @TableField(value = "operate_opinion")
    private String operateOpinion;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 修改时间
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 修改人
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 逻辑删除
     */
    @TableField(value = "del_flag")
    private String delFlag;

    /**
     * 版本
     */
    @TableField(value = "version")
    private Integer version;

    /**
     * 上一个流程ID
     */
    @TableField(value = "pre_id")
    private String preId;

    /**
     * 下一个流程ID
     */
    @TableField(value = "next_id")
    private String nextId;

    /**
     * 操作前主表状态
     */
    @TableField(value = "operate_before_main_status")
    private Integer operateBeforeMainStatus;

    /**
     * 操作后主表状态
     */
    @TableField(value = "operate_after_main_status")
    private Integer operateAfterMainStatus;

    /**
     * 状态
     */
    @TableField(value = "status")
    private String status;

    /**
     * 文件名称
     */
    @TableField(value = "file_name")
    private String fileName;

    /**
     * 文件地址
     */
    @TableField(value = "url")
    private String url;

    /**
     * 保存后重新命名的文件名
     */
    @TableField(value = "minio_file_name")
    private String minioFileName;

    /**
     * 操作之前的信息
     */
    @TableField(value = "operate_before_info")
    private String operateBeforeInfo;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
