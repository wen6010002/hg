package cn.szhg.oa.controller;


import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户结构信息查询控制器
 * @author lichong
 * @since 2025-08-20
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final SysUserDeptFacadeService sysUserDeptFacadeService;

    private final SysUserFacadeService sysUserFacadeService;
    /**
     * @param userId 用户id
     * @return 部门信息
     */
    @GetMapping("/dept/{userId}")
    public Result<?> getDeptInfoByUserId(@PathVariable String userId) {
        return Result.success(sysUserDeptFacadeService.getDeptsByUserId(userId).getDatas());
    }



    /**
     * @param keyWord 关键字
     * @return 用户信息
     */
    @GetMapping("/user/{keyWord}")
    public Result<UserInfo> getUserInfoByUsernameOrRealName(@PathVariable String keyWord) {
        return Result.success(sysUserFacadeService.getUserInfoByUsernameOrRealName(keyWord).getData());
    }



    /**
     * @param userId 用户的id
     * @return 审批结构树
     */
    @GetMapping("/check/{userId}")
    public Result<?> getCheckUser(@PathVariable String userId) {
        return Result.success(sysUserDeptFacadeService.getCheckUser(userId).getDatas());
    }


}
