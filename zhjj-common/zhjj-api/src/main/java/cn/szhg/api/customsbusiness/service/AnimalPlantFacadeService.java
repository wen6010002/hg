package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;

import java.util.List;

/**
 * @author taosen
 */
public interface AnimalPlantFacadeService {

    /**
     * 获取动植检取样送检模型详情数据
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectSamplingInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 获取动植查验时效分析模型详情数据
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectPrescriptionInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 获取动植检连续跟科模型详情数据
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectConcentrationInspectionDetail(animalPlantDetailRequestDto  animalPlantDetailRequestDto);

    /**
     * 获取动植检查验能力模型详情数据
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> selectConsistencyInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);


    /**
     * 获取动植检监督模型散点数据
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return  todo
     */
    List<HeadManifestExam> selectFreightInspection(animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
