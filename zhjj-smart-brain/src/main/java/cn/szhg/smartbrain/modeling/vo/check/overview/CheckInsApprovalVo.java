package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.Data;

import java.io.Serializable;

/**
 * 货运查验审批分布统计
 * */
@Data
public class CheckInsApprovalVo implements Serializable {

    /** 科室 */
    private String deptName;

    /** 查验人员 */
    private String checkPerson;

    /** 审批科长 */
    private String chief;

    /** 查验次数（当前企业） */
    private Integer checkCount;

    /** 占科室比例（当前企业） */
    private Double ratio;

    /** 查验次数（全部企业） */
    private Integer checkAllCount;

    /** 占科室比例（全部企业） */
    private Double allRatio;

    /** 占比差 */
    private Double proportionDifference;

}

