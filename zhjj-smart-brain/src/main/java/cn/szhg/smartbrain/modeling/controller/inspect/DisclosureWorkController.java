package cn.szhg.smartbrain.modeling.controller.inspect;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.service.DisclosureWorkService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.smartbrain.modeling.vo.inspect.detail.DisclosureWorkDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
public class DisclosureWorkController {

    @Autowired
    private DisclosureWorkService disclosureWorkService;


    /**
     * 主动披露稽查列表页
     * @return
     */
    @PostMapping ("/queryDisclosureWork")
    public ResponseEntity<Page<DisclosureWorkVo>> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, @Validated @RequestBody DisclosureWorkRequestDto DisclosureWorkRequestDto) {
        return ResponseEntity.ok(disclosureWorkService.queryDisclosureWork(page,DisclosureWorkRequestDto));
    }


    /**
     * 主动披露稽查顶部数量统计
     * @return
     */
    @GetMapping ("/getDisclosureWorkTop")
    public ResponseEntity<DataTopVo> getDisclosureWorkTop() {
        return ResponseEntity.ok(disclosureWorkService.getDisclosureWorkTop());
    }

    /**
     * 主动披露稽查详情页
     * @return
     */
    @PostMapping ("/queryDisclosureWorkDetail")
    public ResponseEntity<DisclosureWorkDetailVo> queryDisclosureWorkDetail(@Validated @RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(disclosureWorkService.queryDisclosureWorkDetail(travelDetailRequestDto));
    }
}
