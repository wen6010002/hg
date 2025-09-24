package cn.szhg.profile.controller.politicalPortrait;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.profile.domain.service.politicalPortrait.SuperviseService;
import cn.szhg.web.vo.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 政治生态画像-监督相关
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait/supervise")
public class SuperviseController {

    private final SuperviseService superviseService;

    /**
     * 政治生态画像-统计监督数量（专项监督、日常监督）
     *
     * @param customCode    单位名称
     * @param timeCondition 时间条件
     * @return 监督数量统计结果
     */
    @GetMapping("/jdStatisticCount")
    public Result<?> jdStatisticCount(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.jdStatisticCount(customCode, timeCondition));
    }

    /**
     * 政治生态画像-政治监督立项、专项监督立项
     * 监督统计数据
     *
     * @param customCode    单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     * @return 监督统计数据结果
     */
    @GetMapping("/zzjdProjectEstablishment")
    public Result<?> zzjdProjectEstablishment(String customCode, String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdProjectEstablishment(module, customCode, timeCondition));
    }


    /**
     * 政治生态画像-监督立项、专项监督
     * 监督建议书、发现问题-政治监督统计数据项目立项二级页面
     *
     * @param module        模块名称
     * @param timeCondition 时间条件
     * @return 政治监督统计数据项目立项二级页面数据
     */
    @GetMapping("/zzjdStatisticSecond")
    public Result<?> zzjdStatisticSecond(String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdStatisticSecond(module, timeCondition));
    }


    /**
     * 政治生态画像-巡视巡察整改监督
     * 列表查询巡视巡察数据
     *
     * @param customCode    单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     * @return 巡视巡察数据列表
     */
    @GetMapping("/listQueryXsxc")
    public Result<?> listQueryXsxc(String customCode, String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.listQueryXsxc(module, customCode, timeCondition));
    }

    /**
     * 政治生态画像-阅文办文监督
     * 重要文件数据
     *
     * @param customCode    单位名称
     * @param timeCondition 时间条件
     * @return 重要文件数据
     */
    @GetMapping("/getImportantDoc")
    public Result<?> getImportantDoc(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.getImportantDoc(customCode, timeCondition));
    }

    /**
     * 政治生态画像-阅文办文监督
     * 办文未办阅数据
     *
     * @param customCode    单位名称
     * @param timeCondition 时间条件
     * @return 办文未办阅数据
     */
    @GetMapping("/getWeiBanWen")
    public Result<?> getWeiBanWen(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.getWeiBanWen(customCode, timeCondition));
    }


    /**
     * 政治生态画像-阅文办文监督
     * 办文统计数据
     *
     * @param customCode    单位名称
     * @param timeCondition 时间范围
     * @return 办文统计数据
     */
    @GetMapping("/getBanWenStatistic")
    public Result<?> getBanWenStatistic(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.getBanWenStatistic(customCode, timeCondition));
    }
}
