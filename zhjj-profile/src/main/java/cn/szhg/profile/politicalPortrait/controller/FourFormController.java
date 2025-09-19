package cn.szhg.profile.politicalPortrait.controller;

import cn.szhg.profile.politicalPortrait.service.FourFormService;
import cn.szhg.web.vo.Result;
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
     * @param customName 单位名称
     */
    @GetMapping("/getCount")
    public Result<?> getCount(String customName) {
        return Result.success(fourFormService.getCount(customName));
    }

    /**
     * 政治生态画像-四种形态
     * 第一种形态列表
     *
     * @param customName 单位名称
     */
    @GetMapping("/getFirstFormInfo")
    public Result<?> firstFormInfo(String customName) {
        return Result.success(fourFormService.firstFormInfo(customName));
    }

    /**
     * 政治生态画像-四种形态
     * 第二种形态列表
     *
     * @param customName 单位名称
     */
    @GetMapping("/getSecondFormInfo")
    public Result<?> secondFormInfo(String customName) {
        return Result.success(fourFormService.secondFormInfo(customName));
    }

    /**
     * 政治生态画像-四种形态
     * 第三种形态列表
     *
     * @param customName 单位名称
     */
    @GetMapping("/getThirdFormInfo")
    public Result<?> thirdFormInfo(String customName) {
        return Result.success(fourFormService.thirdFormInfo(customName));
    }

    /**
     * 政治生态画像-四种形态
     * 第四种形态列表
     *
     * @param customName 单位名称
     */
    @GetMapping("/getFourthFormInfo")
    public Result<?> fourthFormInfo(String customName) {
        return Result.success(fourFormService.fourthFormInfo(customName));
    }

}
