package cn.szhg.tduck.system.mapper;

import cn.szhg.tduck.system.entity.SysUserEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户表 数据层
 *
 * @author smalljop
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUserEntity> {

    /**
     * 通过用户名查询用户
     *
     * @param username 用户名
     * @return 用户对象信息
     */
    SysUserEntity selectUserByUsername(@Param("username") String username);

    /**
     * 通过用户Id查询用户
     *
     * @param id id
     * @return 用户对象信息
     */
    SysUserEntity selectUserById(@Param("id") String id);

    /**
     * 校验用户名称是否唯一
     *
     * @param username 用户名称
     * @return 结果
     */
    int checkUsernameUnique(@Param("username") String username);

    /**
     * 校验用户手机号码是否唯一
     *
     * @param phone 用户手机号码
     * @return 结果
     */
    SysUserEntity checkPhoneUnique(@Param("phone") String phone);

    /**
     * 校验用户邮箱是否唯一
     *
     * @param email 用户邮箱
     * @return 结果
     */
    SysUserEntity checkEmailUnique(@Param("email") String email);

    /**
     * 重置用户密码
     *
     * @param username 用户名
     * @param password 密码
     * @return 重置结果
     */
    int resetUserPwd(@Param("username") String username, @Param("password") String password);

    /**
     * 修改用户头像
     *
     * @param username 用户名
     * @param portrait 头像地址
     * @return 修改结果
     */
    int updateUserPortrait(@Param("username") String username, @Param("portrait") String portrait);

    /**
     * 根据条件分页查询用户列表
     *
     * @param page page信息
     * @param user 用户信息
     * @return 用户信息集合信息
     * @DataPermission({@DataColumn(key = "deptName", value = "d.id"),@DataColumn(key = "username", value = "u.id")})
     */
    Page<SysUserEntity> selectUserPage(Page<SysUserEntity> page, @Param("user") SysUserEntity user);

    /**
     * 查询用户列表
     *
     * @param user 用户信息
     * @return 用户信息集合信息
     * @DataPermission({@DataColumn(key = "deptName", value = "d.id"), @DataColumn(key = "username", value = "u.id")})
     */
    List<SysUserEntity> selectUserList(SysUserEntity user);

    /**
     * 查询所有正常使用的未删除用户列表
     *
     * @return 用户列表
     */
    List<SysUserEntity> selectAllNormalUserList();

}
