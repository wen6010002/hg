package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface UnpackingRiskAnalysisService {
    /**
     * 价格偏离风险列表页
     * @param page 分页参数
     * @param UnpackingRiskAnalysisRequestDto 拆包风险分析模型入参
     * @return 拆包风险分析模型出参
     */
    Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto);

    /**
     * 价格偏离风险顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getUnpackingRiskAnalysisTop();

    /**
     * 获取拆包风险分析模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题id
     * @param operateReason 操作原因
     * @param handleTime 提交时间
     * @param handlePerson 提交人
     * @return 模型实体
     */
    AllCluesEntity createUnpackEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
