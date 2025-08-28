package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.FinalClearanceEntity;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FinalClearanceMapper extends BaseMapper<FinalClearanceEntity> {

    Page<FinalClearanceVo> queryFinalClearanceOther(Page<FinalClearanceRequestDto> page, @Param("dto") FinalClearanceRequestDto FinalClearanceRequestDto, @Param("activeList") List<String> activeList, @Param("customsCodeList") List<String> customsCodeList);

    Page<FinalClearanceVo> queryFinalClearance(Page<FinalClearanceRequestDto> page, @Param("dto") FinalClearanceRequestDto FinalClearanceRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();
}
