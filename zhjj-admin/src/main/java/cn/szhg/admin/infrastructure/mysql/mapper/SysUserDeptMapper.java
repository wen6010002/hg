package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.SysUserDept;
import cn.szhg.api.admin.response.data.UserDeptRelation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_user_dept(用户-部门表)】的数据库操作Mapper
* @createDate 2025-04-14 10:40:01
* @Entity cn.szhg.admin.domain.po.SysUserDept
*/
public interface SysUserDeptMapper extends BaseMapper<SysUserDept> {

    // 根据用户ID和部门ID查询关系
    SysUserDept getByUserIdAndDeptId(String userId, String deptId);

    // 根据部门ID和排序查询用户
    List<SysUser> getUsersByDeptIdAndSort(String deptId, Integer sort);

    /**
     * 获取用户-部门信息
     * @return 用户-部门信息列表
     */
    @Select("select dept_id, user_id from sys_user_dept where del_flag = '0'")
    List<UserDeptRelation> getAllUserDeptRelations();
}




