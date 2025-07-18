package cn.szhg.api.customsbusiness.vo.travel;


import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 旅检模型散点回参
 * */

@Data
public class TravelPassOutVo implements Serializable {

    /** 车牌 */
    private String licence;

    /** 进出境标志 */
    private String flag;

    /** 当班科室 */
    private String dutyDept;

    /** 进出境日期 */
    private LocalDateTime iETime;

    /** 时长 */
    private String timeDiff;

    /** 境内外 */
    private String type;

}

