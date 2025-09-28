package cn.szhg.smartbrain.performance.vo;


import lombok.Data;

import java.io.Serializable;

/**
 * 线索办结日志
 */
@Data
public class OperateRecordVo implements Serializable {

    /**
     * 线索状态
     */
    private String state;

    /**
     * 线索备注
     */
    private String operateReason;

    /**
     * 操作人
     */
    private String operate;

    /**
     * 操作时间
     */
    private String operateTime;

    /**
     * 创建时间
     */
    private String createTime;
    /**
     * 线索号
     */
    private String clueId;

    /**
     * 模型代码
     */
    private String modelCode;

    /**
     * 关区代码
     */
    private String customsCode;
}

