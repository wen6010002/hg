package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface LaboratoryDetectionService {
    /**
     *出口管制实验室检测列表页
     * @param page 分页参数
     * @param LaboratoryDetectionRequestDto 出口管制实验室检测详情入参
     * @return 出口管制实验室检测详情回参
     */
    Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto);

    /**
     * 出口管制实验室检测顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getLaboratoryDetectionTop();

    /**
     *获取出口管制实验室检测模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createLabDeteEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 出口管制实验室检测详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    CheckDetailResponseVo queryLaboratoryDetectionDetail(CheckDetailRequestDto checkDetailRequestDto);
}
