package cn.szhg.api.oa.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 党廉意见回复情况
 *
 * @author jinwuang
 */
@Data
public class BusDfljTable implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 时间
     */
    private LocalDate date;

    /**
     *  内容
     */
    private String content;

    /**
     * 桶名
     */
    private String bucket;

    /**
     * 文件名
     */
    private String profilePath;
}
