package cn.szhg.profile.politicalportrait.controller;

import cn.szhg.base.result.ResponseEntity;
import cn.szhg.profile.politicalportrait.service.FourFormService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治生态画像-四种形态分析
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait/fourForm")
public class FourFormController {

    private final FourFormService fourFormService;

    /**
     * 政治生态画像-四种形态
     * 各形态数量
     *
     * @param unitName 单位名称
     */
    @GetMapping("/getCount")
    public ResponseEntity<?> getCount(String unitName) {
        return ResponseEntity.ok(fourFormService.getCount(unitName));
    }

    /**
     * 政治生态画像-四种形态
     * 第一种形态列表
     *
     * @param unitName 单位名称
     */
    @GetMapping("/firstFormInfo")
    public ResponseEntity<?> firstFormInfo(String unitName) {
        return ResponseEntity.ok(fourFormService.firstFormInfo(unitName));
    }

    /**
     * 政治生态画像-四种形态
     * 第二种形态列表
     *
     * @param unitName 单位名称
     */
    @GetMapping("/secondFormInfo")
    public ResponseEntity<?> secondFormInfo(String unitName) {
        return ResponseEntity.ok(fourFormService.secondFormInfo(unitName));
    }

    /**
     * 政治生态画像-四种形态
     * 第三种形态列表
     *
     * @param unitName 单位名称
     */
    @GetMapping("/thirdFormInfo")
    public ResponseEntity<?> thirdFormInfo(String unitName) {
        return ResponseEntity.ok(fourFormService.thirdFormInfo(unitName));
    }

    /**
     * 政治生态画像-四种形态
     * 第四种形态列表
     *
     * @param unitName 单位名称
     */
    @GetMapping("/fourthFormInfo")
    public ResponseEntity<?> fourthFormInfo(String unitName) {
        return ResponseEntity.ok(fourFormService.fourthFormInfo(unitName));
    }

}
