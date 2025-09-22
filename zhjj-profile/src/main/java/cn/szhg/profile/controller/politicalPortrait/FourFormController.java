package cn.szhg.profile.controller.politicalPortrait;

import cn.szhg.profile.domain.service.politicalPortrait.FourFormService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治生态画像-四种形态分析控制器
 *
 * @author jinwuang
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
     * @param customCode 单位名称
     * @return 四种形态数量统计
     */
    @GetMapping("/getCount")
    public Result<?> getCount(String customCode) {
        return Result.success(fourFormService.getCount(customCode));
    }

    /**
     * 政治生态画像-四种形态
     * 第一种形态列表
     *
     * @param customCode 单位名称
     * @return 第一种形态信息列表
     */
    @GetMapping("/getFirstFormInfo")
    public Result<?> firstFormInfo(String customCode) {
        return Result.success(fourFormService.firstFormInfo(customCode));
    }

    /**
     * 政治生态画像-四种形态
     * 第二种形态列表
     *
     * @param customCode 单位名称
     * @return 第二种形态信息列表
     */
    @GetMapping("/getSecondFormInfo")
    public Result<?> secondFormInfo(String customCode) {
        return Result.success(fourFormService.secondFormInfo(customCode));
    }

    /**
     * 政治生态画像-四种形态
     * 第三种形态列表
     *
     * @param customCode 单位名称
     * @return 第三种形态信息列表
     */
    @GetMapping("/getThirdFormInfo")
    public Result<?> thirdFormInfo(String customCode) {
        return Result.success(fourFormService.thirdFormInfo(customCode));
    }

    /**
     * 政治生态画像-四种形态
     * 第四种形态列表
     *
     * @param customCode 单位名称
     * @return 第四种形态信息列表
     */
    @GetMapping("/getFourthFormInfo")
    public Result<?> fourthFormInfo(String customCode) {
        return Result.success(fourFormService.fourthFormInfo(customCode));
    }

}
