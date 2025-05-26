package cn.szhg.smartbrain.modeling.controller.image;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.image.ImageFocusRequestDto;
import cn.szhg.smartbrain.modeling.service.ImageFocusService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.image.ImageFocusVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class ImageFocusController {

    @Autowired
    private ImageFocusService ImageFocusService;


    /**
     * 审像查验集中度列表页
     * @return
     */
    @PostMapping ("/queryImageFocus")
    public ResponseEntity<Page<ImageFocusVo>> queryImageFocus(Page<ImageFocusRequestDto> page, @Validated @RequestBody ImageFocusRequestDto ImageFocusRequestDto) {
        return ResponseEntity.ok(ImageFocusService.queryImageFocus(page,ImageFocusRequestDto));
    }


    /**
     * 审像查验集中度顶部数量统计
     * @return
     */
    @GetMapping ("/getImageFocusTop")
    public ResponseEntity<DataTopVo> getImageFocusTop() {
        return ResponseEntity.ok(ImageFocusService.getImageFocusTop());
    }
}
