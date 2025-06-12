package cn.szhg.smartbrain.modeling.vo.image;


import lombok.Data;

@Data
public class MachineRevertDetailVo{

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

