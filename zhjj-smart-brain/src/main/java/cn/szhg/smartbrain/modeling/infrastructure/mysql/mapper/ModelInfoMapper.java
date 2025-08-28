package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ModelInfoMapper extends BaseMapper<ModelInfo> {
    List<ModelInfo> queryAppointModelInfo(@Param("dto") ExportCluesDto exportCluesDto);
}
