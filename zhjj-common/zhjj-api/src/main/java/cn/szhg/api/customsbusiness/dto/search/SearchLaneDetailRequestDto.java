package cn.szhg.api.customsbusiness.dto.search;


import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 小车道监督入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchLaneDetailRequestDto extends PageRequest implements Serializable {

    /**
     * 关区名称
     */
    private String customsName;

    /**
     * 车牌号
     */
    private String lisenceNo;

    /**
     * 查验任务单号
     */
    private String inspectNo;

    /**
     * 进出境开始时间
     */
    private String startTime;

    /**
     * 进出境结束时间
     */
    private String endTime;

    /**
     * 查验人员1
     */
    private String inspectionuserFirst;

    /**
     * 查验人员2
     */
    private String inspectionuserSecond;

    /**
     * 审批科长
     */
    private String chief;

    /**
     *  进出境标志
     */
    private String flag;

    /**
     * 处理意见
     */
    private String opinion;

    /**
     * 查验结果
     */
    private String inspectionResult;

    /**
     * 当班科室
     */
    private String dutyDept;
}
