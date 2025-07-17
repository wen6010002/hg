package cn.szhg.smartbrain.modeling.controller;


import java.util.List;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.MenuVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 左侧菜单管理
 */
@RequestMapping("SysMenu")
@RestController
@RequiredArgsConstructor
public class MenuNavigationController {

    private final MenuNavigationService menuNavigationService;

    /**
     * 菜单导航
     * @return Description
     */
    @GetMapping("/getSysMenus")
    @SaCheckLogin
    public ResponseEntity<List<MenuVO>> getSysMenus() {
        return ResponseEntity.ok(menuNavigationService.getSysMenus());
    }

    /**
     * 关区代码字典
     * @return 关区信息
     */
    @GetMapping("/getCustoms")
    public ResponseEntity<List<CustomsCodeVo>> getCustoms() {
        return ResponseEntity.ok(menuNavigationService.getCustoms());
    }
}