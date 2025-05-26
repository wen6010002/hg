package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.CheckRecordAbnormalEntity;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CheckRecordAbnormalMapper extends BaseMapper<CheckRecordAbnormalEntity> {

    Page<CheckRecordAbnormalVo> queryCheckRecordAbnormalOther(Page<CheckRecordAbnormalRequestDto> page, @Param("dto") CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto, @Param("activeList") List<String> activeList);

    Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, @Param("dto") CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto);

    Integer selectHandleNum();

    Integer selectCustomsNum();

    Integer selectPersonNum();
}
