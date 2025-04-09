package cn.szhg.mastersync.infrastructure.mysql.mapper;

import cn.szhg.mastersync.domain.entity.master.SysDept;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author 30597
* @description 针对表【sys_dept】的数据库操作Mapper
* @createDate 2025-03-28 15:08:50
* @Entity cn.szhg.mastersync.domain.SysDept
*/
public interface SysDeptMapper extends BaseMapper<SysDept> {

    String getIdByDeptSantongyiId(String deptSantongyiId);

    List<SysDept> selectAllIdAndParentIdForUpdate();
}




