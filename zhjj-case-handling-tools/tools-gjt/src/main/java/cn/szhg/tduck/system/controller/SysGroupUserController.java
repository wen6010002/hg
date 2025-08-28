//package cn.szhg.tduck.system.controller;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.common.constant.CommonConstants;
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.system.entity.SysGroupUserEntity;
//import cn.szhg.tduck.system.request.GroupUserRequest;
//import cn.szhg.tduck.system.service.SysGroupUserService;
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
// * 用户组用户关系 SysGroupUserController
// *
// * @author WuChaoRun
// * @createTime 2023/3/8 10:09:36
// */
//@Tag(name = "用户组用户关系模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/group/user")
//public class SysGroupUserController {
//    private final SysGroupUserService sysGroupUserService;
//
//    /**
//     * 分页查询
//     */
//    @Operation(summary = "分页查询")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysGroupUserEntity> page, SysGroupUserEntity entity) {
//        return Result.success(sysGroupUserService.page(page, QueryWrapperUtils.toSimpleQuery(entity)));
//    }
//
//    /**
//     * 获取详情
//     */
//    @Operation(summary = "获取详情")
//    @GetMapping(value = "/{id}")
//    public Result<?> getInfo(@PathVariable String id) {
//        return Result.success(sysGroupUserService.getById(id));
//    }
//
//    /**
//     * 增加
//     */
//    @Operation(summary = "增加")
//    @PostMapping
//    public Result<?> save(@RequestBody SysGroupUserEntity entity) {
//        return Result.success(sysGroupUserService.save(entity));
//    }
//
//    /**
//     * 修改
//     */
//    @Operation(summary = "删除")
//    @PutMapping
//    public Result<?> update(@RequestBody SysGroupUserEntity entity) {
//        return Result.success(sysGroupUserService.updateById(entity));
//    }
//
//    /**
//     * 删除
//     */
//    @Operation(summary = "删除")
//    @DeleteMapping("/{ids}")
//    public Result<?> delete(@PathVariable List<Long> ids) {
//        return Result.success(sysGroupUserService.removeByIds(ids));
//    }
//
//    /**
//     * 管理用户组,批量分配用户
//     */
//    @Operation(summary = "管理用户组,批量分配用户")
//    @PostMapping("/batch/add")
//    public Result<?> batchAdd(@RequestBody GroupUserRequest group) {
//        String groupId = group.getGroupId();
//        List<SysGroupUserEntity> userList = group.getUserList();
//        if (ObjectUtil.isEmpty(userList)) {
//            return Result.success(Boolean.FALSE, "没有用户可分配");
//        }
//        for (SysGroupUserEntity user : userList) {
//            user.setGroupId(groupId);
//            if (ObjectUtil.isNull(sysGroupUserService.getOne(QueryWrapperUtils.toSimpleQuery(user).last(CommonConstants.SQL_LIMIT_ONE)))) {
//                sysGroupUserService.save(user);
//            }
//        }
//        return Result.success(Boolean.TRUE, "分配成功");
//    }
//
//}
