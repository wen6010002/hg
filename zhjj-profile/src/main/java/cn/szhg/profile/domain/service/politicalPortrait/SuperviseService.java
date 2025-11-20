package cn.szhg.profile.domain.service.politicalPortrait;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.base.entity.BarChart;
import cn.szhg.profile.vo.politicalPortrait.supervise.BanWenVO;
import cn.szhg.profile.vo.politicalPortrait.supervise.BanwenNumVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 政治生态画像-监督相关
 * 服务接口
 *
 * @author jinwuang
 */
public interface SuperviseService {

    /**
     * 政治生态画像-政治监督立项、专项监督立项
     * 监督统计数据
     *
     * @param customCode    单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     * @return 监督统计数据结果
     */
    List<ProjectEstablishVO> zzjdProjectEstablishment(String module, String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-监督立项、专项监督
     * 监督建议书、发现问题-政治监督统计数据项目立项二级页面
     *
     * @param module        模块名称
     * @param timeCondition 时间条件
     * @return 政治监督统计数据项目立项二级页面数据
     */
    List<BarChart<Integer>> zzjdStatisticSecond(String module, TimeCondition timeCondition);

    /**
     * 政治生态画像-巡视巡察整改监督
     * 列表查询巡视巡察数据
     *
     * @param customCode    单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     * @return 巡视巡察数据列表
     */
    List<XsxcVO> listQueryXsxc(String module, String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-阅文办文监督
     * 重要文件数据
     *
     * @param customCode    单位名称
     * @param timeCondition 时间条件
     * @return 重要文件数据
     */
    List<BanWenVO> getImportantDoc(String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-阅文办文监督
     * 办文未办阅数据
     *
     * @param customCode    单位名称
     * @param timeCondition 时间条件
     * @return 办文未办阅数据
     */
    List<BanWenVO> getWeiBanWen(String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-阅文办文监督
     * 办文统计数据
     *
     * @param customCode    单位名称
     * @param timeCondition 时间范围
     * @return 办文统计数据
     */
    BanwenNumVO getBanWenStatistic(String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-统计监督数量（专项监督、日常监督）
     *
     * @param customCode    单位名称
     * @param timeCondition 时间条件
     * @return 监督数量统计结果
     */
    SupervisionStatsVO jdStatisticCount(String customCode, @Valid TimeCondition timeCondition);
}
