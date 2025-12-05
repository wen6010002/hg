package cn.szhg.admin.domain.entity.vo;


import cn.szhg.api.admin.response.data.RoleInfo;
import lombok.Data;
import java.io.Serial;

import java.io.Serializable;
import java.util.List;

@Data
public class RoleVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private String name;

    private List<RoleInfo> list;

    private List<String> selectedIds;
}
