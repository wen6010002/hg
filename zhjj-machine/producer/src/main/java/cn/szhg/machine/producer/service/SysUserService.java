package cn.szhg.machine.producer.service;

import cn.szhg.machine.producer.domain.entity.SysUser;
import cn.szhg.machine.producer.domain.request.UserPageQueryRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
 * 管理员服务接口
 *
 * @author szdx Hollis
 */
public interface SysUserService {

    /**
     * 根据用户名查询管理员
     *
     * @param username 用户名
     * @return 管理员信息
     */
    SysUser getByUsername(String username);

    /**
     * 添加管理员
     *
     * @param sysUser 管理员信息
     * @return 是否添加成功
     */
    String addAdmin(SysUser sysUser);

    /**
     * 更新管理员
     *
     * @param sysUser 管理员信息
     * @return 是否更新成功
     */
    String updateAdmin(SysUser sysUser);

    /**
     * 删除管理员
     *
     * @param id 管理员ID
     * @return 是否删除成功
     */
    String deleteAdmin(String id);

    /**
     * 分页查询用户
     *
     * @param request 查询参数
     * @return 分页结果
     */
    IPage<SysUser> getPage(UserPageQueryRequest request);

}
