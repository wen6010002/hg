//package cn.szhg.tduck.system.controller;
//
//import cn.hutool.core.util.BooleanUtil;
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.common.constant.CacheConstants;
//import cn.szhg.tduck.common.util.CaffeineUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.system.constant.enums.AcheNameEnum;
//import cn.szhg.tduck.system.service.SysDeptService;
//import cn.szhg.tduck.system.service.SysUserService;
//import cn.szhg.tduck.system.util.TreeUtils;
//import cn.szhg.tduck.system.vo.TreeSelectVO;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
///**
// * 树模块
// *
// * @author smalljop
// */
//@Tag(name = "树模块")
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/system/tree")
//public class SysTreeController {
//
//    private final SysDeptService deptService;
//    private final SysUserService userService;
//    private final CaffeineUtils caffeineUtils;
//
//    @Value("${config.redis.dept_user_tree:false}")
//    private Boolean isUsingDeptUserTreeCookie;
//
//    /**
//     * 获取部门用户下拉树列表
//     */
//    @Operation(summary = "获取部门用户下拉树列表")
//    @GetMapping("/selectDeptUser")
//    @SuppressWarnings("unchecked")
//    public Result<?> selectDeptUser() {
//        List<TreeSelectVO> treeDeptUserSelectVOList;
//        if (BooleanUtil.isTrue(isUsingDeptUserTreeCookie)) {
//            if (ObjectUtil.isNull(caffeineUtils.get(CacheConstants.REDIS_DIRECTORY + AcheNameEnum.DEPT_USER_TREE.getAcheName()))) {
//                treeDeptUserSelectVOList = getDeptUserTree();
//                caffeineUtils.put(CacheConstants.REDIS_DIRECTORY + AcheNameEnum.DEPT_USER_TREE.getAcheName(), treeDeptUserSelectVOList);
//            } else {
//                treeDeptUserSelectVOList = (List<TreeSelectVO>) caffeineUtils.get(CacheConstants.REDIS_DIRECTORY + AcheNameEnum.DEPT_USER_TREE.getAcheName());
//            }
//        } else {
//            treeDeptUserSelectVOList = getDeptUserTree();
//        }
//        return Result.success(treeDeptUserSelectVOList);
//    }
//
//    /**
//     * 删除部门用户树
//     */
//    @Operation(summary = "删除部门用户树")
//    @GetMapping("/deleteTreeToken")
//    public Result<?> deleteTreeToken() {
//        if (ObjectUtil.isNull(caffeineUtils.get(CacheConstants.REDIS_DIRECTORY + AcheNameEnum.DEPT_USER_TREE.getAcheName()))) {
//            caffeineUtils.delete(CacheConstants.REDIS_DIRECTORY + AcheNameEnum.DEPT_USER_TREE.getAcheName());
//        }
//        return Result.success(Boolean.TRUE, "删除用户树成功");
//    }
//
//    /**
//     * 获取部门用户树
//     *
//     * @return 部门用户树
//     */
//    private List<TreeSelectVO> getDeptUserTree() {
//        List<TreeSelectVO> treeDeptUserSelectVOList;
//        List<TreeSelectVO> deptTreeSelectVOList = deptService.list().stream().map(TreeSelectVO::new).collect(Collectors.toList());
//        List<TreeSelectVO> usersTreeSelectVOList = userService.selectAllNormalUserList().stream().map(TreeSelectVO::new).collect(Collectors.toList());
//        treeDeptUserSelectVOList = TreeUtils.buildTreeSelect(deptTreeSelectVOList);
//        TreeUtils.appendBuildTreeSelect(treeDeptUserSelectVOList, usersTreeSelectVOList);
//        return treeDeptUserSelectVOList;
//    }
//
//}
