package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface BenchmarkingRiskService {

    /**
     * 围标风险详情页
     * @param page 分页参数
     * @param benchmarkingRiskRequestDto  请求参数
     * @return  围标回参
     */
    Page<BenchmarkingRiskVo> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, BenchmarkingRiskRequestDto benchmarkingRiskRequestDto);

    /**
     * 围标风险数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getBenchmarkingRiskTop();

    /**
     * 获取不同模型实体，添加到记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作理由
     * @param handleTime 提交时间
     * @param handlePerson  提交人
     * @return 线索实体
     */
    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);


}
