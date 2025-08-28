package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.Data;

import java.io.Serializable;

/**
 * todo
 * */
@Data
public class CheckStatisticsVo implements Serializable {

    /** 科室 */
    private String deptName;

    /** 查验人员 */
    private String checkPerson;

    /** 审批科长 */
    private String chief;

    /** 查验次数 */
    private Integer checkCount;

    /** 查获次数 */
    private Integer caughtCount;

    /** 查获率 */
    private Double caughtRate;

    /** 查验次数（全部企业/车辆） */
    private Integer checkAllCount;

    /** 查获次数（全部企业/车辆） */
    private Integer caughtAllCount;

    /** 查获率（全部企业/车辆） */
    private Double caughtAllRate;

}

