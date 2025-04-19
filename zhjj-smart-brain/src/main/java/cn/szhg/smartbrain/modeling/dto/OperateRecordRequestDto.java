package cn.szhg.smartbrain.modeling.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OperateRecordRequestDto {
    /** 模型代码*/
    @TableField(value = "model_code")
    @NotBlank(message = "模型代码不能为空")
    private String modelCode;

    /** 模型代码*/
    @TableField(value = "problem_id")
    @NotBlank(message = "线索id不能为空")
    private String problemId;


    /** 当前时间*/
    @TableField(value = "current_time")
    private LocalDateTime currentTime;
}
