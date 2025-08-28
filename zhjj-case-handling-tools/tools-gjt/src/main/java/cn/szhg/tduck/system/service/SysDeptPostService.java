//package cn.szhg.tduck.system.service;
//
//import cn.szhg.tduck.system.entity.SysDeptPostEntity;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.vo.SysDeptPostVO;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//
//import java.util.List;
//
///**
// * 部门岗位关系Service接口
// *
// * @author tduck-gen
// * @date 2022-06-06 16:25:10
// */
//public interface SysDeptPostService extends IService<SysDeptPostEntity> {
//
//    /***
//     * 分页查询部门岗位关系
//     * @param page 分页对象
//     * @param deptPost 分页查询参数
//     * @return 分页结果
//     */
//    Page<SysDeptPostVO> page(Page<SysDeptPostVO> page, SysDeptPostEntity deptPost);
//
//    /**
//     * 根据用户ID获取岗位选择框列表
//     *
//     * @param userId 用户ID
//     * @return 选中岗位ID列表
//     */
//    List<String> getPostListByUserId(String userId);
//
//
//    /**
//     * 获取用户所在部门的岗位
//     *
//     * @param userId 用户ID
//     * @return 选中岗位ID列表
//     */
//    List<String> getDeptPostListByUserId(String userId);
//
//
//    /**
//     * 查询部门主管
//     *
//     * @param deptId 部门ID
//     * @return 主管用户Id
//     */
//    SysUserEntity getDeptLeader(String deptId);
//
//    /**
//     * 查询岗位用户列表
//     *
//     * @param postId 岗位Id
//     * @return 用户列表
//     */
//    List<SysUserEntity> getPostUserList(List<String> postId);
//}
