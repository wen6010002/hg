package cn.szhg.tduck.system.mapper;

import cn.szhg.tduck.system.entity.SysRoleMenuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;


/**
 * 角色与菜单关联表 数据层
 *
 * @author smalljop
 */
@Mapper
public interface SysRoleMenuMapper extends BaseMapper<SysRoleMenuEntity> {

}
