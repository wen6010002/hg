package cn.szhg.profile.controller.personal;

import cn.szhg.profile.domain.service.personal.IntegrityService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像-执纪监察情况
 *
 * @author jinwuang
 */
@RestController
@RequestMapping("/personal/integrity")
@RequiredArgsConstructor
public class IntegrityController {

    private final IntegrityService integrityService;
    /**
     * 数字画像-执纪监察情况
     *
     * @param code 关号
     */
    @GetMapping("/getIntegrity")
    public Result<?> getIntegrity(String code) {
        return Result.success(integrityService.getIntegrity(code));
    }

    /**
     * 数字画像-信访举报详情
     */
    @GetMapping("/getPetitionInfo")
    public Result<?> getPetitionInfo(String code) {
        return Result.success(integrityService.getPetitionInfo(code));
    }

    /**
     * 数字画像-问题线索详情
     */
    @GetMapping("/getClueInfo")
    public Result<?> getClueInfo(String code) {
        return Result.success(integrityService.getClueInfo(code));
    }

    /**
     * 数字画像-党纪处分详情
     */
    @GetMapping("/listParty")
    public Result<?> listParty(String code) {
        return Result.success(integrityService.listParty(code));
    }

    /**
     * 数字画像-政务处分详情
     */
    @GetMapping("/getTitleInfo")
    public Result<?> getTitleInfo(String code) {
        return Result.success(integrityService.getTitleInfo(code));
    }

    /**
     * 数字画像-问责情况详情
     */
    @GetMapping("/getAskDutyInfo")
    public Result<?> getAskDutyInfo(String code) {
        return Result.success(integrityService.getAskDutyInfo(code));
    }

}
