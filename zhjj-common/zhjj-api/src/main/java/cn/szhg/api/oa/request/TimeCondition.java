package cn.szhg.api.oa.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 时间实体类
 */
@Data
public class TimeCondition implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 开始时间
     * 2020-02-02
     */
    @NotNull(message = "开始时间不能为空")
    private String beginTime;

    /**
     * 结束时间
     */
    @NotNull(message = "开始时间不能为空")
    private String endTime;

    /**
     * 判断时间是否为空
     *
     * @return 是否为空
     */
    public boolean isNotEmpty() {
        return StringUtils.isNotEmpty(this.beginTime) && StringUtils.isNotEmpty(this.endTime);
    }

    public void formatTime() {
        if(isNotEmpty()){
            if (!beginTime.contains(" 00:00:00")) {
                beginTime += " 00:00:00";
            }
            if (!endTime.contains(" 23:59:59")) {
                endTime += " 23:59:59";
            }
        }
        else{
            beginTime = LocalDate.now().plusDays(-30).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " 00:00:00";
            endTime = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " 23:59:59";
        }
    }
}
