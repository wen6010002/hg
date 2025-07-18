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

//    /**
//     * 分页查询
//     *
//     * @param page 分页
//     * @param user 用户条件
//     * @return 分页结果
//     */
//    Page<SysUserEntity> page(Page<SysUserEntity> page, SysUserEntity user);

//    /**
//     * 查询用户列表
//     *
//     * @param user 用户信息
//     * @return 用户列表
//     */
//    List<SysUserEntity> listUsers(SysUserEntity user);
//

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
     * 校验用户名称是否唯一
     *
     * @param username 用户名称
     * @return 结果
     */
    String checkUsernameUnique(String username);

//    /**
//     * 校验用户是否允许操作
//     *
//     * @param user 用户信息
//     */
//    void checkUserAllowed(SysUserEntity user);

    /**
     * 新增用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    String insertUser(SysUserEntity user);


}
