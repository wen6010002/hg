package cn.szhg.smartbrain.modeling.controller.travel;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.service.GoodsHandleService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class GoodsHandleController {

    @Autowired
    private GoodsHandleService GoodsHandleService;


    /**
     * 小车道连续跟科列表页
     * @return
     */
    @PostMapping ("/queryGoodsHandle")
    public ResponseEntity<Page<GoodsHandleVo>> queryGoodsHandle(Page<GoodsHandleRequestDto> page, @Validated @RequestBody GoodsHandleRequestDto GoodsHandleRequestDto) {
        return ResponseEntity.ok(GoodsHandleService.queryGoodsHandle(page,GoodsHandleRequestDto));
    }


    /**
     * 小车道连续跟科顶部数量统计
     * @return
     */
    @GetMapping ("/getGoodsHandleTop")
    public ResponseEntity<DataTopVo> getGoodsHandleTop() {
        return ResponseEntity.ok(GoodsHandleService.getGoodsHandleTop());
    }
}
