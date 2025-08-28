package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模型信息
 *
 * @author 30597
 * @since 2025-06-12 14:35
 */
@Data
public class ModelInfoWithMenuId implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String id;

    private String modelCode;

    private String modelName;

    private Integer status;

    private String menuId;
}
