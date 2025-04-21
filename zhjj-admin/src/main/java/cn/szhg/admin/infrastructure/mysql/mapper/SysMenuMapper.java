package cn.szhg.admin.infrastructure.mysql.mapper;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.admin.domain.entity.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author lichong
* @description 针对表【sys_menu】的数据库操作Mapper
* @createDate 2025-04-16 10:40:50
* @Entity cn.szhg.admin.domain.po.SysDept
*/
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    List<SysMenu> getMenhuMenu(String name);

    /**
     * 根据用户ID查询对应的菜单ID列表
     * @param userId 用户ID
     * @return 菜单ID列表
     */
    List<String> getMenuIdsByUserId(String userId,String type);


}




