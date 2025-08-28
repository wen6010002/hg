package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.politics.LaboratoryDetectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.politics.LaboratoryDetectionEntity;
import cn.szhg.smartbrain.modeling.vo.politics.LaboratoryDetectionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LaboratoryDetectionMapper extends BaseMapper<LaboratoryDetectionEntity> {

    Page<LaboratoryDetectionVo> queryLaboratoryDetectionOther(Page<LaboratoryDetectionRequestDto> page, @Param("dto") LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<LaboratoryDetectionVo> queryLaboratoryDetection(Page<LaboratoryDetectionRequestDto> page, @Param("dto") LaboratoryDetectionRequestDto LaboratoryDetectionRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
