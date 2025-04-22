package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.dto.check.HitNotCheckRequestDto;
import cn.szhg.smartbrain.modeling.service.GoodsFollowDeptService;
import cn.szhg.smartbrain.modeling.service.HitNotCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
import cn.szhg.smartbrain.modeling.vo.check.HitNotCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class HitNotCheckController {

    @Autowired
    private HitNotCheckService hitNotCheckService;


    /**
     * 中控未查验列表页
     * @return
     */
    @PostMapping ("/queryHitNotCheck")
    public ResponseEntity<Page<HitNotCheckVo>> queryHitNotCheck(Page<HitNotCheckRequestDto> page, @Validated @RequestBody HitNotCheckRequestDto hitNotCheckRequestDto) {
        return ResponseEntity.ok(hitNotCheckService.queryHitNotCheck(page,hitNotCheckRequestDto));
    }


    /**
     * 中控未查验顶部数量统计
     * @return
     */
    @GetMapping ("/getHitNotCheckTop")
    public ResponseEntity<DataTopVo> getHitNotCheckTop() {
        return ResponseEntity.ok(hitNotCheckService.getHitNotCheckTop());
    }
}
