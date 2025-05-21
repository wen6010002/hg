package cn.szhg.mastersync.domain.entity.master;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-14 12:48
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysUsersAndUserDepts {
    private List<SysUser> users;
    private List<SysUserDept> userDepts;
}
