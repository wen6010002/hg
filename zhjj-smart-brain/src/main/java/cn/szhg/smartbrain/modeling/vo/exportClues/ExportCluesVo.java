package cn.szhg.smartbrain.modeling.vo.exportClues;


import lombok.Data;

import java.io.Serializable;

/**
 * 线索导出-线索总览回参
 */
@Data
public class ExportCluesVo implements Serializable {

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

    /** 推送时间 */
    private String createTime;

    /** 操作时间 */
    private String operateTime;

    /** 线索状态 */
    private String state;

    /** 办理时效  */
    private Float duration;

    /** 操作人 */
    private String operate;

    /** 反馈情况 */
    private String operateReason;


}

