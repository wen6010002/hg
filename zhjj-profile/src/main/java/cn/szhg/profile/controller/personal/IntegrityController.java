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
     * 获取执纪监察情况数据
     *
     * @param code 关号
     * @return 执纪监察情况数据结果
     */
    @GetMapping("/getIntegrity")
    public Result<?> getIntegrity(String code) {
        return Result.success(integrityService.getIntegrity(code));
    }

    /**
     * 获取信访举报详情数据
     *
     * @param code 关号
     * @return 信访举报详情数据结果
     */
    @GetMapping("/getPetitionInfo")
    public Result<?> getPetitionInfo(String code) {
        return Result.success(integrityService.getPetitionInfo(code));
    }

    /**
     * 获取问题线索详情数据
     *
     * @param code 关号
     * @return 问题线索详情数据结果
     */
    @GetMapping("/getClueInfo")
    public Result<?> getClueInfo(String code) {
        return Result.success(integrityService.getClueInfo(code));
    }

    /**
     * 获取党纪处分详情列表数据
     *
     * @param code 关号
     * @return 党纪处分详情列表数据结果
     */
    @GetMapping("/listParty")
    public Result<?> listParty(String code) {
        return Result.success(integrityService.listParty(code));
    }

    /**
     * 获取政务处分详情数据
     *
     * @param code 关号
     * @return 政务处分详情数据结果
     */
    @GetMapping("/getTitleInfo")
    public Result<?> getTitleInfo(String code) {
        return Result.success(integrityService.getTitleInfo(code));
    }

    /**
     * 获取问责情况详情数据
     *
     * @param code 关号
     * @return 问责情况详情数据结果
     */
    @GetMapping("/getAskDutyInfo")
    public Result<?> getAskDutyInfo(String code) {
        return Result.success(integrityService.getAskDutyInfo(code));
    }

}
