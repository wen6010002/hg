package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysDept;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_dept】的数据库操作Mapper
 * @createDate 2025-04-14 10:40:50
 * @Entity cn.szhg.admin.domain.po.SysDept
 */
public interface SysDeptMapper extends BaseMapper<SysDept> {

    List<SysDept> getByUserId(String userId);

    List<SysDept> selectPaiZhuJiJianDeptInfos();

    List<SysDept> selectPaiZhuJianDuGuanLiDeptInfos();

    /**
     * 根据部门ID获取sort字段
     * @param deptIds 部门ID列表
     * @return sort字段
     */
    List<SysDept> getSortByIds(List<String> deptIds);

    /**
     * 科室数统计
     * 统计符合条件的叶子节点科室总数
     *
     * @return 科室总数
     */
    Long getTotalDeptCount();
}




