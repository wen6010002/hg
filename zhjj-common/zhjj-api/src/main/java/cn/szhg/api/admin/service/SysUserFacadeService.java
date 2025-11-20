package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.response.PageResponse;
import cn.szhg.base.response.SingleResponse;

import java.util.List;
import java.util.Map;

/**
 * @author 30597
 * @since 2025-04-14 11:32
 */
public interface SysUserFacadeService {
    /**
     * 获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    SingleResponse<UserInfo> getUserInfoByUserId(String userId);


    /**
     * 获取用户信息
     *
     * @param userIds 用户ID
     * @return 用户信息
     */
    MultiResponse<UserInfo> getUserInfoByUserIds(List<String> userIds);



    /**
     * 分页获取用户信息
     *
     * @param request 用户查询请求
     * @return 用户信息列表
     */
    PageResponse<UserInfo> pageQuery(UserPageQueryRequest request);
    /**
     * 获取用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    SingleResponse<UserInfo> getUserInfoByUsername(String username);

    /**
     * 获取用户信息
     *
     * @param username 用户名
     * @param password 密码
     * @return 用户信息
     */
    SingleResponse<UserInfo> getUserInfoByUserNameAndPassword(String username, String password);


    List<Map<String, String>> getUserInfo(UserModelCustomInfo userModelCustomInfo);

    /**
     * 根据用户名或真实名获取用户信息
     * @param keyWord 用户名或真实名
     * @return 用户信息
     */
    SingleResponse<UserInfo> getUserInfoByUsernameOrRealName(String keyWord);


    /**
     * 统计旅检覆盖人数
     * @return 人数
     *
     */
    SingleResponse<Long> getCoveredPeopleNumber();


    /**
     * 获取所有关员的关号和名称
     * 智慧大脑-需要关员关号和姓名的列表，审像模块需要做关号映射
     * @return 关员信息
     */
    MultiResponse<UserInfo> selectUserInfo();

    /**
     * 干部廉政档案-分页查询
     *
     * @param request 用户查询请求
     * @return 分页查询结果
     */
    PageResponse<SysUserSynVO> selectMyPage(LianzhengRequest request);

    SingleResponse<UserNumInDeptVO> getCountByDept(String deptId);
}
