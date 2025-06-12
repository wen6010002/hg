package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.image.MachineReleaseContinuouslyRequestDto;
import cn.szhg.smartbrain.modeling.entity.image.MachineReleaseContinuouslyEntity;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyDetailVo;
import cn.szhg.smartbrain.modeling.vo.image.MachineReleaseContinuouslyVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MachineReleaseContinuouslyMapper extends BaseMapper<MachineReleaseContinuouslyEntity> {


    Integer selectHandleNum();

    Integer selectCustomsNum();

    Page<MachineReleaseContinuouslyVo> selectMachineReleaseContinuouslyOther(Page<MachineReleaseContinuouslyRequestDto> page, @Param("dto") MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto, @Param("activeList") List<String> activeList);

    Page<MachineReleaseContinuouslyVo> selectMachineReleaseContinuously(Page<MachineReleaseContinuouslyRequestDto> page, @Param("dto") MachineReleaseContinuouslyRequestDto MachineReleaseContinuouslyRequestDto);

    List<MachineReleaseContinuouslyDetailVo> queryMachineReleaseContinuouslyDetail(@Param("id") String id);
}
