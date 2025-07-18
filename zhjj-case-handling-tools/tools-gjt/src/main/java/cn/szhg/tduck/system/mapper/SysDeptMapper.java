//package cn.szhg.tduck.system.mapper;
//
//import cn.szhg.tduck.framework.datapermission.annotation.DataColumn;
//import cn.szhg.tduck.framework.datapermission.annotation.DataPermission;
//import cn.szhg.tduck.system.entity.SysDeptEntity;
//import com.baomidou.mybatisplus.core.conditions.Wrapper;
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.baomidou.mybatisplus.core.toolkit.Constants;
//
//import org.apache.ibatis.annotations.Mapper;
//import org.apache.ibatis.annotations.Param;
//import org.apache.ibatis.annotations.Select;
//
//import java.util.List;
//
//
///**
// * 部门管理 数据层
// *
// * @author smalljop
// */
//@Mapper
//public interface SysDeptMapper extends BaseMapper<SysDeptEntity> {
//
//    /**
//     * 查询部门列表
//     *
//     * @param queryWrapper 查询条件
//     * @return 部门列表
//     */
//    @DataPermission({@DataColumn(value = "id")})
//    @Select("select * from sys_dept ${ew.getCustomSqlSegment}")
//    List<SysDeptEntity> selectDeptList(@Param(Constants.WRAPPER) Wrapper<SysDeptEntity> queryWrapper);
//
//    /**
//     * 根据角色ID查询该角色有的部门列表信息
//     *
//     * @param roleId            角色ID
//     * @param deptCheckStrictly 部门树选择项是否关联显示
//     * @return 选中部门列表
//     */
//    List<String> selectDeptListByRoleId(@Param("roleId") String roleId, @Param("deptCheckStrictly") boolean deptCheckStrictly);
//
//    /**
//     * 查询部门是否存在用户（todo 目前是当前部门,无法判断该部门下面的子部门是否有用户,需要改进一下）
//     *
//     * @param deptId 部门ID
//     * @return 结果
//     */
//    int checkDeptExistUser(String deptId);
//
//    /**
//     * 校验有同一个父节点的部门名称是否唯一
//     *
//     * @param deptName 部门名称
//     * @param parentId 父部门ID
//     * @return 结果
//     */
//    SysDeptEntity checkDeptNameUnique(@Param("deptName") String deptName, @Param("parentId") String parentId);
//
//    /**
//     * 修改子元素关系
//     *
//     * @param depts 子元素
//     * @return 结果
//     */
//    int updateDeptChildren(@Param("depts") List<SysDeptEntity> depts);
//
//}
