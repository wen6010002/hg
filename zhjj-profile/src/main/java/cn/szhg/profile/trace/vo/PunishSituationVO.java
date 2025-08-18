package cn.szhg.profile.trace.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;


/**
 * 处罚情况实体类
 */
@Data
public class PunishSituationVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 党纪处分数量
     */
    private Integer party;

    /**
     * 政务处分数量
     */
    private Integer politics;

    /**
     * 组织处理
     */
    private Integer orgHandle;

    /**
     * 四种形态
     */
    private Integer fourForm;
}
