package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.AnimalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AnimalPlantFacadeMapper extends BaseMapper<HeadManifestExam> {
    List<CheckDetailResponseVo> selectSamplingInspectionDetail(@Param("dto") AnimalPlantDetailRequestDto requestDto);

    List<CheckDetailResponseVo> selectPrescriptionInspectionDetail(@Param("dto") AnimalPlantDetailRequestDto requestDto);

    List<HeadManifestExam> selectConcentrationInspectionDetail1(@Param("dto") AnimalPlantDetailRequestDto requestDto);

    List<HeadManifestExam> selectConcentrationInspectionDetail2(@Param("dto") AnimalPlantDetailRequestDto requestDto);

    List<CheckDetailResponseVo> selectConsistencyInspectionDetail(@Param("dto") AnimalPlantDetailRequestDto requestDto);

    List<HeadManifestExam> selectFreightInspection1(@Param("dto") AnimalPlantDetailRequestDto requestDto);

    List<HeadManifestExam> selectFreightInspection2(@Param("dto") AnimalPlantDetailRequestDto requestDto);
}
