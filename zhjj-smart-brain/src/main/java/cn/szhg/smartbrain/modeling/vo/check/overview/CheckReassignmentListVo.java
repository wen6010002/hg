package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.Data;

import java.io.Serializable;


/**
 * 查验集中度总览页-查验改派返回list
 * */

@Data
public class CheckReassignmentListVo implements Serializable {

    /** 报关单号 */
    private String entryId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /** 改派后人员 */
    private String lastPerson;

    /** 改派前人员 */
    private String earlyPerson;

    /** 改派审批科长 */
    private String chief;

}

