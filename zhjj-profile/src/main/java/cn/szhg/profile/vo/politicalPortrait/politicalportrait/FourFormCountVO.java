package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 四种形态分析计数视图对象
 * 用于封装监督执纪"四种形态"的统计数据
 *
 * @author jinwuang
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
