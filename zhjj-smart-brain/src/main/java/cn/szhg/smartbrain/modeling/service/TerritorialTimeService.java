package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface TerritorialTimeService {

    Page<TerritorialTimeVo> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, TerritorialTimeRequestDto TerritorialTimeRequestDto);

    DataTopVo getTerritorialTimeTop();

}
