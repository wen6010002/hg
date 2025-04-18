package cn.szhg.smartbrain.modeling.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class OperateRecordRequestDto {
    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;

    /** 模型代码*/
    @TableField(value = "problem_id")
    private String problemId;
}
