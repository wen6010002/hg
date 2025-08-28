package cn.szhg.tduck.system.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.system.constant.UserConstants;
import cn.szhg.tduck.system.entity.SysUserEntity;
import cn.szhg.tduck.system.entity.SysUserPostEntity;
import cn.szhg.tduck.system.entity.SysUserRoleEntity;
import cn.szhg.tduck.system.mapper.SysUserMapper;
import cn.szhg.tduck.system.mapper.SysUserRoleMapper;
import cn.szhg.tduck.system.service.SysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * 用户 业务层处理
 *
 * @author smalljop
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUserEntity> implements SysUserService {



    private final SysUserRoleMapper userRoleMapper;


 //   private final SysDeptService sysDeptService;
//
//    /**
//     * 根据条件分页查询用户列表
//     *
//     * @param user 用户信息
//     * @return 用户信息集合信息
//     */
//    @Override
//    public Page<SysUserEntity> page(Page<SysUserEntity> page, SysUserEntity user) {
//        // 部门查询支持查询子部门
//        List<String> deptIdList = new ArrayList<>();
//        if (StrUtil.isNotBlank(user.getDeptId())) {
//            // 查询其子部门
//            deptIdList = sysDeptService.getChildrenDeptIdList(user.getDeptId());
//        }
//        //避免sql in 为空 报错
//        if (CollectionUtil.isEmpty(deptIdList)) {
//            deptIdList.add(user.getDeptId());
//        }
//        user.getParams().put("deptIdList", "'" + CollectionUtil.join(deptIdList, "','") + "'");
//        return baseMapper.selectUserPage(page, user);
//    }

//    /**
//     * 查询用户列表
//     *
//     * @param user 用户信息
//     * @return 用户信息集合信息
//     */
//    @Override
//    public List<SysUserEntity> listUsers(SysUserEntity user) {
//        return baseMapper.selectUserList(user);
//    }



    /**
     * 通过用户名查询用户
     *
     * @param username 用户名
     * @return 用户对象信息
     */
    @Override
    public SysUserEntity getUserByUsername(String username) {
        return baseMapper.selectUserByUsername(username);
    }

    /**
     * 通过用户Id查询用户
     *
     * @param userId id
     * @return 用户对象信息
     */
    @Override
    public SysUserEntity getUserByUserId(String userId) {
        return baseMapper.selectUserById(userId);
    }


    /**
     * 校验用户名称是否唯一
     *
     * @param username 用户名称
     * @return 结果
     */
    @Override
    public String checkUsernameUnique(String username) {
        int count = baseMapper.checkUsernameUnique(username);
        if (count > 0) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }



//    /**
//     * 校验用户是否允许操作
//     *
//     * @param user 用户信息
//     */
//    @Override
//    public void checkUserAllowed(SysUserEntity user) {
//        if (ObjectUtil.isNotNull(user.getId()) && !StrUtil.equals(user.getId(), CommonConstants.USER_SUPER_ADMIN_ID) && user.isAdmin()) {
//            throw new BaseException("不允许操作超级管理员用户");
//        }
//    }


    /**
     * 新增保存用户信息
     *
     * @param user 用户信息
     * @return 结果
     */
    @Override
    public String insertUser(SysUserEntity user) {
        // 新增用户信息
        baseMapper.insert(user);
        // 新增用户岗位关联
        insertUserPost(user);
        // 新增用户与角色管理
        insertUserRole(user);
        return user.getId();
    }










    /**
     * 新增用户角色信息
     *
     * @param user 用户对象
     */
    public void insertUserRole(SysUserEntity user) {
        List<String> roles = user.getRoleIds();
        if (ObjectUtil.isNotNull(roles)) {
            // 新增用户与角色管理
            for (String roleId : roles) {
                SysUserRoleEntity ur = new SysUserRoleEntity();
                ur.setUserId(user.getId());
                ur.setRoleId(roleId);
                userRoleMapper.insert(ur);
            }
        }
    }

    /**
     * 新增用户岗位信息
     *
     * @param user 用户对象
     */
    public void insertUserPost(SysUserEntity user) {
        List<String> posts = user.getPostIds();
        if (ObjectUtil.isNotNull(posts)) {
            // 新增用户与岗位管理
            for (String postId : posts) {
                SysUserPostEntity up = new SysUserPostEntity();
                up.setUserId(user.getId());
                up.setPostId(postId);
                //userPostMapper.insert(up);
            }
        }
    }







}
