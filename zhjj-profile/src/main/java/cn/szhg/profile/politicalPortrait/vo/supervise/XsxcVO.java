package cn.szhg.profile.politicalPortrait.vo.supervise;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 巡视巡查 查询结果
 */
@Data
public class XsxcVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 巡视巡查id
     */
    private String id;

    /**
     * 整改方案类型
     */
    private String title;

    /**
     * 整改方案标题
     */
    private String type;

    /**
     * 创建时间 or 工作时间
     */
    private LocalDateTime time;

    /**
     * 监督工作情况
     */
    private String opinion;

    /**
     * 表单名称富文本
     */
    private String name;

    /**
     * 用户ID
     */
    private String user_name;

}
