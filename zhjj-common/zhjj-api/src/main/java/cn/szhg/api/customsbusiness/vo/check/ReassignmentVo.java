package cn.szhg.api.customsbusiness.vo.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 查验改派详情（查验集中度总览页）
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReassignmentVo implements Serializable {

    /** 报关单号 */
    private String entryId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /** 改派理由 */
    private String ressignReasons;

    /** 改派人 */
    private String ressignChief;


    /** 中控时间 */
    private String modifyTime;


    /** 查验人 */
    private String checkPerson;

    /** 查验人1代码 */
    private String manChkPersonFirstCode;

    /** 查验人1 */
    private String manChkPersonFirst;

    /** 查验人2代码 */
    private String manChkPersonSecondCode;

    /** 查验人2 */
    private String manChkPersonSecond;
}

