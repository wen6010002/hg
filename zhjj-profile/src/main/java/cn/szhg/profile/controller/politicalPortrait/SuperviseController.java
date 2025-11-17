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
 * 政治生态画像-监督相关控制器
 * 提供监督数据相关的查询接口，包括政治监督、日常监督、巡视巡察、
 * 阅文办文等功能
 *
 * @author jinwuang
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/politicalPortrait/supervise")
public class SuperviseController {

    private final SuperviseService superviseService;

    /**
     * 获取政治生态画像-监督统计数量
     * 统计指定单位的政治监督、日常监督等监督类型的数量
     *
     * @param customCode    单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 监督数量统计结果数据
     */
    @GetMapping("/jdStatisticCount")
    public Result<?> jdStatisticCount(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.jdStatisticCount(customCode, timeCondition));
    }

    /**
     * 获取政治生态画像-监督立项统计
     * 查询政治监督/专项监督的立项统计数据
     *
     * @param customCode    单位编码/单位名称
     * @param module        模块名称（如政治监督、专项监督等）
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 监督立项统计数据
     */
    @GetMapping("/zzjdProjectEstablishment")
    public Result<?> zzjdProjectEstablishment(String customCode, String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdProjectEstablishment(module, customCode, timeCondition));
    }


    /**
     * 获取政治生态画像-监督统计二级页面
     * 查询监督建议书、发现问题等政治监督项目立项二级页面数据
     *
     * @param module        模块名称（如政治监督、专项监督等）
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 政治监督统计二级页面数据
     */
    @GetMapping("/zzjdStatisticSecond")
    public Result<?> zzjdStatisticSecond(String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.zzjdStatisticSecond(module, timeCondition));
    }


    /**
     * 获取政治生态画像-巡视巡察整改监督列表
     * 查询巡视巡察整改监督的相关数据列表
     *
     * @param customCode    单位编码/单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 巡视巡察整改监督数据列表
     */
    @GetMapping("/listQueryXsxc")
    public Result<?> listQueryXsxc(String customCode, String module, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.listQueryXsxc(module, customCode, timeCondition));
    }

    /**
     * 获取政治生态画像-阅文办文监督（重要文件）
     * 查询指定单位的重要文件数据
     *
     * @param customCode    单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 重要文件数据
     */
    @GetMapping("/getImportantDoc")
    public Result<?> getImportantDoc(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.getImportantDoc(customCode, timeCondition));
    }

    /**
     * 获取政治生态画像-阅文办文监督（未办阅文件）
     * 查询指定单位的办文未办阅数据
     *
     * @param customCode    单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 办文未办阅数据
     */
    @GetMapping("/getWeiBanWen")
    public Result<?> getWeiBanWen(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.getWeiBanWen(customCode, timeCondition));
    }


    /**
     * 获取政治生态画像-阅文办文监督（办文统计）
     * 查询指定单位的办文处理统计数据
     *
     * @param customCode    单位编码/单位名称
     * @param timeCondition 时间条件（开始日期、结束日期等）
     * @return 办文统计数据
     */
    @GetMapping("/getBanWenStatistic")
    public Result<?> getBanWenStatistic(String customCode, @Valid TimeCondition timeCondition) {
        return Result.success(superviseService.getBanWenStatistic(customCode, timeCondition));
    }
}
