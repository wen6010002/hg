package cn.szhg.admin.domain.service.impl;

import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.SysPermission;
import cn.szhg.admin.domain.entity.convertor.SysMenuConvertor;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.service.SysPermissionService;
import cn.szhg.admin.domain.vo.MenhuMenuVo;
import cn.szhg.admin.infrastructure.mysql.mapper.SysMenuMapper;
import cn.szhg.api.admin.constant.MenuTypeEnum;
import cn.szhg.api.admin.response.data.MenuInfo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author lichong
* @description 针对表【sys_menu】的数据库操作Service实现
* @createDate 2025-04-16 10:40:50
*/
@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu>
    implements SysMenuService {

    @Override
    public List<MenhuMenuVo> getMenhuMenu(String userId) {
        // 获取门户导航栏菜单并判断是否能进行访问
        // 1.查询门户菜单
        List<SysMenu> sysMenuList = baseMapper.getMenhuMenu(MenuTypeEnum.MENHU.name());

        // 2.查询用户菜单信息
        List<String> menuIdsByUserId = this.getMenuIdsByUserId(userId,MenuTypeEnum.MENHU.name());

        //3.将sysMenuList转化为 List<MenhuMenuVo> sysMenuVoList 通过权限id比对来设置visitFlag
        List<MenhuMenuVo> sysMenuVoList = sysMenuList.stream()
                .map(sysMenu -> {
                    MenhuMenuVo menhuMenuVo = new MenhuMenuVo();
                    menhuMenuVo.setId(sysMenu.getId());
                    menhuMenuVo.setName(sysMenu.getName());
                    menhuMenuVo.setUrl(sysMenu.getUrl());
                    menhuMenuVo.setVisitFlag(menuIdsByUserId.contains(sysMenu.getId()));
                    menhuMenuVo.setParentId(sysMenu.getParentId());
                    return menhuMenuVo;
                })
                .collect(Collectors.toList());

        //4.通过父级id来设置childMenhuMenu
        for (MenhuMenuVo sysMenuVo : sysMenuVoList) {
            for (MenhuMenuVo childMenhuMenuVo : sysMenuVoList) {
                if (sysMenuVo.getId().equals(childMenhuMenuVo.getParentId())) {
                    sysMenuVo.getChildMenhuMenu().add(childMenhuMenuVo);
                }
            }
        }
        return sysMenuVoList;
    }

    @Override
    public List<String> getMenuIdsByUserId(String userId,String type) {
        // 直接调用Mapper中的方法查询用户对应的菜单ID列表
        return baseMapper.getMenuIdsByUserId(userId,type);
    }

    @Override
    public List<MenuInfo> getMenusByUserId(String userId, String type) {

        // 直接调用Mapper中的方法查询用户对应的所有菜单
        List<String> menuIds = this.getMenuIdsByUserId(userId,type);
        // 通过menuIdsByUserId来查询用户对应的所有菜单
        if (menuIds.isEmpty()) {
            return null;
        }
        // 使用 mp来查询sysMenu
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysMenu::getId, menuIds);
        wrapper.orderByAsc(SysMenu::getSort);
        List<SysMenu> sysMenus = baseMapper.selectList(wrapper);

        // 将sysMenu转化为MenuInfo并通过父级id来设置childMenu todo 填充一下
        List<MenuInfo> menuInfos = new ArrayList<>();



        return menuInfos;
    }
}




