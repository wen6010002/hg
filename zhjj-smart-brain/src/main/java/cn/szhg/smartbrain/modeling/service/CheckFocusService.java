package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.CheckFocusRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckFocusVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface CheckFocusService {

    Page<CheckFocusVo> queryCheckFocus(Page<CheckFocusRequestDto> page, CheckFocusRequestDto checkFocusRequestDto);

    DataTopVo getCheckFocusTop();

}
