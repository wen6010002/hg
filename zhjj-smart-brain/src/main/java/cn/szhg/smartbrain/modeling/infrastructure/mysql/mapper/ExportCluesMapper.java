package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import cn.szhg.smartbrain.modeling.vo.exportClues.ExportCluesVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface ExportCluesMapper extends BaseMapper<ExportCluesVo> {
    List<ExportCluesVo> selectProcessedClues(@Param("dto") ExportCluesDto exportCluesDto);


    List<ExportCluesVo> selectUntreatedClues(@Param("info")ModelInfo modelInfo, @Param("dto")ExportCluesDto exportCluesDto);
}
