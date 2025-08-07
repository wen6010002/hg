package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.DrivewayFocusEntity;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DrivewayFocusMapper extends BaseMapper<DrivewayFocusEntity> {

    Page<DrivewayFocusVo> selectDrivewayFocusOther(Page<DrivewayFocusRequestDto> page, @Param("dto") DrivewayFocusRequestDto DrivewayFocusRequestDto, @Param("activeList") List<String> activeList,@Param("customsCodeList") List<String> customsCodeList);

    Page<DrivewayFocusVo> selectDrivewayFocus(Page<DrivewayFocusRequestDto> page, @Param("dto") DrivewayFocusRequestDto DrivewayFocusRequestDto,@Param("customsCodeList") List<String> customsCodeList);

    Long selectPersonNum();

    Integer selectCarsNum();
}
