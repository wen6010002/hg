package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.politics.ExportControlCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.politics.ExportControlCheckEntity;
import cn.szhg.smartbrain.modeling.vo.politics.ExportControlCheckVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ExportControlCheckMapper extends BaseMapper<ExportControlCheckEntity> {

    Page<ExportControlCheckVo> queryExportControlCheckOther(Page<ExportControlCheckRequestDto> page, @Param("dto") ExportControlCheckRequestDto ExportControlCheckRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<ExportControlCheckVo> queryExportControlCheck(Page<ExportControlCheckRequestDto> page, @Param("dto") ExportControlCheckRequestDto ExportControlCheckRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();
}
