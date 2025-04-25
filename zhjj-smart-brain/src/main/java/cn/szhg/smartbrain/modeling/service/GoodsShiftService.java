package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface GoodsShiftService {

    Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, GoodsShiftRequestDto GoodsShiftRequestDto);

    DataTopVo getGoodsShiftTop();

}
