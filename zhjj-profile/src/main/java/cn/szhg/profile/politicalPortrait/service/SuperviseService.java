package cn.szhg.profile.politicalPortrait.service;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.oa.response.data.supervise.ProjectEstablishVO;
import cn.szhg.api.oa.response.data.supervise.SupervisionStatsVO;
import cn.szhg.api.oa.response.data.supervise.XsxcVO;
import cn.szhg.base.entity.BarChart;
import cn.szhg.profile.politicalPortrait.vo.supervise.BanWenVO;
import cn.szhg.profile.politicalPortrait.vo.supervise.BanwenNumVO;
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
     * @param unitName      单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     */
    List<ProjectEstablishVO> zzjdProjectEstablishment(String module, String unitName, TimeCondition timeCondition);


    /**
     * 政治生态画像-监督立项、专项监督
     * 监督建议书、发现问题-政治监督统计数据项目立项二级页面
     *
     * @param module        模块名称
     * @param timeCondition 时间条件
     */
    List<BarChart<Integer>> zzjdStatisticSecond(String module, TimeCondition timeCondition);

    /**
     * 政治生态画像-巡视巡察整改监督
     * 列表查询巡视巡察数据
     *
     * @param unitName      单位名称
     * @param module        模块名称
     * @param timeCondition 时间条件
     */
    List<XsxcVO> listQueryXsxc(String module, String unitName, TimeCondition timeCondition);

    /**
     * 政治生态画像-阅文办文监督
     * 重要文件数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间条件
     */
    List<BanWenVO> getImportantDoc(String unitName, TimeCondition timeCondition);

    /**
     * 政治生态画像-阅文办文监督
     * 办文未办阅数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间条件
     */
    List<BanWenVO> getWeiBanWen(String unitName, TimeCondition timeCondition);

    /**
     * 政治生态画像-阅文办文监督-办文统计数据
     *
     * @param unitName      单位名称
     * @param timeCondition 时间范围
     */
    BanwenNumVO getBanWenStatistic(String unitName, TimeCondition timeCondition);

    /**
     * 政治生态画像-政治监督、专项监督和量化打分的统计数据
     * @param customName      单位名称
     * @param timeCondition 时间条件
     */
    SupervisionStatsVO jdStatisticCount(String customName, @Valid TimeCondition timeCondition);
}
