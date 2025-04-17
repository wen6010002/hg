package cn.szhg.smartbrain.modeling.service;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;

import java.util.List;

public interface MenuNavigationService {

    ResponseEntity<List<SysMenusVo>> getSysMenus();

    ResponseEntity<List<CustomsCodeVo>> getCustoms();
}
