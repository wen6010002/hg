package cn.szhg.api.customsbusiness.vo.search;

import cn.szhg.api.customsbusiness.vo.check.FreightInspectionVo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 旅客轨迹回参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchTrajectoryDetailVo extends FreightInspectionVo implements Serializable {

    /**通关口岸*/
    private String customsName;

    /**通关区域*/
    private String locationName;

    /**出入镜*/
    private String flag;

    /**旅客*/
    private String passName;

    /**旅客信息*/
    private String passInfo;

    /**出生日期*/
    private String birthDate;

    /**证件号*/
    private String certNo;

    /**证件类型*/
    private String certType;

    /**通关时间*/
    private String passTime;

    /**通关时间*/
    private LocalDateTime passDate;

    /**当班科室*/
    private String dutyDept;

    /**查验任务单号*/
    private String chkId;

    /**查验时间*/
    private String checkTime;

    /**是否查获*/
    private String isCaught;

    /**系统来源*/
    private String idFrom;

    /**旅客唯一备案号*/
    private String uniquePassId;

    /**旅客备案号*/
    private String passId;


}
