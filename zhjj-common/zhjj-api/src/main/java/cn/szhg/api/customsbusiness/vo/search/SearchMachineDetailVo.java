package cn.szhg.api.customsbusiness.vo.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 机检查验回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchMachineDetailVo implements Serializable {
    /**报关单号*/
    private String entryId;

    /** 舱单号 */
    private String manifestId;

    /** 查验任务单号 */
    private String inspectionRecordNo;

    /**进出境标志*/
    private String flag;

    /**进出境口岸*/
    private String iEport;

    /** 申报单位 */
    private String agentName;

    /** 经营单位 */
    private String tradeName;

    /** 货主单位 */
    private String ownerName;

    /** 当班科室 */
    private String dutyDept;

    //todo 在网页并没有看到这一行
    private String remark;

    //todo 在网页并没有看到这一行
    private String checkChiefNotes;


    /**初审人*///todo 不确定字段对应 这个地方的sql查询也有问题，python查询的字段在数据库找不到
    private String manChkPersonFirst;

    /** 复审人*///todo 不确定字段对应 这个地方的sql查询也有问题，python查询的字段在数据库找不到
    private String manChkPersonSecond;

    /** 审批科长*/
    private String chief;

    /** 机检查验日期 */
    private String macCheckDate;

    /** 机检查验结果 *///todo 网页需要这一行，但数据库没看到
    private String macCheckResult;

    /**初审结果*/
    private String checkFirstResult;

    /** 复审结果*/
    private String checkSecondResult;

    /** 审批结果*/
    private String checkChiefResult;

    /** 机件查验处理意见 */
    private String macProcIdea;
}
