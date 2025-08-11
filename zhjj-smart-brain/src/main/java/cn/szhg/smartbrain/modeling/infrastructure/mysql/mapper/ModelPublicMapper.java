package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.HandlingCluesRequestDto;
import cn.szhg.smartbrain.modeling.dto.OperateRecordRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.ModelVersionEntity;
import cn.szhg.smartbrain.modeling.vo.ModelProcessVo;
import cn.szhg.smartbrain.modeling.vo.ModelReferenceVo;
import cn.szhg.smartbrain.modeling.vo.OperateRecordVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ModelPublicMapper {
    List<OperateRecordVo> getHistoryResult( @Param("dto") OperateRecordRequestDto operateRecordRequestDto);

    String selectModelCode(@Param("modelCode") String modelCode);

    void updateClue(@Param("dto") HandlingCluesRequestDto handlingCluesRequestNew);

    void addClue(@Param("dto") HandlingCluesRequestDto handlingCluesRequestNew);

    List<ModelVersionEntity> getModelVersion(@Param("modelCode") String modelCode);

    List<ModelProcessVo> getModelProcess(@Param("modelCode") String modelCode);

    List<ModelReferenceVo> getModelReference(@Param("modelCode") String modelCode);

    String selectRecentOperator(@Param("dto") OperateRecordRequestDto operateRecordRequestDto);

    void addAllClue(@Param("dto") AllCluesEntity allCluesEntityNew);

    List<String> selectCustomsCode(@Param("userId") String userId);
}
