package cn.szhg.tduck.system.mapper;

import cn.szhg.tduck.system.entity.SysRoleDeptEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 角色与部门关联表 数据层
 *
 * @author smalljop
 */
@Mapper
public interface SysRoleDeptMapper extends BaseMapper<SysRoleDeptEntity> {

}
