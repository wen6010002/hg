package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;

import java.util.List;

public interface MenuNavigationService {

    List<SysMenusVo> getSysMenus();

    List<CustomsCodeVo> getCustoms();
}
