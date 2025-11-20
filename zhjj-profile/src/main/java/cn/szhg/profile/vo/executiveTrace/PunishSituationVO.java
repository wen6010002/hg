package cn.szhg.profile.vo.executiveTrace;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * 处罚情况VO
 * 用于封装行权痕迹模块的惩戒情况信息
 *
 * @author jinwuang
 */
@Data
@Accessors(chain = true)
public class PunishSituationVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 组织处理
     */
    private Integer orgHandle;

    /**
     * 党纪处分数量
     */
    private Integer party;

    /**
     * 政务处分数量
     */
    private Integer politics;

    /**
     * 四种形态
     */
    private Integer fourForm;
}
