package cn.szhg.smartbrain.modeling.service;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.entity.SysMenusEntity;

import java.util.List;

public interface MenuNavigationService {

    ResponseEntity<List<SysMenusEntity>> getSysMenus();
}
