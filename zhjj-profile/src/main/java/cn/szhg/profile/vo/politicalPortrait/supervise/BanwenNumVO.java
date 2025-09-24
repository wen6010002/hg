package cn.szhg.profile.vo.politicalPortrait.supervise;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 办文数量统计视图对象
 * 用于封装政治画像监督模块中办文各项数据的统计结果
 *
 * @author jinwuang
 */
@Data
public class BanwenNumVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 办文 - 重要文件数量
     */
    private Integer importantDocumentCount = 0;

    /**
     * 办文 - 办公时效（单位：小时/天等，保留一位小数）
     */
    private BigDecimal officeEfficiency = BigDecimal.ZERO.setScale(1);

    /**
     * 办文 - 未办阅人数
     */
    private Integer unreadPersonCount = 0;
}
