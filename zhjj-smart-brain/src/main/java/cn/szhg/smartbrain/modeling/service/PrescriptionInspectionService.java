package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface PrescriptionInspectionService {
    /**
     * 动植检查验时效列表页
     * @param page 分页参数
     * @param PrescriptionInspectionRequestDto 动植检查验时效分析模型入参
     * @return 动植检查验时效分析模型出参
     */
    Page<PrescriptionInspectionVo> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto);

    /**
     *动植检查验时效部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getPrescriptionInspectionTop();

    /**
     *获取动植检查验时效分析模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 动植检取样送检详情页
     * @param animalPlantDetailRequestDto 动植检监督统一入参
     * @return 货运查验统一回参
     */
    List<CheckDetailResponseVo> queryPrescriptionInspectionDetail(animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
