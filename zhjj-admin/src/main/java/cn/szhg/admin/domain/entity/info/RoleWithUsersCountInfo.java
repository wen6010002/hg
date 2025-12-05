package cn.szhg.admin.domain.entity.info;

import cn.szhg.api.admin.response.data.RoleInfo;
import lombok.Data;

@Data
public class RoleWithUsersCountInfo extends RoleInfo {
    /**
     * 角色对应用户数量
     */
    private int usersCount;
}
