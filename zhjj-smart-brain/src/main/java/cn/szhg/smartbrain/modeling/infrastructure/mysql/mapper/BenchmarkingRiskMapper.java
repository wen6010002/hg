package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.nonlaw.BenchmarkingRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.nonlaw.BenchmarkingRiskEntity;
import cn.szhg.smartbrain.modeling.vo.nonlaw.BenchmarkingRiskVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BenchmarkingRiskMapper extends BaseMapper<BenchmarkingRiskEntity> {

    Page<BenchmarkingRiskVo> queryBenchmarkingRiskOther(Page<BenchmarkingRiskRequestDto> page, @Param("dto") BenchmarkingRiskRequestDto BenchmarkingRiskRequestDto, @Param("activeList") List<String> activeList);

    Page<BenchmarkingRiskVo> queryBenchmarkingRisk(Page<BenchmarkingRiskRequestDto> page, @Param("dto") BenchmarkingRiskRequestDto BenchmarkingRiskRequestDto);

    Integer selectHandleNum();

    Integer selectCustomsNum();

    Integer selectPersonNum();
}
