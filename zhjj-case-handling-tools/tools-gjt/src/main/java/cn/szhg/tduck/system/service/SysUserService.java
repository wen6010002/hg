package cn.szhg.tduck.system.service;

import cn.szhg.tduck.system.entity.SysUserEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 用户 业务层
 *
 * @author smalljop
 */
public interface SysUserService extends IService<SysUserEntity> {

    /**
     * 分页查询
     *
     * @param page 分页
     * @param user 用户条件
     * @return 分页结果
     */
    Page<SysUserEntity> page(Page<SysUserEntity> page, SysUserEntity user);

    /**
     * 查询用户列表
     *
     * @param user 用户信息
     * @return 用户列表
     */
    List<SysUserEntity> listUsers(SysUserEntity user);

    /**
     * 查询所有正常使用的未删除用户列表
     *
     * @return 用户列表
     */
    List<SysUserEntity> selectAllNormalUserList();

    /**
     * 通过用户名查询用户
     *
     * @param username 用户名
     * @return 用户对象信息 完整对象 包含部门等
     */
    SysUserEntity getUserByUsername(String username);

    /**
     * 通过用户Id查询用户
     *
     * @param userId 用户名
     * @return 用户对象信息 完整对象 包含部门等
     */
    SysUserEntity getUserByUserId(String userId);

    /**
     * 根据用户ID查询用户所属角色组
     *
     * @param username 用户名
     * @return 结果
     */
    String getUserRoleGroup(String username);

    /**
     * 根据用户ID查询用户所属岗位组
     *
     * @param username 用户名
     * @return 结果
     */
    String getUserPostGroup(String username);

    /**
     * 校验用户名称是否唯一
     *
     * @param username 用户名称
     * @return 结果
     */
    String checkUsernameUnique(String username);

    /**
     * 校验手机号码是否唯一
     *
     * @param user 用户信息
     * @return 结果
     */
    String checkPhoneUnique(SysUserEntity user);

    /**
     * 校验email是否唯一
     *
     * @param user 用户信息
     * @return 结果
     */
    String checkEmailUnique(SysUserEntity user);

    /**
     * 校验用户是否允许操作
     *
     * @param user 用户信息
     */
    void checkUserAllowed(SysUserEntity user);

    /**
     * 数据权限校验
     *
     * @param userId 用户id
     */
    void checkUserDataScope(String userId);

    /**
     * 新增用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    String insertUser(SysUserEntity user);

    /**
     * 修改用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    int updateUser(SysUserEntity user);

    /**
     * 用户授权角色
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    void insertUserAuth(String userId, List<String> roleIds);

    /**
     * 修改用户状态
     *
     * @param user 用户信息
     * @return 结果
     */
    int updateUserStatus(SysUserEntity user);

    /**
     * 修改用户基本信息
     *
     * @param user 用户信息
     * @return 结果
     */
    int updateUserProfile(SysUserEntity user);

    /**
     * 修改用户头像
     *
     * @param username 用户名
     * @param portrait 头像地址
     * @return 结果
     */
    boolean updateUserPortrait(String username, String portrait);

    /**
     * 重置用户密码
     *
     * @param user 用户信息
     * @return 结果
     */
    int resetPwd(SysUserEntity user);

    /**
     * 重置用户密码
     *
     * @param username 用户名
     * @param password 密码
     * @return 结果
     */
    int resetUserPwd(String username, String password);

    /**
     * 通过用户ID删除用户
     *
     * @param userId 用户ID
     * @return 结果
     */
    int deleteUserById(String userId);

    /**
     * 批量删除用户信息
     *
     * @param userIds 需要删除的用户ID
     * @return 结果
     */
    int deleteUserByIds(List<String> userIds);

}
