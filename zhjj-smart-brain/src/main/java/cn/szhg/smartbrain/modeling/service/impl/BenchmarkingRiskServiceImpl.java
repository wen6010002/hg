package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.nonlaw.BenchmarkingRiskEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.BenchmarkingRiskMapper;
import cn.szhg.smartbrain.modeling.service.BenchmarkingRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class BenchmarkingRiskServiceImpl implements BenchmarkingRiskService {


    private final BenchmarkingRiskMapper benchmarkingRiskMapper;
    private final ActiveListByCodeUtils activeListByCodeUtils;

    @Override
    public Page<BenchmarkingRiskVo> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, BenchmarkingRiskRequestDto benchmarkingRiskRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(benchmarkingRiskRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return benchmarkingRiskMapper.queryBenchmarkingRiskOther(page,benchmarkingRiskRequestDto,activeList,customsCodeList);
        }else {
            return benchmarkingRiskMapper.queryBenchmarkingRisk(page, benchmarkingRiskRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getBenchmarkingRiskTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(benchmarkingRiskMapper.selectCount(
                    new LambdaQueryWrapper<BenchmarkingRiskEntity>()
                            .eq(BenchmarkingRiskEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(benchmarkingRiskMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum((benchmarkingRiskMapper.selectCount(null)));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        BenchmarkingRiskEntity benchmarkingRiskEntity = benchmarkingRiskMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(benchmarkingRiskEntity.getCustomsCode(),benchmarkingRiskEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);
        allCluesEntityNew.setEntityName(benchmarkingRiskEntity.getAntecedents());
        allCluesEntityNew.setEntityType(ParamsType.LEADING_ENTERPRISES.getCode());
        allCluesEntityNew.setStartTime(benchmarkingRiskEntity.getStartTime());
        allCluesEntityNew.setEndTime(benchmarkingRiskEntity.getEndTime());
        return allCluesEntityNew;
    }
}
