package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.MenuVO;

import java.util.List;

public interface MenuNavigationService {

    List<MenuVO> getSysMenus();

    List<CustomsCodeVo> getCustoms();
}
