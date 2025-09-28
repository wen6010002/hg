package cn.szhg.smartbrain.modeling.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 处理日志实体
 */
@Data
@TableName("operate_record")
public class OperateRecordEntity implements Serializable {

    /** 主键*/
    @TableField(value = "id")
    private String id;

    /** 线索状态*/
    @TableField(value = "state")
    private String state;

    /** 线索备注*/
    @TableField(value = "operate_reason")
    private String operateReason;

    /** 操作人*/
    @TableField(value = "operate")
    private String operate;

    /** 操作时间*/
    @TableField(value = "operate_time")
    private LocalDateTime operateTime;

    /** 线索号*/
    @TableField(value = "clue_id")
    private String clueId;

    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;
}

