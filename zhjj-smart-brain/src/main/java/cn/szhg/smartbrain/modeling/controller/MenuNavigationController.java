package cn.szhg.smartbrain.modeling.controller;


import java.lang.String;
import java.util.List;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.entity.SysMenusEntity;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 左侧菜单管理
 *
 * @author bwx
 * @date 2025-04-15 14:25:18
 */
@RequestMapping("SysMenu")
@RestController
public class MenuNavigationController {
    @Autowired
    private MenuNavigationService menuNavigationService;

    /**
     * 菜单导航
     * @return
     */
    @GetMapping("/getSysMenus")
    public ResponseEntity<ResponseEntity<List<SysMenusEntity>>> getSysMenus() {
        return ResponseEntity.ok(menuNavigationService.getSysMenus());
    }
}