package cn.szhg.profile.politicalportrait.vo.politicalportrait;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 执纪审查 数据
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
