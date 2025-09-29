package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.SamplingInspectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface SamplingInspectionService {
    /**
     *动植检取样送检列表页
     * @param page 分页参数
     * @param SamplingInspectionRequestDto 动植物取样送检模型入参
     * @return 动植物取样送检模型回参
     */
    Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, SamplingInspectionRequestDto SamplingInspectionRequestDto);

    /**
     *动植检取样送检部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getSamplingInspectionTop();

    /**
     *创建动植物取样送检模型实体
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 动植物取样送检模型实体
     */
    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     *动植检取样送检详情页
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> querySamplingInspectionDetail(AnimalPlantDetailRequestDto animalPlantDetailRequestDto);

}
