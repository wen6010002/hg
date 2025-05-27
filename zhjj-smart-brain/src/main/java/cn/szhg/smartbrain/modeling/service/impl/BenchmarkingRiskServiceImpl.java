package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.nonlaw.BenchmarkingRiskEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.BenchmarkingRiskMapper;
import cn.szhg.smartbrain.modeling.service.BenchmarkingRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class BenchmarkingRiskServiceImpl implements BenchmarkingRiskService {

    @Autowired
    private BenchmarkingRiskMapper benchmarkingRiskMapper;

    @Override
    public Page<BenchmarkingRiskVo> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, BenchmarkingRiskRequestDto BenchmarkingRiskRequestDto) {
        if (BenchmarkingRiskRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return benchmarkingRiskMapper.queryBenchmarkingRiskOther(page,BenchmarkingRiskRequestDto,activeList);
        } else if (BenchmarkingRiskRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return benchmarkingRiskMapper.queryBenchmarkingRiskOther(page,BenchmarkingRiskRequestDto,activeList);
        }else {
            return benchmarkingRiskMapper.queryBenchmarkingRisk(page, BenchmarkingRiskRequestDto);
        }
    }

    @Override
    public DataTopVo getBenchmarkingRiskTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(benchmarkingRiskMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(benchmarkingRiskMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(benchmarkingRiskMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createBencharEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<BenchmarkingRiskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        BenchmarkingRiskEntity benchmarkingRiskEntity = benchmarkingRiskMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(benchmarkingRiskEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(benchmarkingRiskEntity.getActive());
        allCluesEntityNew.setEntityName(benchmarkingRiskEntity.getAntecedents());
        allCluesEntityNew.setEntityType("先行企业");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(benchmarkingRiskEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(benchmarkingRiskEntity.getStartTime());
        allCluesEntityNew.setEndTime(benchmarkingRiskEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
