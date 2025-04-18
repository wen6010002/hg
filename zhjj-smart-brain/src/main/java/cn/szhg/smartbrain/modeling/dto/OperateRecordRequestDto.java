package cn.szhg.smartbrain.modeling.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OperateRecordRequestDto {
    /** 模型代码*/
    @TableField(value = "model_code")
    private String modelCode;

    /** 模型代码*/
    @TableField(value = "problem_id")
    private String problemId;


    /** 当前时间*/
    @TableField(value = "current_time")
    private LocalDateTime currentTime;
}
