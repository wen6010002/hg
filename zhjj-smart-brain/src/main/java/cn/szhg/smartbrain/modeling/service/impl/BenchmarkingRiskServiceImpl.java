package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.BenchmarkingRiskMapper;
import cn.szhg.smartbrain.modeling.service.BenchmarkingRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class BenchmarkingRiskServiceImpl implements BenchmarkingRiskService {

    @Autowired
    private BenchmarkingRiskMapper BenchmarkingRiskMapper;

    @Override
    public Page<BenchmarkingRiskVo> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, BenchmarkingRiskRequestDto BenchmarkingRiskRequestDto) {
        if (BenchmarkingRiskRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return BenchmarkingRiskMapper.queryBenchmarkingRiskOther(page,BenchmarkingRiskRequestDto,activeList);
        } else if (BenchmarkingRiskRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return BenchmarkingRiskMapper.queryBenchmarkingRiskOther(page,BenchmarkingRiskRequestDto,activeList);
        }else {
            return BenchmarkingRiskMapper.queryBenchmarkingRisk(page, BenchmarkingRiskRequestDto);
        }
    }

    @Override
    public DataTopVo getBenchmarkingRiskTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(BenchmarkingRiskMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(BenchmarkingRiskMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(BenchmarkingRiskMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
