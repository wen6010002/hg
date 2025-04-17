package cn.szhg.smartbrain.modeling.controller;


import java.util.List;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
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
    public ResponseEntity<ResponseEntity<List<SysMenusVo>>> getSysMenus() {
        return ResponseEntity.ok(menuNavigationService.getSysMenus());
    }

    /**
     * 关区代码字典
     * @return
     */
    @GetMapping("/getCustoms")
    public ResponseEntity<ResponseEntity<List<CustomsCodeVo>>> getCustoms() {
        return ResponseEntity.ok(menuNavigationService.getCustoms());
    }
}