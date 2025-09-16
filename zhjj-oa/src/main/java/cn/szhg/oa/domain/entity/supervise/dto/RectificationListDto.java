package cn.szhg.oa.domain.entity.supervise.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 整改任务落实列表DTO
 */
@Data
public class RectificationListDto implements Serializable {

    /**
     * ID
     */
    private String id;

    /**
     * 标题
     */
    private String title;

    /**
     * 类型
     */
    private String type;

    /**
     * 创建时间
     */
    private String createTime;

    @Serial
    private static final long serialVersionUID = 1L;
}