package cn.szhg.smartbrain.modeling.vo.check.overview;


import lombok.Data;

import java.io.Serializable;

/**
 * 连续跟科模型
 */
@Data
public class GoodsFollowDeptCustomStatisticsVo implements Serializable {

    /** 关区 */
    private String customsCode;

    /** 科室 */
    private String deptName;

    /** 科室通关次数 */
    private Integer clearanceCount;

    /** 口岸通关次数 */
    private Integer clearanceAllCount;

    /** 通关占比 */
    private Double account;

}

