package cn.szhg.profile.vo.personal.personal;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;

/**
 * 瞒报情况视图对象
 * 用于封装个人瞒报问题的处理情况和相关信息
 *
 * @author jinwuang
 */
@Data
public class UnderreportingVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 处理时间
     */
    private String acceptDate;
    /**
     * 简要情况
     */
    private String briefSummary;

    /**
     * 处理情况
     */
    private String handlingSummary;
}
