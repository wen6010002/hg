package cn.szhg.profile.politicalPortrait.service;

import cn.szhg.profile.politicalPortrait.domain.entity.politicalportrait.TimeCondition;
import cn.szhg.profile.politicalPortrait.domain.entity.politicalportrait.*;
import cn.szhg.profile.politicalPortrait.vo.politicalportrait.AnalysisStatisticVO;
import cn.szhg.profile.politicalPortrait.vo.politicalportrait.CustomClueVO;
import cn.szhg.profile.politicalPortrait.vo.politicalportrait.CustomInfoVO;
import cn.szhg.profile.politicalPortrait.vo.politicalportrait.ResumeVO;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * 政治生态画像-服务接口
 */
public interface PoliticalPortraitService {

    /**
     * 政治生态画像-执纪审查情况
     *
     * @param unitName 单位名称
     */
    ResumeVO getReview(String unitName);

    /**
     * 政治生态画像-会议材料
     *
     * @param customName 部门名称
     */
    List<CollectionFile> countFiles(String customName, TimeCondition timeCondition);

    /**
     * 政治生态画像-获取智慧大脑问题线索统计信息
     *
     * @param unitName 部门名称
     * @param timeCondition 时间范围
     */
    AnalysisStatisticVO getAnalysisStatistic(String unitName, TimeCondition timeCondition);

    /**
     * 政治生态画像-获取关区疑似问题
     *
     * @param unitName 部门名称
     * @param timeCondition 时间范围
     */
    List<CustomClueVO> getCustomClueList(String unitName, TimeCondition timeCondition);


    /**
     * 政治生态画像-工作总结
     * 查询文件列表
     */
    List<CollectionFile> listFiles(CollectionFile request);

    /**
     * 获取所有海关单位（优先从 Redis 缓存）
     */
    List<CustomInfoVO> getAllCustom();

    void downloadDocFile(String id, HttpServletResponse response);

    /**
     * 过滤 监察室和深圳海关
     */
    String filterUnitName(String unitName,  String noHaven);
}
