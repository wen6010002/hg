package cn.szhg.profile.politicalPortrait.controller;

import cn.szhg.profile.politicalPortrait.domain.entity.politicalportrait.TimeCondition;
import cn.szhg.profile.politicalPortrait.service.SuperviseService;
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
     * 政治生态画像-政治监督立项、专项监督立项
     * 监督统计数据
     *
     * @param unitName      单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     */
    @GetMapping("/zzjdProjectEstablishment")
    public Result<?> zzjdProjectEstablishment(String unitName, String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdProjectEstablishment(module, unitName, timeCondition));
    }


    /**
     * 政治生态画像-监督立项、专项监督
     * 监督建议书、发现问题-政治监督统计数据项目立项二级页面
     *
     * @param module        模块名称
     * @param timeCondition 时间条件
     */
    @GetMapping("/zzjdStatisticSecond")
    public Result<?> zzjdStatisticSecond(String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdStatisticSecond(module, timeCondition));
    }


    /**
     * 政治生态画像-巡视巡察整改监督
     * 列表查询巡视巡察数据
     *
     * @param unitName      单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     */
    @GetMapping("/listQueryXsxc")
    public Result<?> listQueryXsxc(String unitName, String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.listQueryXsxc(module, unitName, timeCondition));
    }

    /**
     * 政治生态画像-阅文办文监督
     * 重要文件数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间条件
     */
    @GetMapping("/getImportantDoc")
    public Result<?> getImportantDoc(String unitName, @Valid TimeCondition timeCondition){
        return Result.success(superviseService.getImportantDoc(unitName, timeCondition));
    }

    /**
     * 政治生态画像-阅文办文监督
     * 办文未办阅数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间条件
     */
    @GetMapping("/getWeiBanWen")
    public Result<?> getWeiBanWen(String unitName, @Valid TimeCondition timeCondition){
        return Result.success(superviseService.getWeiBanWen(unitName, timeCondition));
    }



    /**
     * 政治生态画像-阅文办文监督
     * 办文统计数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间范围
     */
    @GetMapping("/getBanWenStatistic")
    public Result<?> getBanWenStatistic(String unitName, @Valid TimeCondition timeCondition){
        return Result.success(superviseService.getBanWenStatistic(unitName, timeCondition));
    }

    /**
     * 政治生态画像-日常监督统计数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间范围
     * @return 日常监督统计数据
     */
    @GetMapping("/zzjdStatistic")
    public Result<?> zzjdStatistic(String unitName, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdStatistic(unitName, timeCondition));
    }
}
