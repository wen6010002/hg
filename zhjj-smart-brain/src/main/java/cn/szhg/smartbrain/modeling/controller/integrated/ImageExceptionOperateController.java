package cn.szhg.smartbrain.modeling.controller.integrated;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.service.ImageExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class ImageExceptionOperateController {

    @Autowired
    private ImageExceptionOperateService imageExceptionOperateService;


    /**
     * 审单异常操作列表页
     * @return
     */
    @PostMapping ("/queryImageExceptionOperate")
    public ResponseEntity<Page<ImageExceptionOperateVo>> queryImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, @Validated @RequestBody ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto) {
        return ResponseEntity.ok(imageExceptionOperateService.queryImageExceptionOperate(page,ImageExceptionOperateRequestDto));
    }


    /**
     * 审单异常操作顶部数量统计
     * @return
     */
    @GetMapping ("/getImageExceptionOperateTop")
    public ResponseEntity<DataTopVo> getImageExceptionOperateTop() {
        return ResponseEntity.ok(imageExceptionOperateService.getImageExceptionOperateTop());
    }
}
