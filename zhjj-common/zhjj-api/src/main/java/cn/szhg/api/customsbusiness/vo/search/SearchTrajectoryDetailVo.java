package cn.szhg.api.customsbusiness.vo.search;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 旅客轨迹回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchTrajectoryDetailVo implements Serializable {

    /**通关口岸*/
    private String customsName;

    /**通关区域*/
    private String locationName;

    /**出入镜*/
    private String flag;

    /**旅客*/
    private String passName;

    /**出生日期*/
    private String birthDate;

    /**证件号*/
    private String certNo;

    /**证件类型*/
    private String certType;

    /**通关时间*/
    private String passTime;

    /**当班科室*/
    private String dutyDept;
}
