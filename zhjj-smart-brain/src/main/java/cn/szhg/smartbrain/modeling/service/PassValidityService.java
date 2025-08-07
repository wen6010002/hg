package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.integrated.PassValidityRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.PassValidityVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface PassValidityService {
    /**
     *  通关时效列表页
     * @param page 分页参数
     * @param PassValidityRequestDto 通关时效模型入参
     * @return 通关时效模型回参
     */
    Page<PassValidityVo> queryPassValidity(Page<PassValidityRequestDto> page, PassValidityRequestDto PassValidityRequestDto);

    /**
     * 通关时效顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getPassValidityTop();

    /**
     *获取通关时效模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createPaAnaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
