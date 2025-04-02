//package cn.szhg.tduck.system.service.impl;
//
//import cn.hutool.core.collection.CollUtil;
//import cn.hutool.core.collection.CollectionUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.service.SysUserService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.ArrayList;
//import java.util.List;
//
//
///**
// * 用户 业务层处理
// *
// * @author smalljop
// */
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public abstract class SysUserServiceImpl  implements SysUserService {
//
////    private final SysRoleMapper roleMapper;
////
////    private final SysPostMapper postMapper;
////
////    private final SysUserRoleMapper userRoleMapper;
////
////    private final SysUserPostMapper userPostMapper;
////
////    private final SysDeptService sysDeptService;
////
////    /**
////     * 根据条件分页查询用户列表
////     *
////     * @param user 用户信息
////     * @return 用户信息集合信息
////     */
////    @Override
////    public Page<SysUserEntity> page(Page<SysUserEntity> page, SysUserEntity user) {
////        // 部门查询支持查询子部门
////        List<String> deptIdList = new ArrayList<>();
////        if (StrUtil.isNotBlank(user.getDeptId())) {
////            // 查询其子部门
////            deptIdList = sysDeptService.getChildrenDeptIdList(user.getDeptId());
////        }
////        //避免sql in 为空 报错
////        if (CollectionUtil.isEmpty(deptIdList)) {
////            deptIdList.add(user.getDeptId());
////        }
////        user.getParams().put("deptIdList", "'" + CollectionUtil.join(deptIdList, "','") + "'");
////        return baseMapper.selectUserPage(page, user);
////    }
////
////    /**
////     * 查询用户列表
////     *
////     * @param user 用户信息
////     * @return 用户信息集合信息
////     */
////    @Override
////    public List<SysUserEntity> listUsers(SysUserEntity user) {
////        return baseMapper.selectUserList(user);
////    }
////
////    /**
////     * 查询所有正常使用的未删除用户列表
////     *
////     * @return 用户列表
////     */
////    @Override
////    public List<SysUserEntity> selectAllNormalUserList() {
////        return baseMapper.selectAllNormalUserList();
////    }
////
////    /**
////     * 通过用户名查询用户
////     *
////     * @param username 用户名
////     * @return 用户对象信息
////     */
////    @Override
////    public SysUserEntity getUserByUsername(String username) {
////        return baseMapper.selectUserByUsername(username);
////    }
////
////    /**
////     * 通过用户Id查询用户
////     *
////     * @param userId id
////     * @return 用户对象信息
////     */
////    @Override
////    public SysUserEntity getUserByUserId(String userId) {
////        return baseMapper.selectUserById(userId);
////    }
////
////    /**
////     * 查询用户所属角色组
////     *
////     * @param username 用户名
////     * @return 结果
////     */
////    @Override
////    public String getUserRoleGroup(String username) {
////        List<SysRoleEntity> list = roleMapper.selectRolesByUsername(username);
////        StringBuilder idsStr = new StringBuilder();
////        for (SysRoleEntity role : list) {
////            idsStr.append(role.getRoleName()).append(",");
////        }
////        if (StringUtils.isNotEmpty(idsStr.toString())) {
////            return idsStr.substring(0, idsStr.length() - 1);
////        }
////        return idsStr.toString();
////    }
////
////    /**
////     * 查询用户所属岗位组
////     *
////     * @param username 用户名
////     * @return 结果
////     */
////    @Override
////    public String getUserPostGroup(String username) {
////        List<SysPostEntity> list = postMapper.selectPostsByUsername(username);
////        StringBuilder idsStr = new StringBuilder();
////        for (SysPostEntity post : list) {
////            idsStr.append(post.getPostName()).append(",");
////        }
////        if (StringUtils.isNotEmpty(idsStr.toString())) {
////            return idsStr.substring(0, idsStr.length() - 1);
////        }
////        return idsStr.toString();
////    }
////
////    /**
////     * 校验用户名称是否唯一
////     *
////     * @param username 用户名称
////     * @return 结果
////     */
////    @Override
////    public String checkUsernameUnique(String username) {
////        int count = baseMapper.checkUsernameUnique(username);
////        if (count > 0) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 校验用户名称是否唯一
////     *
////     * @param user 用户信息
////     * @return 是否唯一
////     */
////    @Override
////    public String checkPhoneUnique(SysUserEntity user) {
////        String userId = ObjectUtil.isNull(user.getId()) ? "-1" : user.getId();
////        SysUserEntity info = baseMapper.checkPhoneUnique(user.getPhone());
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), userId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 校验email是否唯一
////     *
////     * @param user 用户信息
////     * @return 是否唯一
////     */
////    @Override
////    public String checkEmailUnique(SysUserEntity user) {
////        String userId = ObjectUtil.isNull(user.getId()) ? "-1L" : user.getId();
////        SysUserEntity info = baseMapper.checkEmailUnique(user.getEmail());
////        if (ObjectUtil.isNotNull(info) && ObjectUtil.notEqual(info.getId(), userId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
////
////    /**
////     * 校验用户是否允许操作
////     *
////     * @param user 用户信息
////     */
////    @Override
////    public void checkUserAllowed(SysUserEntity user) {
////        if (ObjectUtil.isNotNull(user.getId()) && !StrUtil.equals(user.getId(), CommonConstants.USER_SUPER_ADMIN_ID) && user.isAdmin()) {
////            throw new BaseException("不允许操作超级管理员用户");
////        }
////    }
////
////    /**
////     * 校验用户是否有数据权限
////     *
////     * @param userId 用户id
////     */
////    @Override
////    public void checkUserDataScope(String userId) {
////        if (!SecurityUtils.getLoginUser().getUser().isAdmin()) {
////            SysUserEntity user = new SysUserEntity();
////            user.setId(userId);
////            List<SysUserEntity> users = this.listUsers(user);
////            if (CollUtil.isEmpty(users)) {
////                throw new BaseException("没有权限访问用户数据！");
////            }
////        }
////    }
////
////    /**
////     * 新增保存用户信息
////     *
////     * @param user 用户信息
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public String insertUser(SysUserEntity user) {
////        // 新增用户信息
////        baseMapper.insert(user);
////        // 新增用户岗位关联
////        insertUserPost(user);
////        // 新增用户与角色管理
////        insertUserRole(user);
////        return user.getId();
////    }
////
////    /**
////     * 修改保存用户信息
////     *
////     * @param user 用户信息
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int updateUser(SysUserEntity user) {
////        String userId = user.getId();
////        // 删除用户与角色关联
////        userRoleMapper.delete(Wrappers.<SysUserRoleEntity>lambdaQuery().eq(SysUserRoleEntity::getUserId, userId));
////        // 新增用户与角色管理
////        insertUserRole(user);
////        // 删除用户与岗位关联
////        userPostMapper.delete(Wrappers.<SysUserPostEntity>lambdaQuery().eq(SysUserPostEntity::getUserId, userId));
////        // 新增用户与岗位管理
////        insertUserPost(user);
////        return baseMapper.updateById(user);
////    }
////
////    /**
////     * 用户授权角色
////     *
////     * @param userId  用户ID
////     * @param roleIds 角色组
////     */
////    @Override
////    public void insertUserAuth(String userId, List<String> roleIds) {
////        userRoleMapper.delete(Wrappers.<SysUserRoleEntity>lambdaQuery().eq(SysUserRoleEntity::getUserId, userId));
////        insertUserRole(userId, roleIds);
////    }
////
////    /**
////     * 修改用户状态
////     *
////     * @param user 用户信息
////     * @return 结果
////     */
////    @Override
////    public int updateUserStatus(SysUserEntity user) {
////        return baseMapper.updateById(user);
////    }
////
////    /**
////     * 修改用户基本信息
////     *
////     * @param user 用户信息
////     * @return 结果
////     */
////    @Override
////    public int updateUserProfile(SysUserEntity user) {
////        return baseMapper.updateById(user);
////    }
////
////    /**
////     * 修改用户头像
////     *
////     * @param username 用户名
////     * @param portrait 头像地址
////     * @return 结果
////     */
////    @Override
////    public boolean updateUserPortrait(String username, String portrait) {
////        return baseMapper.updateUserPortrait(username, portrait) > 0;
////    }
////
////    /**
////     * 重置用户密码
////     *
////     * @param user 用户信息
////     * @return 结果
////     */
////    @Override
////    public int resetPwd(SysUserEntity user) {
////        return baseMapper.updateById(user);
////    }
////
////    /**
////     * 重置用户密码
////     *
////     * @param username 用户名
////     * @param password 密码
////     * @return 结果
////     */
////    @Override
////    public int resetUserPwd(String username, String password) {
////        return baseMapper.resetUserPwd(username, password);
////    }
////
////    /**
////     * 新增用户角色信息
////     *
////     * @param user 用户对象
////     */
////    public void insertUserRole(SysUserEntity user) {
////        List<String> roles = user.getRoleIds();
////        if (ObjectUtil.isNotNull(roles)) {
////            // 新增用户与角色管理
////            for (String roleId : roles) {
////                SysUserRoleEntity ur = new SysUserRoleEntity();
////                ur.setUserId(user.getId());
////                ur.setRoleId(roleId);
////                userRoleMapper.insert(ur);
////            }
////        }
////    }
////
////    /**
////     * 新增用户岗位信息
////     *
////     * @param user 用户对象
////     */
////    public void insertUserPost(SysUserEntity user) {
////        List<String> posts = user.getPostIds();
////        if (ObjectUtil.isNotNull(posts)) {
////            // 新增用户与岗位管理
////            for (String postId : posts) {
////                SysUserPostEntity up = new SysUserPostEntity();
////                up.setUserId(user.getId());
////                up.setPostId(postId);
////                userPostMapper.insert(up);
////            }
////        }
////    }
////
////    /**
////     * 新增用户角色信息
////     *
////     * @param userId  用户ID
////     * @param roleIds 角色组
////     */
////    public void insertUserRole(String userId, List<String> roleIds) {
////        if (ObjectUtil.isNotNull(roleIds)) {
////            // 新增用户与角色管理
////            List<SysUserRoleEntity> list = new ArrayList<>();
////            for (String roleId : roleIds) {
////                SysUserRoleEntity ur = new SysUserRoleEntity();
////                ur.setUserId(userId);
////                ur.setRoleId(roleId);
////                list.add(ur);
////            }
////            if (list.size() > 0) {
////                list.forEach(userRoleMapper::insert);
////            }
////        }
////    }
////
////    /**
////     * 通过用户ID删除用户
////     *
////     * @param userId 用户ID
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int deleteUserById(String userId) {
////        // 删除用户与角色关联
////        userRoleMapper.delete(Wrappers.<SysUserRoleEntity>lambdaQuery().eq(SysUserRoleEntity::getUserId, userId));
////        // 删除用户与岗位表
////        userPostMapper.delete(Wrappers.<SysUserPostEntity>lambdaQuery().eq(SysUserPostEntity::getUserId, userId));
////        return baseMapper.deleteById(userId);
////    }
////
////    /**
////     * 批量删除用户信息
////     *
////     * @param userIds 需要删除的用户ID
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = Exception.class)
////    public int deleteUserByIds(List<String> userIds) {
////        for (String userId : userIds) {
////            SysUserEntity sysUserEntity = new SysUserEntity();
////            sysUserEntity.setId(userId);
////            checkUserAllowed(sysUserEntity);
////        }
////        // 删除用户与角色关联
////        userRoleMapper.delete(Wrappers.<SysUserRoleEntity>lambdaQuery().in(SysUserRoleEntity::getUserId, userIds));
////        // 删除用户与岗位关联
////        userPostMapper.delete(Wrappers.<SysUserPostEntity>lambdaQuery().in(SysUserPostEntity::getUserId, userIds));
////        return baseMapper.deleteBatchIds(userIds);
////    }
//
//
//    @Override
//    public void checkUserAllowed(SysUserEntity user) {
//
//    }
//
//    @Override
//    public Page<SysUserEntity> page(Page<SysUserEntity> page, SysUserEntity user) {
//        return null;
//    }
//
//    @Override
//    public List<SysUserEntity> selectAllNormalUserList() {
//        return List.of();
//    }
//
//    @Override
//    public List<SysUserEntity> listUsers(SysUserEntity user) {
//        return List.of();
//    }
//
//    @Override
//    public SysUserEntity getUserByUsername(String username) {
//        return null;
//    }
//
//    @Override
//    public SysUserEntity getUserByUserId(String userId) {
//        return null;
//    }
//
//    @Override
//    public String getUserRoleGroup(String username) {
//        return "";
//    }
//
//    @Override
//    public String getUserPostGroup(String username) {
//        return "";
//    }
//
//    @Override
//    public String checkUsernameUnique(String username) {
//        return "";
//    }
//
//    @Override
//    public String checkPhoneUnique(SysUserEntity user) {
//        return "";
//    }
//
//    @Override
//    public String checkEmailUnique(SysUserEntity user) {
//        return "";
//    }
//
//    @Override
//    public void checkUserDataScope(String userId) {
//
//    }
//
//    @Override
//    public String insertUser(SysUserEntity user) {
//        return "";
//    }
//
//    @Override
//    public int updateUser(SysUserEntity user) {
//        return 0;
//    }
//
//    @Override
//    public void insertUserAuth(String userId, List<String> roleIds) {
//
//    }
//
//    @Override
//    public int updateUserStatus(SysUserEntity user) {
//        return 0;
//    }
//
//    @Override
//    public int updateUserProfile(SysUserEntity user) {
//        return 0;
//    }
//
//    @Override
//    public boolean updateUserPortrait(String username, String portrait) {
//        return false;
//    }
//
//    @Override
//    public int resetPwd(SysUserEntity user) {
//        return 0;
//    }
//
//    @Override
//    public int resetUserPwd(String username, String password) {
//        return 0;
//    }
//
//    @Override
//    public int deleteUserById(String userId) {
//        return 0;
//    }
//
//    @Override
//    public int deleteUserByIds(List<String> userIds) {
//        return 0;
//    }
//}
