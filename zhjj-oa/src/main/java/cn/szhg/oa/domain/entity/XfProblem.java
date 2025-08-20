package cn.szhg.oa.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 信访问题表
 * @TableName xf_problem
 */
@Data
@TableName(value = "xf_problem")
@EqualsAndHashCode(callSuper = true)
public class XfProblem extends BaseEntity implements Serializable {



    /**
     * 类型（信访、线索、初核、立案）等
     */
    @TableField(value = "problem_type")
    private String problemType;

    /**
     * 办理时间
     */
    @TableField(value = "hand_time")
    private String handTime;

    /**
     * 问题描述
     */
    @TableField(value = "problem_desc")
    private String problemDesc;

    /**
     * 处置方式
     */
    @TableField(value = "hand_type")
    private String handType;

    /**
     * 组织处理
     */
    @TableField(value = "hand_detail")
    private String handDetail;

    /**
     * 结论
     */
    @TableField(value = "result")
    private String result;

    /**
     * 备用字段1（被反映人姓名）
     */
    @TableField(value = "attribute01")
    private String attribute01;

    /**
     * 备用字段2（被反映人关号）
     */
    @TableField(value = "attribute02")
    private String attribute02;

    /**
     * 备用字段3(违纪行为)
     */
    @TableField(value = "attribute03")
    private String attribute03;

    /**
     * 备用字段4（违法行为）
     */
    @TableField(value = "attribute04")
    private String attribute04;

    /**
     * 备用字段5
     */
    @TableField(value = "attribute05")
    private String attribute05;

    /**
     * 备用字段6
     */
    @TableField(value = "attribute06")
    private String attribute06;

    /**
     * 备用字段7
     */
    @TableField(value = "attribute07")
    private String attribute07;

    /**
     * 备用字段8
     */
    @TableField(value = "attribute08")
    private String attribute08;

    /**
     * 创建人
     */
    @TableField(value = "create_by")
    private String createBy;

    /**
     * 创建人所在部门
     */
    @TableField(value = "create_dept")
    private String createDept;

    /**
     * 创建时间
     */
    @TableField(value = "create_date")
    private String createDate;

    /**
     * 更新人
     */
    @TableField(value = "update_by")
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "update_date")
    private String updateDate;

    /**
     * 备注
     */
    @TableField(value = "remarks")
    private String remarks;

    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
