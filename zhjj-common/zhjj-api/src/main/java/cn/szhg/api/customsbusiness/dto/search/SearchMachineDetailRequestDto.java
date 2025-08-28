package cn.szhg.api.customsbusiness.dto.search;


import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 机检查验入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchMachineDetailRequestDto extends PageRequest implements Serializable {

    /** 报关单号 */
    private String entryId;

    /**查验开始时间*/
    private String startTime;

    /**查验结束时间*/
    private String endTime;

    /** 经营单位 */
    private String tradeName;

    /** 申报单位 */
    private String agentName;

    /** 货主单位 */
    private String ownerName;

    /**初审人*/
    private String macChkPersonFirst;

    /** 复审人*/
    private String macChkPersonSecond;

    /** 审批科长*/
    private String chief;

    /** 机检查验结果 */
    private String macCheckResult;

    /**初审结果*/
    private String checkResultFirst;

    /** 复审结果*/
    private String checkResultSecond;

    /** 审批结果*/
    private String checkResult;

    /** 机检查验记录 */
    private String checkChiefNotes;
}
