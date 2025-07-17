package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface PriceDeviationRiskService {
    /**
     * 价格偏离风险列表页
     * @param page 分页参数
     * @param PriceDeviationRiskRequestDto 价格偏离风险模型入参
     * @return 价格偏离风险模型出参
     */
    Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto);

    /**
     * 价格偏离风险顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getPriceDeviationRiskTop();

    /**
     *获取价格偏离风险模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createPriceDeviaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
