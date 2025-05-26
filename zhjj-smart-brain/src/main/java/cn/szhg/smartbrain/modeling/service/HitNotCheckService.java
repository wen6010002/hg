package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface HitNotCheckService {
    Page<HitNotCheckVo> queryHitNotCheck(Page<HitNotCheckRequestDto> page, HitNotCheckRequestDto hitNotCheckRequestDto);

    DataTopVo getHitNotCheckTop();

}
