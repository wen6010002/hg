package cn.szhg.profile.personal.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * Underreporting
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
