package cn.szhg.profile.personal.domain.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 荣誉情况
 *
 * @author jinwuang
 */
@Data
public class RewardInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 奖励批准日期
     */
    private String rewardApproveDate;

    /**
     * 奖励名称
     */
    private String rewardName;

    /**
     * 奖励批准单位
     */
    private String rewardApproveUnit;

    /**
     * 奖励批准文号
     */
    private String rewardApproveNo;

    /**
     * 奖励原因
     */
    private String rewardReason;
}
