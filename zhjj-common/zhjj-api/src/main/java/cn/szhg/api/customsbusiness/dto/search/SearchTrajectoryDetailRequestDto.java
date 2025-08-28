package cn.szhg.api.customsbusiness.dto.search;


import cn.szhg.base.request.PageRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 旅客轨迹入参
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchTrajectoryDetailRequestDto extends PageRequest implements Serializable {
    /**通关区域*/
    private  String locationName;

    /** 通关开始时间 */
    private String startTime;

    /** 通关结束时间 */
    private String endTime;

    /**关区名称*/
    private String customsName;

    /**进出境标志*/
    private String flag;

    /**旅客姓名*/
    private String passName;

    /**当班科室*/
    private String dutyDept;
}
