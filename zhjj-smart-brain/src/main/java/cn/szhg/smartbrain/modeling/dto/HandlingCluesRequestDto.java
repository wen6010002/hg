package cn.szhg.smartbrain.modeling.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HandlingCluesRequestDto {
    /** 线索id*/
    @TableField(value = "problem_id")
    private String problemId;

    /** 模型代码(实际为模型的表名)*/
    @TableField(value = "model_code")
    private String modelCode;

    /** 线索备注*/
    @TableField(value = "operate_reason")
    private String operateReason;

    /** 线索状态*/
    @TableField(value = "status")
    private Integer status;

    /** 处理时间*/
    @TableField(value = "handle_time")
    private LocalDateTime handleTime;

    /** 操作人*/
    @TableField(value = "handle_person")
    private String handlePerson;

    /** uuid*/
    @TableField(value = "uuid")
    private String uuid;
}
