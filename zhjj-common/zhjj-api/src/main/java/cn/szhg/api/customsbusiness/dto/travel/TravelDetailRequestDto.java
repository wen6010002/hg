package cn.szhg.api.customsbusiness.dto.travel;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;


/**
 * 旅检监督统一入参
 */
@Data
public class TravelDetailRequestDto implements Serializable {


    /** 线索号 */
    @NotBlank(message = "线索号不能为空")
    private String id;

    /** 车牌 */
    private String license;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

    /** 进出境标志 */
    private String flag;

    /** 模型代码 */
    private String modelCode;

    /** 科室 */
    private String deptName;

    /** 人员 */
    private String personName;

    /** 人员类型 */
    private String personType;

    /** 关区 */
    private String customsCode;


}

