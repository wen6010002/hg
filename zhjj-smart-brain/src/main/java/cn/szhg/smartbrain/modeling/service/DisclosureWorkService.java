package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface DisclosureWorkService {

    Page<DisclosureWorkVo> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, DisclosureWorkRequestDto DisclosureWorkRequestDto);

    DataTopVo getDisclosureWorkTop();

}
