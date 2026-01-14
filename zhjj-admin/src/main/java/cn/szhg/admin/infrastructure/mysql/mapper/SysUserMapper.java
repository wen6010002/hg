package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.api.admin.response.data.SysUserSynVO;
import cn.szhg.api.admin.response.data.UserNumInDeptVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
* @author 30597
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2025-04-14 10:40:29
* @Entity cn.szhg.admin.domain.po.SysUser
*/
public interface SysUserMapper extends BaseMapper<SysUser> {

    List<Map<String, String>> getUserInfo(@Param("customCode") String customCode, @Param("modelCode") String modelCode);

    Long getCoveredPeopleNumber();

//    /**
//     * 干部廉政档案-分页查询
//     *
//     * @param page 分页参数
//     * @param code 关号
//     * @param name 姓名
//     * @return 分页查询结果
//     */
//    Page<SysUserSynVO> selectMyPage(Page<SysUserSynVO> page, @Param("code") String code, @Param("name") String name, @Param("deptId")String deptId);

    /**
     * 干部廉政档案-分页查询
     *
     * @param page 分页参数
     * @param code 关号
     * @param name 姓名
     * @return 分页查询结果
     */
    Page<SysUserSynVO> selectMyPage(Page<SysUserSynVO> page,
                                    @Param("code") String code,
                                    @Param("name") String name,
                                    @Param("deptIds") Collection<String> deptIds);

    /**

    /**
     * 干部廉政档案-搜索(按部门搜索)统计
     *
     * @param deptIds 部门Id列表
     * @return 部门人员统计信息
     */
    UserNumInDeptVO getCountByDept(@Param("deptIds") Collection<String> deptIds);

    /**
     * 全量人口统计
     *
     * @return 符合条件的用户总数
     */
    Long getTotalUserCount();
}




