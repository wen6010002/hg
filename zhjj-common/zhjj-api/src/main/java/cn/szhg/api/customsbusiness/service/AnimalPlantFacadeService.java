package cn.szhg.api.customsbusiness.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailGoodsVo;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailLabVo;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailWorkFlowVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;

/**
 * @author taosen
 */
public interface AnimalPlantFacadeService {

    /**
     * 获取动植检取样送检模型详情数据
     * @param animalPlantDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectSamplingInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 获取动植查验时效分析模型详情数据
     * @param animalPlantDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectPrescriptionInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 获取动植检连续跟科模型详情数据
     * @param animalPlantDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectConcentrationInspectionDetail(animalPlantDetailRequestDto  animalPlantDetailRequestDto);

    /**
     * 获取动植检查验能力模型详情数据
     * @param animalPlantDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectConsistencyInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
