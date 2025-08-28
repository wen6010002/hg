//package cn.szhg.tduck.system.controller;
//
//
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.framework.excel.util.ExcelUtils;
//import cn.szhg.tduck.framework.oplog.annotation.Log;
//import cn.szhg.tduck.framework.oplog.enums.BusinessType;
//import cn.szhg.tduck.system.constant.UserConstants;
//import cn.szhg.tduck.system.entity.SysPostEntity;
//import cn.szhg.tduck.system.service.SysPostService;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
///**
// * 岗位信息
// *
// * @author smalljop
// */
//@Tag(name = "岗位信息模块(停用)")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/post")
//public class SysPostController {
//    private final SysPostService postService;
//
//    /**
//     * 获取岗位列表
//     */
//    @PreAuthorize("@ss.hasPermi('system:post:list')")
//    @GetMapping("/page")
//    public Result<?> queryPage(Page<SysPostEntity> page, SysPostEntity post) {
//        return Result.success(postService.page(page, QueryWrapperUtils.toSimpleQuery(post)));
//    }
//
//    @Log(title = "岗位管理", businessType = BusinessType.EXPORT)
//    @PreAuthorize("@ss.hasPermi('system:post:export')")
//    @GetMapping("/export")
//    public void export(SysPostEntity post) {
//        List<SysPostEntity> list = postService.list(QueryWrapperUtils.toSimpleQuery(post));
//        ExcelUtils.exportExcel(list, "岗位数据", SysPostEntity.class);
//    }
//
//    /**
//     * 根据岗位编号获取详细信息
//     */
//    @PreAuthorize("@ss.hasPermi('system:post:query')")
//    @GetMapping(value = "/{postId}")
//    public Result<?> getInfo(@PathVariable Long postId) {
//        return Result.success(postService.getById(postId));
//    }
//
//    /**
//     * 新增岗位
//     */
//    @PreAuthorize("@ss.hasPermi('system:post:add')")
//    @Log(title = "岗位管理", businessType = BusinessType.INSERT)
//    @PostMapping
//    public Result<?> save(@Validated @RequestBody SysPostEntity post) {
//        if (UserConstants.NOT_UNIQUE.equals(postService.checkPostNameUnique(post))) {
//            return Result.failed("新增岗位'" + post.getPostName() + "'失败,岗位名称已存在");
//        } else if (UserConstants.NOT_UNIQUE.equals(postService.checkPostCodeUnique(post))) {
//            return Result.failed("新增岗位'" + post.getPostName() + "'失败,岗位编码已存在");
//        }
//        post.setCreateBy(SecurityUtils.getUsername());
//        return Result.success(postService.save(post));
//    }
//
//    /**
//     * 修改岗位
//     */
//    @PreAuthorize("@ss.hasPermi('system:post:edit')")
//    @Log(title = "岗位管理", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public Result<?> update(@Validated @RequestBody SysPostEntity post) {
//        if (UserConstants.NOT_UNIQUE.equals(postService.checkPostNameUnique(post))) {
//            return Result.failed("修改岗位'" + post.getPostName() + "'失败,岗位名称已存在");
//        } else if (UserConstants.NOT_UNIQUE.equals(postService.checkPostCodeUnique(post))) {
//            return Result.failed("修改岗位'" + post.getPostName() + "'失败,岗位编码已存在");
//        }
//        post.setUpdateBy(SecurityUtils.getUsername());
//        return Result.success(postService.updateById(post));
//    }
//
//    /**
//     * 删除岗位
//     */
//    @PreAuthorize("@ss.hasPermi('system:post:remove')")
//    @Log(title = "岗位管理", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{postIds}")
//    public Result<?> delete(@PathVariable List<String> postIds) {
//        return Result.success(postService.deletePostByIds(postIds));
//    }
//
//    /**
//     * 获取岗位选择框列表
//     */
//    @GetMapping("/selectOption")
//    public Result<?> selectOption() {
//        List<SysPostEntity> posts = postService.list();
//        return Result.success(posts);
//    }
//}
