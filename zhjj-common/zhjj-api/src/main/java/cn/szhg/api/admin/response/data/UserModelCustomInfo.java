package cn.szhg.api.admin.response.data;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-26 13:12
 */
@Data
public class UserModelCustomInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 当前审批对象ID
     */
    private String modelId;

    /**
     *
     */
    private String customsList;

    /**
     *
     */
    private String status;

    /**
     * 数据权限码
     */
    private String customsCode;
}
