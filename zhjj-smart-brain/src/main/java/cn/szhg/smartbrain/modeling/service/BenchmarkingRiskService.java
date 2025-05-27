package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface BenchmarkingRiskService {

    Page<BenchmarkingRiskVo> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, BenchmarkingRiskRequestDto BenchmarkingRiskRequestDto);

    DataTopVo getBenchmarkingRiskTop();

    AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
