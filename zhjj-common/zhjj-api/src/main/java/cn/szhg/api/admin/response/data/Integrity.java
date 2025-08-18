package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 纪检监察-统计数量
 *
 * @author jinwuang
 */
@Data
public class Integrity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 问题线索数量
     */
    private Integer clue;

    /**
     * 党纪处分数量
     */
    private Integer party;

    /**
     * 政务处分数量
     */
    private Integer politics;
}
