package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MenuNavigationMapper;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;



/**
 * 菜单导航的实现
 */
@Service
@Slf4j
public class MenuNavigationServiceImpl implements MenuNavigationService {

//    @Autowired
//    private UserEntity userEntity;

    @Autowired
    private MenuNavigationMapper menuNavigationMapper;

    @Override
    public List<SysMenusVo> getSysMenus() {



        /** 获取当前用户id*/
        // TODO: 2025/4/17  人员
//        String userId = userEntity.getId();
        String userId = "bb93eb6343fb457889e58c4da206e9f5";
        // 定义海关代码列表
        List<String> customsCodeConstantsList = CustomsConstants.CUSTOMS_CODE_LIST;

        // todo 获取 customs_code
        List<String> customsCodeList = menuNavigationMapper.getCustomsCodeList(userId);

        if (customsCodeList.contains("5300")) {
            customsCodeList.addAll(customsCodeConstantsList);
        }

        /** 获取当前人员对应菜单权限*/
        // todo 使用 rpc 来调用 查询 sys_user_model_custom 得到权限关区号码
        List<String> powerDataList = menuNavigationMapper.getPowerDataList(userId);
        List<SysMenusVo> sysMenusEntities = powerDataList.contains("5300")
                ? menuNavigationMapper.getMenusAdmin(userId)
                : menuNavigationMapper.getMenus(userId);

        /** 为每个菜单项添加未处理数量*/
        for (SysMenusVo menu : sysMenusEntities) {
            String tableName = menu.getModelTableName();
            int untreatedCount = getUntreatedCount(tableName, customsCodeList);
            menu.setUntreatedCount(untreatedCount);
        }

        /** 处理树状菜单条件*/
        List<String> menusList  = menuNavigationMapper.getMenusList();

        /** 构建树状菜单*/
        List<SysMenusVo> finalMenus = buildMenuTree(sysMenusEntities, menusList);
        return finalMenus;
    }

    /**
     * 获取关区字典
     */
    @Override
    public List<CustomsCodeVo> getCustoms() {
        return menuNavigationMapper.getCustoms();
    }


    /**
     * 获取指定表中未处理的数量
     */
    public int getUntreatedCount(String tableName, List<String> customsCodeList) {
        if (tableName == null || tableName.isEmpty()) {
            return 0;
        }
        String customsCodeString = customsCodeList.stream()
                .map(code -> "'" + code + "'")
                .collect(Collectors.joining(", "));
        return menuNavigationMapper.getUntreatedCount(tableName, customsCodeString);
    }


    /**
     * 构建菜单树
     *
     * @param sysMenusEntities 菜单实体列表
     * @param menusList        菜单代码列表（用于过滤顶级菜单）
     * @return 构建好的菜单树
     */
    private List<SysMenusVo> buildMenuTree(List<SysMenusVo> sysMenusEntities, List<String> menusList) {
        // 使用 Map 存储所有菜单，便于通过 ID 快速查找
        Map<String, SysMenusVo> menuMap = sysMenusEntities.stream()
                .collect(Collectors.toMap(SysMenusVo::getId, menu -> menu));

        // 遍历菜单列表，构建父子关系
        for (SysMenusVo menu : sysMenusEntities) {
            // 如果有父菜单，则将当前菜单添加到父菜单的子菜单列表中
            if (menu.getParentId() != null && menuMap.containsKey(menu.getParentId())) {
                SysMenusVo parentMenu = menuMap.get(menu.getParentId());
                if (parentMenu.getMenus() == null) {
                    parentMenu.setMenus(new ArrayList<>());
                }
                parentMenu.getMenus().add(menu);
            }
        }

        // 筛选出顶级菜单（parent_id 为 null 且 code 在 menusList 中）
        List<SysMenusVo> finalMenus = sysMenusEntities.stream()
                .filter(menu -> menu.getParentId() == null && menusList.contains(menu.getCode()))
                .collect(Collectors.toList());

        return finalMenus;
    }
}



