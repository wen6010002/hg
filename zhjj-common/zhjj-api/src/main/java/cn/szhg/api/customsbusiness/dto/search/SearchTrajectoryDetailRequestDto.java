package cn.szhg.api.customsbusiness.dto.search;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchTrajectoryDetailRequestDto {
    /**关区名称*///todo 不确定
    private  String locationName;

    /** 通关开始时间 */
    private String startTime;

    /** 通关结束时间 */
    private String endTime;

    /**通关区域*/// 和上面不确定哪个是哪个
    private String customsName;

    /**进出境标志*/
    private String flag;

    /**旅客姓名*/
    private String passName;

    /**当班科室*/
    private String dutyDept;
}
