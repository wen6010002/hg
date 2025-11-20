<<<<<<<< HEAD:zhjj-profile/src/main/java/cn/szhg/profile/vo/politicalPortrait/politicalportrait/FourFormVO.java
package cn.szhg.profile.vo.politicalPortrait.politicalportrait;
========
package cn.szhg.profile.vo.politicalPortrait.fourform;
>>>>>>>> zjx:zhjj-profile/src/main/java/cn/szhg/profile/vo/politicalPortrait/fourform/FourFormVO.java

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 四种形态分析视图对象
 * 用于封装监督执纪"四种形态"的具体案例信息
 *
 * @author jinwuang
 */
@Data
public class FourFormVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 实施对象
     */
    private String name;

    /**
     * 职务
     */
    private String job;

    /**
     * 实施方式
     */
    private String type;

    /**
     * 实施时间
     */
    private String date;

    /**
     * 所在党组织
     */
    private String unit;

    /**
     * 事由
     */
    private String reason;
}
