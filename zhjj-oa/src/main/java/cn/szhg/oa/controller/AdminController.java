package cn.szhg.oa.controller;


import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 用户结构信息查询控制器
 * @author lichong
 * @since 2025-08-20
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {


    /**
     * @param userId 用户id
     * @return 部门信息
     */
    @GetMapping("/dept/{userId}")
    public Result<List<DeptInfo>> getDeptInfoByUserId(@PathVariable String userId) {
        // todo rpc调用远程  获取当前用户所在的部门
        return Result.success(null);
    }



    /**
     * @param keyWord 关键字
     * @return 用户信息
     */
    @GetMapping("/user/{keyWord}")
    public Result<UserInfo> getUserInfoByUsernameOrRealName(@PathVariable String keyWord) {
        // todo rpc调用远程  username like or realName like
        return Result.success(null);
    }



    /**
     * @param userId 用户的id
     * @return 审批结构树
     */
    @GetMapping("/check/{userId}")
    public Result<UserInfo> getCheckUser(@PathVariable String userId) {
        // todo rpc调用远程调用获取审批数状结构
        return Result.success(null);
    }


}
