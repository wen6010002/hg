package cn.szhg.profile.personal.domain.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 诚信档案
 *
 * @author jinwuang
 */
@Data
public class IntegrityInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 计入诚信档案情形
     */
    private String situation;

    /**
     * 诚信档案具体情况
     */
    private String specificSituation;

    /**
     * 审批部门
     */
    private String approvalUnit;

    /**
     * 审批时间
     */
    private String approvalDate;
}
