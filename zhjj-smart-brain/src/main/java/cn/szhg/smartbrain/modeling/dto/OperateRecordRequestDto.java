package cn.szhg.smartbrain.modeling.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 线索处理入参
 */
@Data
public class OperateRecordRequestDto implements Serializable {
    /** 模型代码*/
    @NotBlank(message = "模型代码不能为空")
    private String modelCode;

    /** 模型代码*/
    @NotBlank(message = "线索id不能为空")
    private String problemId;

}
