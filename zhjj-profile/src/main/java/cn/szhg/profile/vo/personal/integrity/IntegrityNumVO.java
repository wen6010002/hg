package cn.szhg.profile.vo.personal.integrity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * 纪检监察-统计数量
 *
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
public class IntegrityNumVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问题线索数量
     */
    private Integer clue = 0;

    /**
     * 党纪处分数量
     */
    private Integer party = 0;

    /**
     * 政务处分数量
     */
    private Integer politics = 0;

    /**
     * 信访举报数量
     */
    private Integer petition = 0;

    /**
     * 问责情况数量
     */
    private Integer askDuty = 0;

}
