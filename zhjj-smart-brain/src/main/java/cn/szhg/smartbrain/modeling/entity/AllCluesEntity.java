package cn.szhg.smartbrain.modeling.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@TableName("all_clue")
public class AllCluesEntity {

    /** 主键*/
    @TableField(value = "id")
    private String id;

    /** 线索id*/
    @TableField(value = "clue_id")
    private String clueId;

    /** 主体类型*/
    @TableField(value = "entity_type")
    private String entityType;

    /** 主体名称*/
    @TableField(value = "entity_name")
    private String entityName;

    /** 关区代码*/
    @TableField(value = "custom_code")
    private String customCode;

    /**线索归属关员*/
    @TableField(value = "ascription")
    private String ascription;

    /** 线索开始时间*/
    @TableField(value = "start_time")
    private LocalDateTime startTime;

    /** 线索结束时间*/
    @TableField(value = "end_time")
    private LocalDateTime endTime;


    /** 处理记录创建人*/
    @TableField(value = "create_by")
    private String createBy;

    /** 处理记录创建时间*/
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /** 处理记录更新时间*/
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /** 处理备注*/
    @TableField(value = "remarks")
    private String remarks;

    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;
}