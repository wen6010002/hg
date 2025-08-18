package cn.szhg.profile.personal.domain.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 职务变动VO
 *
 * @author jinwuang
 */
@Data
public class WorkUpdate implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 任职日期
     */
    private String workDate;

    /**
     * 职务变动类型
     */
    private String updateType;

    /**
     * 所在单位
     */
    private String unit;

}
