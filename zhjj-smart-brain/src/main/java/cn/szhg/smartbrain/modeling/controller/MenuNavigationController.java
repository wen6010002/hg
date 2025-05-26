package cn.szhg.smartbrain.modeling.controller;


import java.util.List;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.service.MenuNavigationService;
import cn.szhg.smartbrain.modeling.vo.CustomsCodeVo;
import cn.szhg.smartbrain.modeling.vo.MenuWithUntreatedCountVO;
import cn.szhg.smartbrain.modeling.vo.SysMenusVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 左侧菜单管理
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
    @SaCheckLogin
    public ResponseEntity<List<MenuWithUntreatedCountVO>> getSysMenus() {
        return ResponseEntity.ok(menuNavigationService.getSysMenus());
    }

    /**
     * 关区代码字典
     * @return
     */
    @GetMapping("/getCustoms")
    public ResponseEntity<List<CustomsCodeVo>> getCustoms() {
        return ResponseEntity.ok(menuNavigationService.getCustoms());
    }
}