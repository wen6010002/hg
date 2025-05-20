package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.cross.CrossBorderFocusRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.cross.CrossBorderFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface CrossBorderFocusService {

    Page<CrossBorderFocusVo> queryCrossBorderFocus(Page<CrossBorderFocusRequestDto> page, CrossBorderFocusRequestDto CrossBorderFocusRequestDto);

    DataTopVo getCrossBorderFocusTop();

}
