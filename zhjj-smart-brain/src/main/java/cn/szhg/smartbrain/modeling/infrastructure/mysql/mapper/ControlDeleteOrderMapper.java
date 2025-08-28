package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.ControlDeleteOrderRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.ControlDeleteOrderEntity;
import cn.szhg.smartbrain.modeling.vo.check.ControlDeleteOrderVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ControlDeleteOrderMapper extends BaseMapper<ControlDeleteOrderEntity> {

    Page<ControlDeleteOrderVo> queryControlDeleteOrderOther(Page<ControlDeleteOrderRequestDto> page, @Param("dto") ControlDeleteOrderRequestDto controlDeleteOrderRequestDto, @Param("activeList") List<String> activeList, @Param("customsCodeList") List<String> customsCodeList);

    Page<ControlDeleteOrderVo> queryControlDeleteOrder(Page<ControlDeleteOrderRequestDto> page, @Param("dto") ControlDeleteOrderRequestDto controlDeleteOrderRequestDto, @Param("customsCodeList") List<String> customsCodeList);

    Integer selectCustomsNum();

    Long selectPersonNum();
}
