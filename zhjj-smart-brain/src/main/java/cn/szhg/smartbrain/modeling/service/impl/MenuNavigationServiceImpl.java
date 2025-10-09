package cn.szhg.smartbrain.modeling.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.api.admin.constant.MenuTypeEnum;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.api.admin.response.data.UserModelCustomInfo;
import cn.szhg.api.admin.service.SysMenuFacadeService;
import cn.szhg.api.admin.service.SysUserModelCustomsFacadeService;
import cn.szhg.base.response.MultiResponse;
import cn.szhg.base.utils.RemoteCallWrapper;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.MenuNavigationMapper;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ModelInfoMapper;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.MenuVO;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


/**
 * 菜单导航的实现
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class MenuNavigationServiceImpl implements MenuNavigationService {


    private final MenuNavigationMapper menuNavigationMapper;
    private final ModelInfoMapper modelInfoMapper;
    private final SysMenuFacadeService sysMenuFacadeService;
    private final SysUserModelCustomsFacadeService sysUserModelCustomsFacadeService;

    @Override
    public List<MenuVO> getSysMenus() {
        /* 获取当前用户id*/
        String userId = (String) StpUtil.getLoginId();
        log.info("当前用户id: {}",userId);
//        String userId = "1912039934597513221";
        // 获取当前用户的菜单信息
        MultiResponse<MenuInfo> menuInfosResponse = sysMenuFacadeService.getMenuInfosByUserId(userId, MenuTypeEnum.MODEL.getValue());
        if (!menuInfosResponse.getSuccess()) {
            log.error("获取菜单信息失败: {}", menuInfosResponse.getResponseMessage());
            return new ArrayList<>();
        }
        List<MenuInfo> menuInfos = menuInfosResponse.getDatas();

        //  使用 rpc 来调用 查询 sys_user_model_custom 得到权限关区号码
        List<UserModelCustomInfo> userModelCustomInfos = RemoteCallWrapper.call(sysUserModelCustomsFacadeService::getUserModelCustomsInfosByUserId, userId, true)
                .getDatas();

        List<String> customsCodeList = userModelCustomInfos.stream().
                map(UserModelCustomInfo::getCustomsCode)
                .filter(code -> code != null && !code.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        if (customsCodeList.contains("5300")) {
            customsCodeList.addAll(CustomsConstants.CUSTOMS_CODE_LIST);
            customsCodeList = customsCodeList.stream().distinct().toList();
        }
        //递归计算未处理数量
        return convertToSysMenusVo(menuInfos, customsCodeList);
    }

    /**
     * 获取关区字典
     */
    @Override
    public List<CustomsCodeVo> getCustoms() {
        return menuNavigationMapper.getCustoms();
    }


    private List<MenuVO> convertToSysMenusVo(List<MenuInfo> menuInfos, List<String> customsCodeList) {
        if (CollectionUtils.isEmpty(menuInfos)) {
            return new ArrayList<>();
        }
        List<MenuVO> sysMenusVos = new ArrayList<>();
        for (MenuInfo menuInfo : menuInfos) {

            //获取未处理数量
            Integer untreatedCount = null;
            String modelCode = "";
            if (menuInfo.getInfoId() != null) {
                ModelInfo info = modelInfoMapper.selectById(menuInfo.getInfoId());
                String tableName = Optional.ofNullable(info)
                        .map(ModelInfo::getModelTableName)
                        .orElse(null);
                untreatedCount = getUntreatedCount(tableName, customsCodeList);
                modelCode = Optional.ofNullable(info)
                        .map(ModelInfo::getModelCode)
                        .orElse("");
            }
            MenuVO sysMenusVo = MenuVO.from(menuInfo, untreatedCount, modelCode);

            // 递归处理子菜单
            if (menuInfo.getChildMenu() != null && !menuInfo.getChildMenu().isEmpty()) {
                sysMenusVo.setChildMenu(convertToSysMenusVo(menuInfo.getChildMenu(), customsCodeList));
            }
            sysMenusVos.add(sysMenusVo);
        }
        return sysMenusVos;
    }


    /**
     * 获取指定表中未处理的数量
     */
    public int getUntreatedCount(String tableName, List<String> customsCodeList) {

        if (tableName == null || tableName.isEmpty()|| CollectionUtils.isEmpty(customsCodeList)) {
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



