package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface CheckRecordAbnormalService {

    Page<CheckRecordAbnormalVo> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, CheckRecordAbnormalRequestDto checkRecordAbnormalRequestDto);

    DataTopVo getCheckRecordAbnormalTop();

}
