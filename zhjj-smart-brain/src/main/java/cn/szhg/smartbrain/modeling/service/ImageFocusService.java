package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface ImageFocusService {

    Page<ImageFocusVo> queryImageFocus(Page<ImageFocusRequestDto> page, ImageFocusRequestDto ImageFocusRequestDto);

    DataTopVo getImageFocusTop();

}
