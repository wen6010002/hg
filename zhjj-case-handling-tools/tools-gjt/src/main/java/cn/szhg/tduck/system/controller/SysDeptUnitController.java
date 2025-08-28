//package cn.szhg.tduck.system.controller;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.system.entity.SysDeptUnitEntity;
//import cn.szhg.tduck.system.request.DeptUnitRequest;
//import cn.szhg.tduck.system.service.SysDeptUnitService;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
///**
// * 部门关区关系
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 10:09:36
// */
//@Tag(name = "部门关区关系模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/dept/unit")
//public class SysDeptUnitController {
//
//    private final SysDeptUnitService sysDeptUnitService;
//
//    /**
//     * 根据用户ID查询权限
//     *
//     * @return 权限列表
//     */
//    @Operation(summary = "根据用户ID查询权限")
//    @GetMapping("/selectUnitByUserId")
//    public Result<?> selectUnitByUserId() {
//        return Result.success(sysDeptUnitService.selectUnitByUserId(SecurityUtils.getUserId()));
//    }
//
//    /**
//     * 根据部门Id分页查询权限
//     */
//    @Operation(summary = "根据部门Id分页查询权限")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysDeptUnitEntity> page, SysDeptUnitEntity entity) {
//        return Result.success(sysDeptUnitService.pageQueryUnitByDeptId(page, entity));
//    }
//
//    /**
//     * 获取详情
//     */
//    @Operation(summary = "获取详情")
//    @GetMapping(value = "/{id}")
//    public Result<?> getInfo(@PathVariable String id) {
//        return Result.success(sysDeptUnitService.getById(id));
//    }
//
//    /**
//     * 增加关系
//     */
//    @Operation(summary = "增加关系")
//    @PostMapping
//    public Result<?> save(@RequestBody SysDeptUnitEntity entity) {
//        List<SysDeptUnitEntity> list = sysDeptUnitService.list(Wrappers.<SysDeptUnitEntity>lambdaQuery()
//                .eq(SysDeptUnitEntity::getDeptId, entity.getDeptId()).eq(SysDeptUnitEntity::getUnitId, entity.getUnitId())
//        );
//        if (!list.isEmpty()) {
//            return Result.success(null, "关系已存在");
//        }
//        return Result.success(sysDeptUnitService.save(entity));
//    }
//
//    /**
//     * 授权状态修改
//     */
//    @Operation(summary = "授权状态修改")
//    @GetMapping("/changeAuth")
//    public Result<?> changeAuth(SysDeptUnitEntity entity) {
//        if (ObjectUtil.isNull(entity.getId())) {
//            List<SysDeptUnitEntity> list = sysDeptUnitService.list(Wrappers.<SysDeptUnitEntity>lambdaQuery()
//                    .eq(SysDeptUnitEntity::getDeptId, entity.getDeptId()).eq(SysDeptUnitEntity::getUnitId, entity.getUnitId())
//            );
//            if (!list.isEmpty()) {
//                return Result.success(null, "关系已存在");
//            }
//            return Result.success(sysDeptUnitService.save(entity));
//        } else {
//            return Result.success(sysDeptUnitService.removeById(entity.getId()));
//        }
//    }
//
//    /**
//     * 修改关系
//     */
//    @Operation(summary = "修改关系")
//    @PutMapping
//    public Result<?> update(@RequestBody SysDeptUnitEntity entity) {
//        return Result.success(sysDeptUnitService.updateById(entity));
//    }
//
//    /**
//     * 删除关系
//     */
//    @Operation(summary = "删除关系")
//    @DeleteMapping("/{ids}")
//    public Result<?> delete(@PathVariable List<Long> ids) {
//        return Result.success(sysDeptUnitService.removeByIds(ids));
//    }
//
//    /**
//     * 批量增加增加关系
//     */
//    @Operation(summary = "批量增加增加关系")
//    @GetMapping("/batch/save")
//    public Result<?> batchSave(@RequestBody DeptUnitRequest request) {
//        if (ObjectUtil.isEmpty(request.getUnitIds())) {
//            return Result.success(null, "没有海关数据");
//        }
//        String deptId = request.getDeptId();
//        boolean isSave = false;
//        for (String unitId : request.getUnitIds()) {
//            List<SysDeptUnitEntity> list = sysDeptUnitService.list(
//                    new QueryWrapper<SysDeptUnitEntity>().lambda()
//                            .eq(SysDeptUnitEntity::getDeptId, deptId)
//                            .eq(SysDeptUnitEntity::getUnitId, unitId)
//            );
//            if (list.isEmpty()) {
//                SysDeptUnitEntity relation = new SysDeptUnitEntity();
//                relation.setDeptId(deptId);
//                relation.setUnitId(unitId);
//                sysDeptUnitService.save(relation);
//                isSave = true;
//            }
//        }
//        return Result.success(isSave);
//    }
//
//}
