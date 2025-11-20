package cn.szhg.smartbrain.performance.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 模型线索处理通知参数
 */
@Data
public class NotificationDto implements Serializable {
    /** 线索号 */
    private String id;

    /** 预计时间 */
    @NotNull(message = "预计时间不能为空")
    private LocalDateTime estimatedTime;

    /** 是否提醒 */
    private Integer remind;

    /** 模型代码 */
    private String modelCode;

    /** 关区代码 */
    private String customsCode;
}
