package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.cross.CrossPrescriptionRequestDto;
import cn.szhg.smartbrain.modeling.entity.cross.CrossPrescriptionEntity;
import cn.szhg.smartbrain.modeling.vo.cross.CrossPrescriptionVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CrossPrescriptionMapper extends BaseMapper<CrossPrescriptionEntity> {


    Integer selectHandleNum();

    Integer selectCustomsNum();

    Page<CrossPrescriptionVo> selectCrossPrescriptionOther(Page<CrossPrescriptionRequestDto> page, @Param("dto") CrossPrescriptionRequestDto CrossPrescriptionRequestDto, @Param("activeList") List<String> activeList, @Param("customsCodeList") List<String> customsCodeList);

    Page<CrossPrescriptionVo> selectCrossPrescription(Page<CrossPrescriptionRequestDto> page, @Param("dto") CrossPrescriptionRequestDto CrossPrescriptionRequestDto, @Param("customsCodeList") List<String> customsCodeList);
}
