package cn.szhg.profile.personal.vo.personal;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 党廉意见回复情况VO
 *
 * @author jinwuang
 */
@Data
public class BusDfljTableVO implements Serializable {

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
     * 预览链接
     */
    private String previewPath;

    /**
     * 下砸链接
     */
    private String downloadPath;
}
