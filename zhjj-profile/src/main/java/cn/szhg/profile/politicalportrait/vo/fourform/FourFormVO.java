package cn.szhg.profile.politicalportrait.vo.fourform;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 四种形态分析实体类
 */
@Data
public class FourFormVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 日期
     */
    private String impDate;

    /**
     * 姓名
     */
    private String name;

    /**
     * 级别
     */
    private String impSort;

    /**
     * 类型
     */
    private String impType;

    /**
     * 原因
     */
    private String reason;

    /**
     * 职位
     */
    private String job;

    /**
     * 组织
     */
    private String partyOrg;
}
