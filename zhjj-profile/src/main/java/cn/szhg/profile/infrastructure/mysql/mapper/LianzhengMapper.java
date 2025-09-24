package cn.szhg.profile.infrastructure.mysql.mapper;

import cn.szhg.profile.vo.lianzheng.SysUserSynVO;
import cn.szhg.profile.vo.lianzheng.UserNumInDeptVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 干部廉政档案数据访问层
 *
 * @author jinwuang
 */
@Mapper
public interface LianzhengMapper {

    /**
     * 干部廉政档案-分页查询
     *
     * @param page 分页参数
     * @param code 关号
     * @param name 姓名
     * @return 分页查询结果
     */
    Page<SysUserSynVO> selectMyPage(Page<SysUserSynVO> page, @Param("code") String code, @Param("name") String name);

    /**
     * 干部廉政档案-搜索(按部门搜索)统计
     *
     * @param deptId 部门Id
     * @return 部门人员统计信息
     */
    UserNumInDeptVO getPeopleInfoByStatics(String deptId);

    /**
     * 获取干部信息
     * 部门路径
     *
     * @return 干部信息列表，包含部门路径
     */
    @Select("select code, path from sys_user_syn where del_flag = 0")
    List<SysUserSynVO> getUserSynList();
}
