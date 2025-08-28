//package cn.szhg.tduck.system.controller;
//
//
//import cn.hutool.core.collection.CollectionUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.common.constant.CommonConstants;
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.system.constant.UserConstants;
//import cn.szhg.tduck.system.constant.enums.SystemStatusEnum;
//import cn.szhg.tduck.system.entity.SysDeptEntity;
//import cn.szhg.tduck.system.service.SysDeptService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
///**
// * 部门信息
// *
// * @author smalljop
// */
//@Tag(name = "部门管理模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/dept")
//public class SysDeptController {
//
//    private final SysDeptService deptService;
//
//    /**
//     * 获取部门列表
//     */
//    @Operation(summary = "获取部门列表")
//    @PreAuthorize("@ss.hasPermi('system:dept:list')")
//    @GetMapping("/list")
//    public Result<?> list(SysDeptEntity dept) {
//        return Result.success(deptService.getDeptList(dept));
//    }
//
//    /**
//     * 根据部门id列表获取部门列表
//     */
//    @Operation(summary = "根据部门id列表获取部门列表")
//    @GetMapping("/listByDeptIds")
//    public Result<?> listDeptListByDeptIdList(@RequestParam("deptIds") List<String> deptIds) {
//        return Result.success(deptService.list(Wrappers.<SysDeptEntity>lambdaQuery().in(SysDeptEntity::getId, deptIds)));
//    }
//
//    /**
//     * 查询部门列表（排除节点）
//     */
//    @Operation(summary = "查询部门列表（排除节点）")
//    @PreAuthorize("@ss.hasPermi('system:dept:list')")
//    @GetMapping("/list/exclude/{deptId}")
//    public Result<?> excludeChild(@PathVariable(value = "deptId", required = false) String deptId) {
//        List<SysDeptEntity> depts = deptService.list();
//        if (StrUtil.isNotBlank(deptId)) {
//            depts.removeIf(d -> ObjectUtil.equals(d.getId(), deptId)
//                    || CollectionUtil.contains(StrUtil.split(d.getParentIds(), ","), deptId));
//        }
//        return Result.success(depts);
//    }
//
//    /**
//     * 根据部门编号获取详细信息
//     */
//    @Operation(summary = "根据部门编号获取详细信息")
//    @PreAuthorize("@ss.hasPermi('system:dept:query')")
//    @GetMapping(value = "/{deptId}")
//    public Result<?> getInfo(@PathVariable String deptId) {
//        return Result.success(deptService.getById(deptId));
//    }
//
//    /**
//     * 获取部门下拉树列表
//     */
//    @Operation(summary = "获取部门下拉树列表")
//    @GetMapping("/selectTree")
//    public Result<?> selectDeptTree(SysDeptEntity dept) {
//        List<SysDeptEntity> depts = deptService.list(QueryWrapperUtils.toSimpleQuery(dept));
//        return Result.success(deptService.buildDeptTreeSelect(depts));
//    }
//
//    /**
//     * 加载对应角色部门列表树
//     */
//    @Operation(summary = "加载对应角色部门列表树")
//    @GetMapping(value = "/selectTreeByRoleId/{roleId}")
//    public Result<?> selectDeptTreeByRoleId(@PathVariable("roleId") String roleId) {
//        List<SysDeptEntity> depts = deptService.list();
//        Map<String, Object> result = new HashMap<>(16);
//        result.put("checkedKeys", deptService.getDeptListByRoleId(roleId));
//        result.put("depts", deptService.buildDeptTreeSelect(depts));
//        return Result.success(result);
//    }
//
//    /**
//     * 新增部门
//     */
//    @Operation(summary = "新增部门")
//    @PreAuthorize("@ss.hasPermi('system:dept:add')")
//    @PostMapping
//    public Result<?> save(@Validated @RequestBody SysDeptEntity dept) {
//        if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept))) {
//            return Result.failed("新增部门'" + dept.getName() + "'失败,同一上级部门下该部门名称已存在");
//        }
//        dept.setCreateBy(SecurityUtils.getUsername());
//        return Result.success(deptService.saveDept(dept));
//    }
//
//    /**
//     * 修改部门
//     */
//    @Operation(summary = "修改部门")
//    @PreAuthorize("@ss.hasPermi('system:dept:edit')")
//    @PutMapping
//    public Result<?> update(@Validated @RequestBody SysDeptEntity dept) {
//        if (UserConstants.NOT_UNIQUE.equals(deptService.checkDeptNameUnique(dept))) {
//            return Result.failed("修改部门'" + dept.getName() + "'失败,部门名称已存在");
//        } else if (dept.getParentId().equals(dept.getId())) {
//            return Result.failed("修改部门'" + dept.getName() + "'失败,上级部门不能是自己");
//        } else if (StrUtil.equals(SystemStatusEnum.DISABLE.getCode(), dept.getStatus())
//                && deptService.getNormalChildrenDeptById(dept.getId()) > 0) {
//            return Result.failed("该部门包含未停用的子部门！");
//        }
//        dept.setUpdateBy(SecurityUtils.getUsername());
//        return Result.success(deptService.updateDept(dept));
//    }
//
//    /**
//     * 删除部门
//     */
//    @Operation(summary = "删除部门")
//    @PreAuthorize("@ss.hasPermi('system:dept:remove')")
//    @DeleteMapping("/{deptId}")
//    public Result<?> delete(@PathVariable String deptId) {
//        if (deptService.hasChildByDeptId(deptId)) {
//            return Result.failed("存在下级部门,不允许删除");
//        }
//        if (deptService.checkDeptExistUser(deptId)) {
//            return Result.failed("部门存在用户,不允许删除");
//        }
//        return Result.success(deptService.removeById(deptId));
//    }
//
//    /**
//     * 根据部门名称获取部门id
//     */
//    @Operation(summary = "根据部门名称获取部门id")
//    @GetMapping("/query/{name}")
//    public Result<?> queryDeptByName(@PathVariable("name") String deptName) {
//        SysDeptEntity dept = deptService.getOne(Wrappers.<SysDeptEntity>lambdaQuery().eq(SysDeptEntity::getName, deptName).last(CommonConstants.SQL_LIMIT_ONE));
//        if (ObjectUtil.isNull(dept)) {
//            return Result.failed("该部门名称不存在");
//        }
//        return Result.success(dept.getId());
//    }
//
//}
