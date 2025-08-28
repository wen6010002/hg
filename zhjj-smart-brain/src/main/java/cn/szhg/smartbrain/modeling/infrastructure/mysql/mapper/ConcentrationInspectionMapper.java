package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.animalplant.ConcentrationInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.animalplant.ConcentrationInspectionEntity;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConcentrationInspectionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConcentrationInspectionMapper extends BaseMapper<ConcentrationInspectionEntity> {

    Page<ConcentrationInspectionVo> queryConcentrationInspectionOther(Page<ConcentrationInspectionRequestDto> page, @Param("dto") ConcentrationInspectionRequestDto ConcentrationInspectionRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ConcentrationInspectionVo> queryConcentrationInspection(Page<ConcentrationInspectionRequestDto> page, @Param("dto") ConcentrationInspectionRequestDto ConcentrationInspectionRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

}
