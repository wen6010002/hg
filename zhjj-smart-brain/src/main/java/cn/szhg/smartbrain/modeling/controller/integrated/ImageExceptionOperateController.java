package cn.szhg.smartbrain.modeling.controller.integrated;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.service.ImageExceptionOperateService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class ImageExceptionOperateController {


    private final ImageExceptionOperateService imageExceptionOperateService;


    /**
     * 审单异常操作列表页
     * @return  审单异常操作模型回参
     */
    @PostMapping ("/queryImageExceptionOperate")
    public ResponseEntity<Page<ImageExceptionOperateVo>> queryImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, @Validated @RequestBody ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto) {
        return ResponseEntity.ok(imageExceptionOperateService.queryImageExceptionOperate(page,ImageExceptionOperateRequestDto));
    }


    /**
     * 审单异常操作顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getImageExceptionOperateTop")
    public ResponseEntity<DataTopVo> getImageExceptionOperateTop() {
        return ResponseEntity.ok(imageExceptionOperateService.getImageExceptionOperateTop());
    }
}
