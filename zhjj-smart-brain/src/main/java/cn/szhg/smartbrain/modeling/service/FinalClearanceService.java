package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.FinalClearanceRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.FinalClearanceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface FinalClearanceService {

    Page<FinalClearanceVo> queryFinalClearance(Page<FinalClearanceRequestDto> page, FinalClearanceRequestDto FinalClearanceRequestDto);

    DataTopVo getFinalClearanceTop();

}
