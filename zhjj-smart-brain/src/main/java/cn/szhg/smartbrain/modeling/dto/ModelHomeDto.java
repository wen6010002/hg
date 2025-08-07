package cn.szhg.smartbrain.modeling.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;


/**
* 模型列表页查询通用Dto
* */
@Data
public class ModelHomeDto  implements Serializable {


    /** 线索号 */
    private String id;


    /** 进出境标志 */
    private String flag;


    /** 开始时间 */
    private String startTime;

    /** 结束时间  */
    private String endTime;

    /** 所属关区代码 */
    private String customsCode;

    /** 线索状态 */
    @NotNull(message = "线索状态不能为空")
    private Integer active;

}
