//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.system.entity.SysDeptPostEntity;
//import cn.szhg.tduck.system.entity.SysUserEntity;
//import cn.szhg.tduck.system.vo.SysDeptPostVO;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//
//import java.util.List;
//
///**
// * 部门岗位关系Mapper接口
// *
// * @author tduck-gen
// * @date 2022-06-06 16:25:10
// */
//
//public interface SysDeptPostMapper extends BaseMapper<SysDeptPostEntity> {
//
//    /**
//     * 分页查询部门岗位关系
//     *
//     * @param page     分页
//     * @param deptPost 查询条件
//     * @return 分页结果
//     */
//    Page<SysDeptPostVO> selectDeptPostPage(Page<SysDeptPostVO> page, @Param("deptPost") SysDeptPostEntity deptPost);
//
//    /**
//     * 查询用户岗位列表
//     *
//     * @param userId 用户Id
//     * @return 岗位id列表  sys_dept_post.post_id
//     */
//    List<String> selectPostListByUserId(String userId);
//
//    /**
//     * 获取用户所在部门的岗位
//     *
//     * @param userId 用户Id
//     * @return 用户所在部门的岗位id列表 sys_dept_post.id
//     */
//    List<String> selectDeptPostListByUserId(String userId);
//
//    /**
//     * 查询部门主管
//     *
//     * @param deptId 部门Id
//     * @return 部门主管
//     */
//    List<SysUserEntity> selectDeptLeader(String deptId);
//
//    /**
//     * 查询岗位用户列表
//     *
//     * @param postIds 岗位Id
//     * @return 用户列表
//     */
//    List<SysUserEntity> selectPostUserList(@Param("postIds") List<String> postIds);
//
//}
