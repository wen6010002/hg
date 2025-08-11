package cn.szhg.smartbrain.modeling.controller.inspect;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.inspect.DisclosureWorkRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.service.DisclosureWorkService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.inspect.DisclosureWorkVo;
import cn.szhg.smartbrain.modeling.vo.inspect.detail.DisclosureWorkDetailVo;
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
public class DisclosureWorkController {


    private final DisclosureWorkService disclosureWorkService;


    /**
     * 主动披露稽查列表页
     * @return 主动披露回参
     */
    @PostMapping ("/queryDisclosureWork")
    public ResponseEntity<Page<DisclosureWorkVo>> queryDisclosureWork(Page<DisclosureWorkRequestDto> page, @Validated @RequestBody DisclosureWorkRequestDto DisclosureWorkRequestDto) {
        return ResponseEntity.ok(disclosureWorkService.queryDisclosureWork(page,DisclosureWorkRequestDto));
    }


    /**
     * 主动披露稽查顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getDisclosureWorkTop")
    public ResponseEntity<DataTopVo> getDisclosureWorkTop() {
        return ResponseEntity.ok(disclosureWorkService.getDisclosureWorkTop());
    }

    /**
     * 主动披露稽查详情页
     * @return 主动披露稽查分析模型
     */
    @PostMapping ("/queryDisclosureWorkDetail")
    public ResponseEntity<DisclosureWorkDetailVo> queryDisclosureWorkDetail(@Validated @RequestBody TravelDetailRequestDto travelDetailRequestDto) {
        return ResponseEntity.ok(disclosureWorkService.queryDisclosureWorkDetail(travelDetailRequestDto));
    }
}
