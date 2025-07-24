package cn.szhg.smartbrain.modeling.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 线索处理入参
 */
@Data
public class HandlingCluesRequestDto implements Serializable {
    /** 线索id*/
    @NotBlank(message = "线索id不能为空")
    private String problemId;

    /** 模型代码*/
    @NotBlank(message = "模型代码不能为空")
    private String modelCode;

    /** 线索备注*/
    private String operateReason;

    /** 线索状态*/
    @NotBlank(message = "线索状态不能为空")
    private Integer status;

    /** 处理时间*/
    private LocalDateTime handleTime;

    /** 操作人*/
    private String handlePerson;

    /** uuid*/
    private String uuid;

    /** 业务领域 */
    private String modelFiled;

    /** 关区代码 */
    private String customsCode;

    /** 派驻组 */
    private String residentTeam;

    /** 创建时间 */
    private String createTime;
}
