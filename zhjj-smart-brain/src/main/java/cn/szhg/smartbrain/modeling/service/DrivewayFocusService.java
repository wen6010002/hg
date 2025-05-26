package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface DrivewayFocusService {

    Page<DrivewayFocusVo> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, DrivewayFocusRequestDto DrivewayFocusRequestDto);

    DataTopVo getDrivewayFocusTop();

}
