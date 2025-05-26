package cn.szhg.smartbrain.modeling.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.admin.constant.MenuTypeEnum;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserModelCustomFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.base.utils.RemoteCallWrapper;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MenuNavigationMapper;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.MenuWithUntreatedCountVO;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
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


    @Autowired
    private SysMenuFacadeService sysMenuFacadeService;


    @Autowired
    private SysUserModelCustomFacadeService sysUserModelCustomFacadeService;

    @Override
    public List<MenuWithUntreatedCountVO> getSysMenus() {


        /** 获取当前用户id*/
        // TODO: 2025/4/17  人员
        String userId = (String) StpUtil.getLoginId();
//        String userId = userEntity.getId();
//        String userId = "bb93eb6343fb457889e58c4da206e9f5";
        // 定义海关代码列表
        List<String> customsCodeConstantsList = CustomsConstants.CUSTOMS_CODE_LIST;

        // todo 获取 customs_code 数据权限 List<String>
        // TODO

//        List<String> customsCodeList = menuNavigationMapper.getCustomsCodeList(userId);


        /** 获取当前人员对应菜单权限*/
        // todo 使用 rpc 来调用 查询 sys_user_model_custom 得到权限关区号码

        MultiResponse<MenuInfo> menuInfosResponse = sysMenuFacadeService.getMenuInfosByUserId(userId, MenuTypeEnum.MODEL.getValue());
        if (!menuInfosResponse.getSuccess()) {
            log.error("获取菜单信息失败: {}", menuInfosResponse.getResponseMessage());
            return new ArrayList<>();
        }
        List<MenuInfo> menuInfos = menuInfosResponse.getDatas();


        List<UserModelCustomInfo> userModelCustomInfos = RemoteCallWrapper.call(sysUserModelCustomFacadeService::getUserModelCustomInfosByUserId, userId, true)
                .getDatas();

        List<String> customsCodeList = userModelCustomInfos.stream().
                map(UserModelCustomInfo::getCustomsCode)
                .filter(code -> code != null && !code.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        if (customsCodeList.contains("5300")) {
            customsCodeList.addAll(customsCodeConstantsList);
            customsCodeList = customsCodeConstantsList.stream().distinct().toList();
        }


        /** 为每个菜单项添加未处理数量*/
        //TODO infoId->tableName
        Map<String,String> tableNameByInfoId =new HashMap<>();

        return convertToSysMenusVo(menuInfos,tableNameByInfoId ,customsCodeList);
    }

    /**
     * 获取关区字典
     */
    @Override
    public List<CustomsCodeVo> getCustoms() {
        return menuNavigationMapper.getCustoms();
    }

    private List<MenuInfo> removeMenusInNames(List<MenuInfo> menuInfos, List<String> names) {
        return menuInfos.stream()
                .filter(Objects::nonNull)
                .filter(menu -> !names.contains(menu.getName()))
                .peek(menu -> {
                    if (menu.getChildMenu() != null) {
                        menu.setChildMenu(removeMenusInNames(menu.getChildMenu(), names));
                    }
                })
                .collect(Collectors.toList());
    }


    private List<MenuWithUntreatedCountVO> convertToSysMenusVo(List<MenuInfo> menuInfos, Map<String, String> tableNameByInfoId, List<String> customsCodeList) {
        if (CollectionUtils.isEmpty(menuInfos)) {
            return new ArrayList<>();
        }
        List<MenuWithUntreatedCountVO> sysMenusVos = new ArrayList<>();
        for (MenuInfo menuInfo : menuInfos) {

            //获取未处理数量
            Integer untreatedCount = getUntreatedCount(tableNameByInfoId.get(menuInfo.getInfoId()), customsCodeList);
            MenuWithUntreatedCountVO sysMenusVo = MenuWithUntreatedCountVO.from(menuInfo, untreatedCount);

            // 递归处理子菜单
            if (menuInfo.getChildMenu() != null && !menuInfo.getChildMenu().isEmpty()) {
                sysMenusVo.setChildMenu(convertToSysMenusVo(menuInfo.getChildMenu(), tableNameByInfoId, customsCodeList));
            }
            sysMenusVos.add(sysMenusVo);
        }
        return sysMenusVos;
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



