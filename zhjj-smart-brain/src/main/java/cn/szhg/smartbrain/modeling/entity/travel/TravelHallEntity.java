package cn.szhg.smartbrain.modeling.entity.travel;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("boatman_clue")
public class TravelHallEntity extends BaseEntity {

    /** 区域*/
    @TableField(value = "location_name")
    private String locationName;


    /** 进出境标志 */
    @TableField(value = "i_e_flag")
    private String iEFlag;

    /** 问题开始时间 */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String startTime;

    /** 问题结束时间  */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String endTime;


    /** 团伙列表*/
    @TableField(value = "members")
    private String members;


    /** 团伙规模 */
    @TableField(value = "team_size")
    private Integer teamSize;


    /** 科室 */
    @TableField(value = "duty_dept")
    private String dutyDept;

    /** 团伙通关次数 */
    @TableField(value = "total_count")
    private Integer totalCount;

    /** 科室当班次数 */
    @TableField(value = "count")
    private Integer count;

    /** 集中度 */
    @TableField(value = "concentration")
    private String concentration;


    /** 海关中文 */
    @TableField(value = "customs_name")
    private String customsName;

    /** 归属海关 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 操作人 */
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;

}

