package cn.szhg.smartbrain.modeling.entity.image;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("machine_check_focus_clue")
public class ImageFocusEntity extends BaseEntity {

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 运输方式*/
    @TableField(value = "traf_mode_cn")
    private String trafModeCn;


    /** 科室查验次数 */
    @TableField(value = "rcount_check")
    private Integer rcountCheck;



    /** 个人查验次数 */
    @TableField(value = "rscount_check")
    private Integer rscountCheck;



    /** 问题主体 */
    @TableField(value = "regulatory_object")
    private String regulatoryObject;

    /** 问题主体类型 */
    @TableField(value = "regulatory_object_type")
    private String regulatoryObjectType;


    /** 监管主体*/
    @TableField(value = "supervisory_object")
    private String supervisoryObject;


    /** 监管对象主体类型 */
    @TableField(value = "supervisory_object_type")
    private String supervisoryObjectType;

    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;

    /** 问题主体中文 */
    @TableField(value = "regulatory_object_name")
    private String regulatoryObjectName;

    /** 监管主体中文 */
    @TableField(value = "supervisory_object_name")
    private String supervisoryObjectName;


    /** 集中度 */
    @TableField(value = "concentration")
    private Float concentration;


    /** 风险类型*/
    @TableField(value = "risk_type")
    private String riskType;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

