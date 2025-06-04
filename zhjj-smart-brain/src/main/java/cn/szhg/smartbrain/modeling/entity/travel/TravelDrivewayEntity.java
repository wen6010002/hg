package cn.szhg.smartbrain.modeling.entity.travel;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("travel_vehicle_follow_clue")
public class TravelDrivewayEntity extends BaseEntity {

    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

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


    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 操作人 */
    @TableField(value = "operator")
    private String operator;


    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;

    /** 连续跟科次数 */
    @TableField(value = "rcount")
    private Integer rcount;

}

