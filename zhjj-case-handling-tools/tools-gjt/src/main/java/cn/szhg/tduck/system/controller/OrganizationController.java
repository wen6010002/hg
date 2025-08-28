//package cn.szhg.tduck.system.controller;
//
//
//import cn.hutool.core.collection.CollUtil;
//import cn.hutool.core.convert.Convert;
//import cn.hutool.core.lang.tree.Tree;
//import cn.hutool.core.lang.tree.TreeNode;
//import cn.hutool.core.lang.tree.TreeUtil;
//import cn.hutool.core.map.MapUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.common.constant.CommonConstants;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.system.entity.SysDeptEntity;
//import cn.szhg.tduck.system.entity.SysPostEntity;
//import cn.szhg.tduck.system.entity.SysRoleEntity;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.service.SysDeptService;
//import cn.szhg.tduck.system.service.SysPostService;
//import cn.szhg.tduck.system.service.SysRoleService;
//import cn.szhg.tduck.system.service.SysUserService;
//import cn.szhg.tduck.system.vo.TreeSelectVO;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.annotation.security.PermitAll;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
///**
// * 组织架构
// * <p>相关查询接口 提供给选择部门人员 角色等查询
// *
// * @author ZHIMENG
// */
//@Tag(name = "组织架构模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/organization")
//public class OrganizationController {
//    private final SysDeptService deptService;
//    private final SysUserService sysUserService;
//    private final SysRoleService sysRoleService;
//    private final SysPostService sysPostService;
//
//    /**
//     * 查询部门列表以及该部门下面人员
//     */
//    @Operation(summary = "查询部门列表以及该部门下面人员")
//    @GetMapping("departments")
//    public Result<?> getDepartments(@RequestParam Long parentId) {
//        List<SysDeptEntity> depts = deptService.list(Wrappers.<SysDeptEntity>lambdaQuery().eq(SysDeptEntity::getParentId, parentId));
//        List<TreeSelectVO> childDepartments = deptService.buildDeptTreeSelect(depts);
//        List<SysUserEntity> employees = sysUserService.list(Wrappers.<SysUserEntity>lambdaQuery().in(SysUserEntity::getDeptId, parentId));
//        Map<String, Object> result = new HashMap<>(16);
//        result.put("childDepartments", childDepartments);
//        result.put("employees", employees);
//        // 部门父级
//        SysDeptEntity dept = deptService.getById(parentId);
//        if (ObjectUtil.isNotNull(dept) && StrUtil.isNotBlank(dept.getParentIds())) {
//            String parentIds = dept.getParentIds();
//            List<String> deptIds = Convert.toList(String.class, parentIds);
//            List<TreeSelectVO> titleDepartments = deptService.listByIds(deptIds).stream().filter(item -> !"0".equals(item.getParentId())).map(TreeSelectVO::new).collect(Collectors.toList());
//            result.put("titleDepartments", titleDepartments);
//        }
//        return Result.success(result);
//    }
//
//    /**
//     * 查询全部部门数
//     *
//     */
//    @Operation(summary = "查询全部部门数")
//    @GetMapping("deptTrees")
//    public Result<List<Tree<String>>> getDeptTrees() {
//        List<SysDeptEntity> depts = deptService.list();
//        List<TreeNode<String>> nodeList = CollUtil.newArrayList();
//        nodeList.addAll(depts.stream().map(item -> new TreeNode<>(item.getId(), item.getParentId(), item.getName(), 5)).collect(Collectors.toList()));
//        List<Tree<String>> treeList = TreeUtil.build(nodeList, CommonConstants.DEPT_ROOT_ID);
//        return Result.success(treeList);
//    }
//
//
//    /**
//     * 查询全部部门以及下面员工树
//     * 适用于用户量较小情况 用户量巨大情况请自行修改
//     *
//     */
//    @Operation(summary = "查询全部部门以及下面员工树")
//    @GetMapping("empTrees")
//    @PermitAll
//    public Result<List<Tree<String>>> getDeptEmployees() {
//        List<SysDeptEntity> depts = deptService.list();
//        List<SysUserEntity> users = sysUserService.list();
//        List<TreeNode<String>> nodeList = CollUtil.newArrayList();
//        nodeList.addAll(depts.stream().map(item -> new TreeNode<>(getDeptId(item.getId()), getDeptId(item.getParentId()), item.getName(), 5)).collect(Collectors.toList()));
//        nodeList.addAll(users.stream().map(item -> {
//            TreeNode<String> userNode = new TreeNode<>(item.getId(), getDeptId(item.getDeptId()), item.getUsername(), 6);
//            userNode.setExtra(MapUtil.of("realname", item.getRealname()));
//            return userNode;
//        }).collect(Collectors.toList()));
//        List<Tree<String>> treeList = TreeUtil.build(nodeList, getDeptId(CommonConstants.DEPT_ROOT_ID));
//        return Result.success(treeList);
//    }
//
//    private String getDeptId(String deptId) {
//        if (ObjectUtil.isNull(deptId)) {
//            deptId = CommonConstants.DEPT_ROOT_ID;
//        }
//        return "dept" + deptId;
//    }
//
//    /**
//     * 查询员工
//     */
//    @Operation(summary = "查询员工")
//    @GetMapping("employees")
//    public Result<List<SysUserEntity>> getEmployees(String searchName) {
//        return Result.success(sysUserService.list(Wrappers.
//                <SysUserEntity>lambdaQuery().like(StrUtil.isNotBlank(searchName), SysUserEntity::getRealname, searchName)
//                .or().like(StrUtil.isNotBlank(searchName), SysUserEntity::getUsername, searchName)));
//    }
//
//    /**
//     * 查询角色
//     */
//    @Operation(summary = "查询角色")
//    @GetMapping("roles")
//    public Result<List<SysRoleEntity>> getRoles(String searchName) {
//        return Result.success(sysRoleService.list(Wrappers.
//                <SysRoleEntity>lambdaQuery().like(StrUtil.isNotBlank(searchName), SysRoleEntity::getRoleName, searchName)));
//    }
//
//    /**
//     * 查询岗位
//     *
//     */
//    @Operation(summary = "查询岗位")
//    @GetMapping("posts")
//    public Result<List<SysPostEntity>> getPosts(String searchName) {
//        return Result.success(sysPostService.list(Wrappers.
//                <SysPostEntity>lambdaQuery().like(StrUtil.isNotBlank(searchName), SysPostEntity::getPostName, searchName)));
//    }
//
//}
