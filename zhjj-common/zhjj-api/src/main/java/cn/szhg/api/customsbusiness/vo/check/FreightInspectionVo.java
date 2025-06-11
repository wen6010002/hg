package cn.szhg.api.customsbusiness.vo.check;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
/**
 * 散点vo
* */
@Data
public class FreightInspectionVo{
    /** 散点位置 */
    private Double scatterValue;

    /** 散点时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Double scatterTime;
}
