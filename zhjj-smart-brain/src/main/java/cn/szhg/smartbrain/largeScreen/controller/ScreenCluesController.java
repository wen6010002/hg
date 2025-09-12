package cn.szhg.smartbrain.largeScreen.controller;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.largeScreen.service.ScreenCluesService;
import cn.szhg.smartbrain.largeScreen.vo.ClearCustomsDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CluesDataVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 大屏线索数据
 */
@RequestMapping("ScreenClues")
@RestController
@RequiredArgsConstructor
public class ScreenCluesController {

    private final ScreenCluesService screenCluesService;

    /**
     * 底部线索导航数据
     * @return Description
     */// TODO: 2025/9/10 需要添加关区数据权限
    @GetMapping("/getCluesData")
    @SaCheckLogin
    public ResponseEntity<CluesDataVO> getCluesData() {
        return ResponseEntity.ok(screenCluesService.getCluesData());
    }


    /**
     * 右侧运输工具、货物情况、官员、水客、团伙数据
     * @return Description
     */
    @GetMapping("/getClearData")
    @SaCheckLogin
    public ResponseEntity<ClearCustomsDataVO> getClearData() {
        return ResponseEntity.ok(screenCluesService.getClearData());
    }

}