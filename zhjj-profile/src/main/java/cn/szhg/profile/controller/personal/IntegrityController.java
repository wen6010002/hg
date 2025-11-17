package cn.szhg.profile.controller.personal;

import cn.szhg.profile.domain.service.personal.IntegrityService;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数字画像-执纪监察情况控制器
 * 提供关员执纪监察相关数据的查询接口，包括执纪情况、信访举报、问题线索、
 * 党纪处分、政务处分、问责情况等功能
 *
 * @author jinwuang
 */
@RestController
@RequestMapping("/personal/integrity")
@RequiredArgsConstructor
public class IntegrityController {

    private final IntegrityService integrityService;

    /**
     * 获取数字画像-执纪监察情况
     * 查询指定关员的执纪监察整体情况统计数据
     *
     * @param code 关员编号/关号
     * @return 执纪监察情况统计数据结果
     */
    @GetMapping("/getIntegrity")
    public Result<?> getIntegrity(String code) {
        return Result.success(integrityService.getIntegrity(code));
    }

    /**
     * 获取数字画像-信访举报详情
     * 查询指定关员被举报的信访信息详情
     *
     * @param code 关员编号/关号
     * @return 信访举报详情数据结果
     */
    @GetMapping("/getPetitionInfo")
    public Result<?> getPetitionInfo(String code) {
        return Result.success(integrityService.getPetitionInfo(code));
    }

    /**
     * 获取数字画像-问题线索详情
     * 查询指定关员相关的问题线索详情信息
     *
     * @param code 关员编号/关号
     * @return 问题线索详情数据结果
     */
    @GetMapping("/getClueInfo")
    public Result<?> getClueInfo(String code) {
        return Result.success(integrityService.getClueInfo(code));
    }

    /**
     * 获取数字画像-党纪处分详情列表
     * 查询指定关员的党纪处分详情列表
     *
     * @param code 关员编号/关号
     * @return 党纪处分详情列表数据结果
     */
    @GetMapping("/listParty")
    public Result<?> listParty(String code) {
        return Result.success(integrityService.listParty(code));
    }

    /**
     * 获取数字画像-政务处分详情
     * 查询指定关员的政务处分详情信息
     *
     * @param code 关员编号/关号
     * @return 政务处分详情数据结果
     */
    @GetMapping("/getTitleInfo")
    public Result<?> getTitleInfo(String code) {
        return Result.success(integrityService.getTitleInfo(code));
    }

    /**
     * 获取数字画像-问责情况详情
     * 查询指定关员的问责情况详情信息
     *
     * @param code 关员编号/关号
     * @return 问责情况详情数据结果
     */
    @GetMapping("/getAskDutyInfo")
    public Result<?> getAskDutyInfo(String code) {
        return Result.success(integrityService.getAskDutyInfo(code));
    }

}
