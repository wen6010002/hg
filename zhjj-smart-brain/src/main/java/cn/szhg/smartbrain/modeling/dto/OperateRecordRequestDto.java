package cn.szhg.smartbrain.modeling.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OperateRecordRequestDto {
    /** 模型代码*/
    @NotBlank(message = "模型代码不能为空")
    private String modelCode;

    /** 模型代码*/
    @NotBlank(message = "线索id不能为空")
    private String problemId;


    /** 当前时间*/
    private String currentTime;
}
