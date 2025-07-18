package cn.szhg.api.customsbusiness.dto.animalPlant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


/**
 * 动植检监督统一入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class animalPlantDetailRequestDto implements Serializable {


    /** 问题主体 */
    private String entityName;

    /** 人员 */
    private String personName;

    /** 人员类型 */
    private String personType;


    /** 问题主体类型 */
    private String entityType;

    /** 进出境 */
    private String flag;

    /** 科室 */
    private String deptName;

    /** 运输方式 */
    private String trafMode;

    /** 关区 */
    private String customsCode;

    /** 问题开始时间 */
    private String startTime;

    /** 问题结束时间 */
    private String endTime;

    /** 商品编码 */
    private String codeTs;

    /** 国家 */
    private String country;

    /** 监管对象（人员） */
    private String checkPerson;

    /** 模型代码 */
    private String modelCode;



}

