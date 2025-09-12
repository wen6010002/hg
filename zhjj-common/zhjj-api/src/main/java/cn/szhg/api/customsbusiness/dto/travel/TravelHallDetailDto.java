package cn.szhg.api.customsbusiness.dto.travel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 旅检大厅模型详情请求参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TravelHallDetailDto implements Serializable {

    /** 关区名称 */
    private String customsName;

    /** 通关区域 */
    private String locationName;

    /** 进出境 */
    private String flag;

    /** 人员团体 */
    private String members;

    /** 开始时间 */
    private String startTime;

    /** 结束时间 */
    private String endTime;

    /** 是否同行（1是0否） */
    private Integer isPeer;
}
