package cn.szhg.profile.lianzheng.infrastructure.mysql.mapper;

import cn.szhg.profile.lianzheng.domain.entity.SysUserSyn;
import cn.szhg.profile.lianzheng.vo.UserNumInDeptVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LianzhengMapper {

    /**
     * 干部廉政档案-分页查询
     *
     * @param page 分页参数
     * @param code 关号
     * @param name 姓名
     */
    Page<SysUserSyn> selectMyPage(Page<SysUserSyn> page, @Param("code") String code, @Param("name") String name);

    /**
     * 干部廉政档案-搜索(按部门搜索)统计
     *
     * @param deptId 部门Id
     */
    UserNumInDeptVO getPeopleInfoByStatics(String deptId);

    /**
     * 获取干部信息
     * 部门路径
     */
    @Select("select sus.code, sus.path from sys_user_syn where del_flag = 0")
    List<SysUserSyn> getUserSynList();
}
