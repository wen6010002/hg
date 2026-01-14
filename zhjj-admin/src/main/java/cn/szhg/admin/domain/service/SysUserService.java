package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.api.admin.request.LianzhengRequest;
import cn.szhg.api.admin.request.UserPageQueryRequest;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Service
* @createDate 2025-04-14 10:40:29
*/
public interface SysUserService extends IService<SysUser> {
    /**
     * 分页查询
     *
     * @param request
     * @return
     */
    PageResponse<SysUser> pageQuery(UserPageQueryRequest request, String deptId);
    PageResponse<SysUser> pageQuery(UserPageQueryRequest request);

    /**
     * 根据用户名查询用户信息
     *
     * @param username 用户名
     * @return SysUser 用户信息
     */
    SysUser findByUsername(String username);

    /**
     * 根据用户三统一ID列表获取用户列表
     *
     * @param userSantongyiIds 用户三统一ID列表
     * @return 用户列表
     */
    List<SysUser> getUsersByUserSantongyiId(List<String> userSantongyiIds);


    /**
     * 根据用户的关区代码和模型ID查询
     * @param customCode
     * @param modelCode
     * @return
     */
    List<Map<String, String>> getUserInfo(String customCode, String modelCode);

    /**
     * 根据用户名或真实名获取用户信息
     * @param keyWord 用户名或真实名
     * @return 用户信息
     */
    SysUser getUserInfoByUsernameOrRealName(String keyWord);


    /**
     * 获取旅检的监管人数
     * @return 监管人数
     */
    Long getCoveredPeopleNumber();

    /**
     * 干部廉政档案-分页查询
     *
     * @param request 分页查询请求
     * @return 分页查询结果
     */
    PageResponse<SysUserSynVO> selectMyPage(LianzhengRequest request);

    UserNumInDeptVO getCountByDept(String deptId);

    List<TreeNode> getAllUserTreeList();

    /**
     * 全量人口统计
     * 统计符合条件的用户总数
     *
     * @return 用户总数
     */
    Long getTotalUserCount();
}
