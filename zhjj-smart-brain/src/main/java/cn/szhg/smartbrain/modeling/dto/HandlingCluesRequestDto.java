package cn.szhg.smartbrain.modeling.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HandlingCluesRequestDto {
    /** 线索id*/
    @TableField(value = "problem_id")
    @NotBlank(message = "线索id不能为空")
    private String problemId;

    /** 模型代码*/
    @TableField(value = "model_code")
    @NotBlank(message = "模型代码不能为空")
    private String modelCode;

    /** 线索备注*/
    @TableField(value = "operate_reason")
    private String operateReason;

    /** 线索状态*/
    @TableField(value = "status")
    @NotBlank(message = "线索状态不能为空")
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
