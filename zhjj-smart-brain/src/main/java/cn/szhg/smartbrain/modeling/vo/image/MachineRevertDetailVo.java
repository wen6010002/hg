package cn.szhg.smartbrain.modeling.vo.image;


import lombok.Data;

import java.io.Serializable;

/**
 * 审像退改详细回参
 */
@Data
public class MachineRevertDetailVo implements Serializable {

    /** 线索号 */
    private String clueId;

    /** 结果*/
    private String checkResult;

    /** 查验时间 */
    private String operationTime;

    /** 环节 */
    private String appId;

    /** 查验人员*/
    private String checkPerson;

    /** 日期 */
    private String checkDate;

    /** 关员类型 */
    private String positionType;



}

