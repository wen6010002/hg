package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.ConsistencyInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConsistencyInspectionVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckCustomInformationVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckSplashedVo;
import cn.szhg.smartbrain.modeling.vo.check.overview.CheckStatisticsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ConsistencyInspectionService {

    /**
     * 动植检查验能力列表页
     * @param page 分页参数
     * @param ConsistencyInspectionRequestDto 动植物查验能力一致性入参
     * @return 动植物查验能力一致性回参
     */
    Page<ConsistencyInspectionVo> queryConsistencyInspection(Page<ConsistencyInspectionRequestDto> page, ConsistencyInspectionRequestDto ConsistencyInspectionRequestDto);

    /**
     * 动植检查验能力部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getConsistencyInspectionTop();

    /**
     *  创建围标模型实体
     * @param modelCode 模型代码
     * @param problemId  问题Id
     * @param operateReason 操作理由
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 线索实体
     */
    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 动植检查验能力详情页
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryConsistencyInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 动植检查验能力总览页-查验/审批统计
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验审批信息统计
     */
    List<CheckStatisticsVo> queryConsistencyStatistics(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 动植检查验能力总览页-查验分布散点
     * @param animalPlantDetailRequestDto  动植检监督统一入参
     * @return 货运查验模型散点回参
     */
    CheckSplashedVo queryConsistencySplashed(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 动植检查验能力总览页-基础信息统计
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验基础信息统计
     */
    CheckCustomInformationVo queryConsistencyCustomInformation(animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
