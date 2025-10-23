package cn.szhg.profile.domain.service.politicalPortrait;

import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CountFilesVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.AnalysisStatisticVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CustomInfoVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.ResumeVO;
import java.util.List;

/**
 * 政治生态画像-服务接口
 *
 * @author jinwuang
 */
public interface PoliticalPortraitService {

    /**
     * 政治生态画像-执纪审查情况
     *
     * @param customCode 单位名称
     * @return 执纪审查情况数据
     */
    ResumeVO getReview(String customCode);

    /**
     * 政治生态画像-获取智慧大脑问题线索统计信息
     *
     * @param customCode 部门名称
     * @param timeCondition 时间范围
     * @return 问题线索统计信息
     */
    AnalysisStatisticVO getAnalysisStatistic(String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-获取关区疑似问题
     *
     * @param customCode 部门名称
     * @param timeCondition 时间范围
     * @return 关区疑似问题列表
     */
    List<AllClueInfo> getCustomClueList(String customCode, TimeCondition timeCondition);

    /**
     * 获取所有海关单位（优先从 Redis 缓存）
     *
     * @return 所有海关单位
     */
    List<CustomInfoVO> getAllCustom();

    /**
     * 政治生态画像-会议材料
     *
     * @param customCode 单位名称
     * @param timeCondition 时间范围
     * @return 会议材料统计数据
     */
    CountFilesVO countFiles(String customCode, TimeCondition timeCondition);

    /**
     * 政治生态画像-工作总结、巡查报告、审计报告
     * 查询文件列表
     *
     * @param request 查询条件
     * @return 文件列表数据
     */
    List<CollectionFileVO> listFiles(CollectionFileVO request);

    /**
     * 政治生态画像-四种形态
     * 各形态数量
     *
     * @param customCode 单位名称
     * @return 四种形态数量统计
     */
    FourFormCountVO getCount(String customCode);

    /**
     * 政治生态画像-四种形态
     * 获取某种形态列表
     *
     * @param customCode 单位名称
     * @return 某种形态信息列表
     */
    List<FourFormVO> getFourFormInfo(String customCode, String status);
}
