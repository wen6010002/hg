package cn.szhg.api.admin.service;

import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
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
     *  select count(*) from (
     *                                  select 1 from zhjj_oa.sys_dept d inner join zhjj_oa.sys_user_dept m on d.id = m.dept_id
     *                                  where (dept_all_path like '%皇岗海关%旅检_科%'
     *                                      or dept_all_path like '%沙头角海关%旅检一科%'
     *                                      or dept_all_path like '%沙头角海关%旅检二科%'
     *                                      or dept_all_path like '%沙头角海关%中英街旅检%科%'
     *                                      or dept_all_path like '%深圳湾海关%旅检九科%'
     *                                      or dept_all_path like '%深圳湾海关%旅检十科%'
     *                                      or dept_all_path like '%深圳湾海关%旅检十一科%'
     *                                      or dept_all_path like '%深圳湾海关%旅检十二科%'
     *                                      or dept_all_path like '%文锦渡海关%旅检五科%'
     *                                      or dept_all_path like '%文锦渡海关%旅检六科%')
     *                                    and d.del_flag = 0
     *                                  group by m.user_id
     *                              )
     */
//    SingleResponse<Long> getCoveredPeopleNumber();


    /**
     *获取关员信息
     * @return 关员信息
     *  SELECT realname as realName, username as userName FROM  zhjj_oa.sys_user where del_flag = 0
     *  需要关员关号和姓名的列表，审像模块需要做关号映射
     */
//    List<UserInfo> selectUserInfo();
}
