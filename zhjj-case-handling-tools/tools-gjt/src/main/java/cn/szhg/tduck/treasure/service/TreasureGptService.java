package cn.szhg.tduck.treasure.service;


import cn.szhg.tduck.treasure.entity.TreasureGptAnalysisDTO;

/**
 * TreasureGptService
 *
 * @author WuChaoRun
 * @createTime 2025/2/24 15:15:12
 */
public interface TreasureGptService {

    String getResponse(TreasureGptAnalysisDTO param);
}
