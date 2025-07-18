package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.api.customsbusiness.domain.entity.HeadManifestExam;
import cn.szhg.api.customsbusiness.dto.animalPlant.animalPlantDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AnimalPlantFacadeMapper extends BaseMapper<HeadManifestExam> {
    List<CheckDetailResponseVo> selectSamplingInspectionDetail(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<CheckDetailResponseVo> selectPrescriptionInspectionDetail(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<CheckDetailResponseVo> selectConcentrationInspectionDetail1(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<CheckDetailResponseVo> selectConcentrationInspectionDetail2(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<CheckDetailResponseVo> selectConsistencyInspectionDetail(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<HeadManifestExam> selectFreightInspection1(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);

    List<HeadManifestExam> selectFreightInspection2(@Param("dto") animalPlantDetailRequestDto animalPlantDetailRequestDto);
}
