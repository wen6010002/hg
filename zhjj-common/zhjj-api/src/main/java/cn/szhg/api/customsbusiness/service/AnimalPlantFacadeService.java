package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.response.MultiResponse;

/**
 * @author taosen
 */
public interface AnimalPlantFacadeService {

    /**
     * 获取动植检取样送检模型详情数据
     * @param requestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    MultiResponse<CheckDetailResponseVo> selectSamplingInspectionDetail(AnimalPlantDetailRequestDto requestDto);

    /**
     * 获取动植查验时效分析模型详情数据
     * @param requestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    MultiResponse<CheckDetailResponseVo> selectPrescriptionInspectionDetail(AnimalPlantDetailRequestDto requestDto);

    /**
     * 获取动植检连续跟科模型详情数据
     * @param requestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    MultiResponse<HeadManifestExam> selectConcentrationInspectionDetail(AnimalPlantDetailRequestDto requestDto);

    /**
     * 获取动植检查验能力模型详情数据
     * @param requestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    MultiResponse<CheckDetailResponseVo> selectConsistencyInspectionDetail(AnimalPlantDetailRequestDto requestDto);


    /**
     * 获取动植检监督模型散点数据
     * @param requestDto 动植检监督统一入参
     * @return  todo
     */
    MultiResponse<HeadManifestExam> selectFreightInspection(AnimalPlantDetailRequestDto requestDto);
}
