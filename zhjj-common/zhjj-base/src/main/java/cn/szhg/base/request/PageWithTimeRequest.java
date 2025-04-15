package cn.szhg.base.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;

@EqualsAndHashCode(callSuper = true)
@Data
public class PageWithTimeRequest extends PageRequest {

    /**
     * 开始时间 ： 例 2020-02-02
     */
    private String startTime;

    /**
     * 结束时间：例如：2021-02-02
     */
    private String endTime;

    public boolean isNotEmpty() {
        return StringUtils.isNotEmpty(this.startTime) && StringUtils.isNotEmpty(this.endTime);
    }
}
