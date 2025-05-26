package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.inspect.CheckExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.CheckExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface CheckExceptionOperateService {

    Page<CheckExceptionOperateVo> queryCheckExceptionOperate(Page<CheckExceptionOperateRequestDto> page, CheckExceptionOperateRequestDto CheckExceptionOperateRequestDto);

    DataTopVo getCheckExceptionOperateTop();

}
