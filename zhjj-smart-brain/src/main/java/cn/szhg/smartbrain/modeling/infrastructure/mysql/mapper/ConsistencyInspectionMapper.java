package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.animalplant.ConsistencyInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.animalplant.ConsistencyInspectionEntity;
import cn.szhg.smartbrain.modeling.vo.animalplant.ConsistencyInspectionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ConsistencyInspectionMapper extends BaseMapper<ConsistencyInspectionEntity> {

    Page<ConsistencyInspectionVo> queryConsistencyInspectionOther(Page<ConsistencyInspectionRequestDto> page, @Param("dto") ConsistencyInspectionRequestDto ConsistencyInspectionRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ConsistencyInspectionVo> queryConsistencyInspection(Page<ConsistencyInspectionRequestDto> page, @Param("dto") ConsistencyInspectionRequestDto ConsistencyInspectionRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
