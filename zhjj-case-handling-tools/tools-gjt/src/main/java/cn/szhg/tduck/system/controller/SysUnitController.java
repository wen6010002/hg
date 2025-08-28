//package cn.szhg.tduck.system.controller;
//
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.system.entity.SysUnitEntity;
//import cn.szhg.tduck.system.service.SysUnitService;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
// * 关区单位 SysXsxcCustomController
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 10:09:36
// */
//@Tag(name = "关区单位模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/unit")
//public class SysUnitController {
//    private final SysUnitService sysUnitService;
//
//    /**
//     * 分页查询
//     */
//    @Operation(summary = "分页查询")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysUnitEntity> page, SysUnitEntity unit) {
//        return Result.success(sysUnitService.page(page, QueryWrapperUtils.toSimpleQuery(unit)));
//    }
//
//    /**
//     * 获取详情
//     */
//    @Operation(summary = "获取详情")
//    @GetMapping(value = "/{unitId}")
//    public Result<?> getInfo(@PathVariable Long unitId) {
//        return Result.success(sysUnitService.getById(unitId));
//    }
//
//    /**
//     * 增加关区
//     */
//    @Operation(summary = "增加关区")
//    @PostMapping
//    public Result<?> save(@RequestBody SysUnitEntity unit) {
//        List<SysUnitEntity> list = sysUnitService.list(
//                new QueryWrapper<SysUnitEntity>().lambda()
//                        .eq(SysUnitEntity::getUnitName, unit.getUnitCode())
//        );
//        if (!list.isEmpty()) {
//            return Result.success(null, "数据已存在");
//        }
//        return Result.success(sysUnitService.saveOrUpdate(unit));
//    }
//
//    /**
//     * 修改关区
//     */
//    @Operation(summary = "修改关区")
//    @PutMapping
//    public Result<?> update(@RequestBody SysUnitEntity unit) {
//        return Result.success(sysUnitService.updateById(unit));
//    }
//
//    /**
//     * 删除关区
//     */
//    @Operation(summary = "删除关区")
//    @DeleteMapping("/{unitIds}")
//    public Result<?> delete(@PathVariable List<Long> unitIds) {
//        return Result.success(sysUnitService.removeByIds(unitIds));
//    }
//}
