package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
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

    /**
     * 动植物连续跟科详情页
     * @param page 分页参数
     * @param ConcentrationInspectionRequestDto  连续跟科请求实体
     * @return  动植物连续跟科回参
     */
    Page<ConcentrationInspectionVo> queryConcentrationInspection(Page<ConcentrationInspectionRequestDto> page, ConcentrationInspectionRequestDto ConcentrationInspectionRequestDto);

    /**
     *动植物连续跟科数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getConcentrationInspectionTop();

    /**
     * 创建围标风险实体
     * @param modelCode 模型代码
     * @param problemId 问题Id
     * @param operateReason 操作原因
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 线索实体
     */
    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 动植物连续跟科详情页
     * @param animalPlantDetailRequestDto 动植物连续跟科请求参数
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryConcentrationInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 动植检连续跟科总览页-通关统计
     * @param animalPlantDetailRequestDto 动植物监督统一入参
     * @return 连续跟科模型
     */
    List<GoodsFollowDeptCustomStatisticsVo> queryConcentrationCustomStatistics(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 动植检连续跟科总览页-通关分布散点
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验模型散点回参
     */
    CheckSplashedVo queryConcentrationDeptSplashed(animalPlantDetailRequestDto animalPlantDetailRequestDto);

    /**
     * 动植检连续跟科总览页-基础信息统计
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验基础信息统计
     */
    CheckCustomInformationVo queryConcentrationCustomInformation(animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
