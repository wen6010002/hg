package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.animalplant.SamplingInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.animalplant.SamplingInspectionEntity;
import cn.szhg.smartbrain.modeling.vo.animalplant.SamplingInspectionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SamplingInspectionMapper extends BaseMapper<SamplingInspectionEntity> {

    Page<SamplingInspectionVo> querySamplingInspectionOther(Page<SamplingInspectionRequestDto> page, @Param("dto") SamplingInspectionRequestDto SamplingInspectionRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<SamplingInspectionVo> querySamplingInspection(Page<SamplingInspectionRequestDto> page, @Param("dto") SamplingInspectionRequestDto SamplingInspectionRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

}
