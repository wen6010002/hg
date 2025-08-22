package cn.szhg.profile.politicalPortrait.vo.fourform;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 四种形态分析计数类
 */
@Data
@AllArgsConstructor
public class FourFormCountVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 第一种形态
     */
    private Integer first;

    /**
     * 第二种形态
     */
    private Integer second;

    /**
     * 第三种形态
     */
    private Integer third;

    /**
     * 第四种形态
     */
    private Integer fourth;
}
