package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.MenuVO;

import java.util.List;

public interface MenuNavigationService {
    /**
     * 菜单导航
     * @return Description
     */
    List<MenuVO> getSysMenus();

    /**
     *关区代码字典
     * @return 关区信息
     */
    List<CustomsCodeVo> getCustoms();
}
