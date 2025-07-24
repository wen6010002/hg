package cn.szhg.smartbrain.modeling.dto.exportClues;


import lombok.Data;

import java.io.Serializable;

/**
 * 线索导出-线索总览入参
 */
@Data
public class ExportCluesDto implements Serializable {

    /** 业务领域 */
    private String modelFiled;

    /** 模型名称 */
    private String modelCode;

    /** 线索号 */
    private String clueId;

    /** 派驻组 */
    private String residentTeam;

    /** 关区代码 */
    private String customsCode;

    /** 推送开始时间 */
    private String startTime;

    /** 推送结束时间 */
    private String endTime;

    /** 线索状态 */
    private String state;

    /** 办理时效  */
    private Integer duration;

    /** 操作开始时间 */
    private String startDate;

    /** 操作结束时间 */
    private String endDate;


}

