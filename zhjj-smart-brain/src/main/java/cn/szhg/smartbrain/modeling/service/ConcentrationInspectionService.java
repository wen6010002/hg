package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConcentrationInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConcentrationInspectionVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.GoodsFollowDeptCustomStatisticsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ConcentrationInspectionService {

    Page<ConcentrationInspectionVo> queryConcentrationInspection(Page<ConcentrationInspectionRequestDto> page, ConcentrationInspectionRequestDto ConcentrationInspectionRequestDto);

    DataTopVo getConcentrationInspectionTop();

    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    List<CheckDetailResponseVo> queryConcentrationInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<GoodsFollowDeptCustomStatisticsVo> queryConcentrationCustomStatistics(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    CheckSplashedVo queryConcentrationDeptSplashed(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    CheckCustomInformationVo queryConcentrationCustomInformation(animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
