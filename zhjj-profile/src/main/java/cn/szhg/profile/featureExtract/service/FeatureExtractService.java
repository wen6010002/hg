package cn.szhg.profile.featureExtract.service;


import cn.szhg.profile.featureExtract.domain.entity.InspectionRequest;
import cn.szhg.profile.featureExtract.domain.dto.InspectionResultDTO;
import cn.szhg.profile.featureExtract.domain.entity.RiskRequest;

import java.util.List;
import java.util.Map;

/**
 * 特征分析-服务接口
 *
 * @author jinwuang
 */
public interface FeatureExtractService {
    InspectionResultDTO getInspectionData(InspectionRequest request);
    InspectionResultDTO getExaminationData(InspectionRequest request);

    InspectionResultDTO getAuditionData(InspectionRequest request);

    InspectionResultDTO getInspectionRank(InspectionRequest request);

    InspectionResultDTO getExaminationRank(InspectionRequest request);

    InspectionResultDTO getAuditionRank(InspectionRequest request);

    List<Map<String, String>> getTensorParams(String modelType);

    InspectionResultDTO getTensorData(RiskRequest request);
}
