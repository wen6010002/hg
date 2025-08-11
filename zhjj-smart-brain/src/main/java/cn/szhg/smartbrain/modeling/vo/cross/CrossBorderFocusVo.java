package cn.szhg.smartbrain.modeling.vo.cross;


import cn.szhg.mysql.entity.BaseEntity;
import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 电商查验集中度模型回参
 */
@Data
public class CrossBorderFocusVo extends ModelHomeVo {

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 关区查验次数 */
    @TableField(value = "rcount_check")
    private Integer rcountCheck;

    /** 关区查获次数 */
    @TableField(value = "rcount_catch")
    private Integer rcountCatch;

    /** 个人查验次数 */
    @TableField(value = "rscount_check")
    private Integer rscountCheck;

    /** 个人查获次数 */
    @TableField(value = "rscount_catch")
    private Integer rscountCatch;

    /** 问题主体类型 */
    @TableField(value = "regulatory_object_type")
    private String entityType;

    /** 监管对象主体类型 */
    @TableField(value = "supervisory_object_type")
    private String personType;

    /** 问题开始时间 */
    @TableField(value = "start_time")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    private String endTime;

    /** 问题主体中文 */
    @TableField(value = "regulatory_object_name")
    private String entityName;

    /** 监管主体中文 */
    @TableField(value = "supervisory_object_name")
    private String personName;


    /** 集中度 */
    @TableField(value = "concentration")
    private Float concentration;

    /** 能力偏差值 */
    @TableField(value = "deviation")
    private String deviation;

}

