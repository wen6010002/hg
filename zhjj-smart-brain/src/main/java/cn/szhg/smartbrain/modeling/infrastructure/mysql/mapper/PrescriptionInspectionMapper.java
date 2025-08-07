package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.animalplant.PrescriptionInspectionRequestDto;
import cn.szhg.smartbrain.modeling.entity.animalplant.PrescriptionInspectionEntity;
import cn.szhg.smartbrain.modeling.vo.animalplant.PrescriptionInspectionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PrescriptionInspectionMapper extends BaseMapper<PrescriptionInspectionEntity> {

    Page<PrescriptionInspectionVo> queryPrescriptionInspectionOther(Page<PrescriptionInspectionRequestDto> page, @Param("dto") PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<PrescriptionInspectionVo> queryPrescriptionInspection(Page<PrescriptionInspectionRequestDto> page, @Param("dto") PrescriptionInspectionRequestDto PrescriptionInspectionRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

}
