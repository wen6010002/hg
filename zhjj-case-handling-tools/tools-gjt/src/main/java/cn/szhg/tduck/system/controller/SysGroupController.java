//package cn.szhg.tduck.system.controller;
//
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.system.entity.SysGroupEntity;
//import cn.szhg.tduck.system.service.SysGroupService;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//
///**
// * 用户组 Controller
// *
// * @author tduck-gen
// * @date 2022-05-17 14:26:06
// */
//@Tag(name = "用户组模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/group")
//public class SysGroupController {
//    private final SysGroupService sysGroupService;
//
//    /**
//     * 查询我创建的用户组
//     */
//    @Operation(summary = "查询我创建的用户组")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysGroupEntity> page, SysGroupEntity group) {
//        group.setCreateBy(SecurityUtils.getUsername());
//        return Result.success(sysGroupService.queryPage(page, group));
//    }
//
//    /**
//     * 获取详情
//     */
//    @Operation(summary = "获取详情")
//    @GetMapping(value = "/{id}")
//    public Result<?> getInfo(@PathVariable String id) {
//        return Result.success(sysGroupService.getById(id));
//    }
//
//    /**
//     * 增加
//     */
//    @Operation(summary = "增加")
//    @PostMapping
//    public Result<?> save(@RequestBody SysGroupEntity entity) {
//        entity.setCreateBy(SecurityUtils.getUsername());
//        return Result.success(sysGroupService.save(entity));
//    }
//
//    /**
//     * 修改
//     */
//    @Operation(summary = "修改")
//    @PutMapping
//    public Result<?> update(@RequestBody SysGroupEntity entity) {
//        return Result.success(sysGroupService.updateById(entity));
//    }
//
//    /**
//     * 删除
//     */
//    @Operation(summary = "删除")
//    @DeleteMapping("/{ids}")
//    public Result<?> delete(@PathVariable List<Long> ids) {
//        return Result.success(sysGroupService.removeByIds(ids));
//    }
//
//}
