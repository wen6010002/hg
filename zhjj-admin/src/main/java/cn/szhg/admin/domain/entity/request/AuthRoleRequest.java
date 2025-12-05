package cn.szhg.admin.domain.entity.request;


import cn.szhg.admin.domain.entity.info.AuthRoleInfo;
import lombok.Data;

import java.util.List;

@Data
public class AuthRoleRequest {

    /**
     * 单用户授权传这个
     */
    private String userId;

    /**
     * 多用户授权传这个
     */
    private List<String> multUserCheckID;

    /**
     * 公共部分：每个模块对应的选择列表
     */
    private List<AuthRoleInfo> selectedIds;
}