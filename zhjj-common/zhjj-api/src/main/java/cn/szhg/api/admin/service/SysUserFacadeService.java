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
 * 用户信息管理服务接口
 * <p>
 * 提供用户的查询、认证、统计等核心功能。
 * 支持多种查询方式：按ID、按用户名、按部门等，以及分页查询和批量查询。
 * </p>
 *
 * @author 30597
 * @since 2025-04-14 11:32
 */
public interface SysUserFacadeService {
    /**
     * 根据用户ID获取用户详细信息
     * <p>
     * 查询指定用户的完整信息，包括用户名、真实姓名、所属部门、角色等。
     * 用于用户详情展示、个人信息管理等场景。
     * </p>
     *
     * @param userId 用户唯一标识ID，不能为空
     * @return 包含用户详细信息的响应对象
     *         如果用户不存在，返回success=false的响应
     * @apiNote 支持通过Dubbo RPC调用
     * @since 2025-04-14
     */
    SingleResponse<UserInfo> getUserInfoByUserId(String userId);


    /**
     * 批量查询多个用户的详细信息
     * <p>
     * 根据用户ID列表，批量查询这些用户的完整信息。
     * 用于用户列表展示、批量数据处理等场景。
     * </p>
     *
     * @param userIds 用户ID列表，不能为空
     * @return 包含用户信息列表的响应对象
     *         返回结果顺序与输入ID顺序可能不一致
     * @apiNote 推荐用于需要一次性查询多个用户信息的场景，减少RPC调用次数
     * @since 2025-04-14
     */
    MultiResponse<UserInfo> getUserInfoByUserIds(List<String> userIds);



    /**
     * 分页查询用户信息列表
     * <p>
     * 支持按多种条件分页查询用户数据。
     * 可按用户名、真实姓名、部门、状态等条件进行模糊查询和分页。
     * 用于用户管理页面的列表展示。
     * </p>
     *
     * @param request 用户分页查询请求对象，包含：
     *                <ul>
     *                  <li>currentPage: 当前页码（从1开始）</li>
     *                  <li>pageSize: 每页记录数</li>
     *                  <li>其他查询条件：如用户名、真实姓名、部门ID等（可选）</li>
     *                </ul>
     * @return 包含分页数据的响应对象
     *         返回结果包含：当前页用户列表、总记录数、总页数等分页信息
     * @apiNote 用于用户管理页面的列表查询功能
     * @since 2025-04-14
     */
    PageResponse<UserInfo> pageQuery(UserPageQueryRequest request);

    /**
     * 根据用户名获取用户信息
     * <p>
     * 通过用户登录名（username）精确查询用户信息。
     * 用于用户登录、用户名唯一性校验等场景。
     * </p>
     *
     * @param username 用户登录名，不能为空
     * @return 包含用户详细信息的响应对象
     *         如果用户不存在，返回success=false的响应
     * @apiNote 用户名在系统中具有唯一性
     * @since 2025-04-14
     */
    SingleResponse<UserInfo> getUserInfoByUsername(String username);

    /**
     * 根据用户名和密码验证用户身份并获取用户信息
     * <p>
     * 用于用户登录验证场景。
     * 验证用户名和密码是否匹配，如果匹配则返回用户信息。
     * </p>
     *
     * @param username 用户登录名，不能为空
     * @param password 用户密码（明文或加密后的密文，根据系统配置），不能为空
     * @return 包含用户详细信息的响应对象
     *         如果用户名或密码错误，返回success=false的响应
     * @apiNote 密码验证规则依赖系统配置，可能支持MD5、BCrypt等加密方式
     * @deprecated 建议使用独立的认证服务（zhjj-auth）进行登录验证
     * @since 2025-04-14
     */
    SingleResponse<UserInfo> getUserInfoByUserNameAndPassword(String username, String password);


    /**
     * 根据用户模型自定义条件查询用户信息
     * <p>
     * 支持基于用户自定义模型字段的动态查询。
     * 返回Map结构的用户数据，用于灵活的数据处理场景。
     * </p>
     *
     * @param userModelCustomInfo 用户模型自定义查询条件对象
     *                            包含动态查询字段和条件
     * @return 用户信息的Map列表，每个Map代表一个用户的字段-值映射
     *         键为字段名，值为字段值
     * @apiNote 用于数据权限场景下的自定义查询
     * @since 2025-04-14
     */
    List<Map<String, String>> getUserInfo(UserModelCustomInfo userModelCustomInfo);

    /**
     * 根据关键字（用户名或真实姓名）模糊查询用户信息
     * <p>
     * 支持通过用户名或真实姓名进行模糊匹配查询。
     * 用于用户搜索、快速查找等场景。
     * </p>
     *
     * @param keyWord 搜索关键字，支持用户名或真实姓名的模糊匹配，不能为空
     * @return 包含匹配用户信息的响应对象
     *         返回第一个匹配的用户，如果没有匹配结果则返回失败响应
     * @apiNote 用于用户搜索框的快速查询功能
     * @since 2025-04-14
     */
    SingleResponse<UserInfo> getUserInfoByUsernameOrRealName(String keyWord);


    /**
     * 统计旅检覆盖人数
     * <p>
     * 统计系统中旅检业务覆盖的人员总数。
     * 旅检是指旅客进出境行李物品检查业务。
     * </p>
     *
     * @return 包含旅检覆盖人数的响应对象
     *         返回Long类型的人数统计值
     * @apiNote 用于业务统计报表和数据大屏展示
     * @since 2025-04-14
     */
    SingleResponse<Long> getCoveredPeopleNumber();


    /**
     * 获取所有海关关员的关号和姓名列表
     * <p>
     * 查询系统中所有海关关员的基础信息（关号、姓名）。
     * 关号是海关工作人员的唯一编号。
     * 用于智慧大脑模块的数据分析、审像模块的关号映射等场景。
     * </p>
     *
     * @return 包含关员信息列表的响应对象
     *         返回用户信息列表，主要包含关号（工号）和姓名字段
     * @apiNote 专用于海关业务系统，用于关员关号映射和数据关联
     * @since 2025-04-14
     */
    MultiResponse<UserInfo> selectUserInfo();

    /**
     * 干部廉政档案分页查询
     * <p>
     * 用于纪检监察系统的干部廉政档案管理功能。
     * 支持按多种条件分页查询干部的廉政档案信息。
     * </p>
     *
     * @param request 廉政档案查询请求对象，包含：
     *                <ul>
     *                  <li>currentPage: 当前页码</li>
     *                  <li>pageSize: 每页记录数</li>
     *                  <li>其他查询条件：如姓名、部门、时间范围等</li>
     *                </ul>
     * @return 包含分页数据的响应对象
     *         返回干部廉政档案的分页列表，包含用户基本信息和同步状态
     * @apiNote 用于纪检监察模块的干部廉政档案管理功能
     * @since 2025-04-14
     */
    PageResponse<SysUserSynVO> selectMyPage(LianzhengRequest request);

    /**
     * 统计指定部门的用户数量
     * <p>
     * 查询指定部门下的用户总数及相关统计信息。
     * 用于组织架构分析、人员统计等场景。
     * </p>
     *
     * @param deptId 部门唯一标识ID，不能为空
     * @return 包含部门人数统计信息的响应对象
     *         返回该部门的用户数量及其他统计数据
     * @apiNote 用于部门管理页面的人数统计展示
     * @since 2025-04-14
     */
    SingleResponse<UserNumInDeptVO> getCountByDept(String deptId);
}
