package cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper;

import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.check.GoodsFollowDeptEntity;
import cn.szhg.smartbrain.modeling.entity.check.HitNotCheckEntity;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HitNotCheckMapper extends BaseMapper<HitNotCheckEntity> {

    Page<HitNotCheckVo> queryHitNotCheckOther(Page<HitNotCheckRequestDto> page, @Param("dto") HitNotCheckRequestDto hitNotCheckRequestDto, @Param("activeList") List<String> activeList);

    Page<HitNotCheckVo> queryHitNotCheck(Page<HitNotCheckRequestDto> page, @Param("dto") HitNotCheckRequestDto hitNotCheckRequestDto);

    Integer selectHandleNum();

    Integer selectCustomsNum();

//    Integer selectPersonNum();
}
