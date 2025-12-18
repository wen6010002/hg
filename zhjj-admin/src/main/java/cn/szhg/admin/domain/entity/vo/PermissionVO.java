package cn.szhg.admin.domain.entity.vo;

import cn.szhg.api.admin.response.data.PermissionInfo;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 权限视图对象
 */
@Data
public class PermissionVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 所有权限列表
     */
    private List<PermissionInfo> list;

    /**
     * 已选择的权限ID列表
     */
    private List<String> selectedIds;
}
