package cn.szhg.profile.vo.politicalPortrait.politicalportrait;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 政治画像履历视图对象
 * 用于封装执纪审查相关的统计数据和履历信息
 *
 * @author jinwuang
 */
@Data
public class ResumeVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信访举报
     */
    private Integer petition;

    /**
     * 问题线索
     */
    private Integer clue;

    /**
     * 问责情况
     */
    private Integer register;

    /**
     * 立案审查
     */
    private Integer accountability;

    /**
     * 移交其他纪检监察机关
     */
    private Integer ysqtjjjcjg;

    /**
     * 采取强制措施
     */
    private Integer cqqzcs;
}
