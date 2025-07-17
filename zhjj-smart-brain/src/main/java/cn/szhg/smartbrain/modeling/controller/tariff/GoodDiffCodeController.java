package cn.szhg.smartbrain.modeling.controller.tariff;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffCodeRequestDto;
import cn.szhg.smartbrain.modeling.service.GoodDiffCodeService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffCodeVo;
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
public class GoodDiffCodeController {


    private final GoodDiffCodeService goodDiffCodeService;


    /**
     * 同名异归类列表页
     * @return 同名异归类模型出参
     */
    @PostMapping ("/queryGoodDiffCode")
    public ResponseEntity<Page<GoodDiffCodeVo>> queryGoodDiffCode(Page<GoodDiffCodeRequestDto> page, @Validated @RequestBody GoodDiffCodeRequestDto GoodDiffCodeRequestDto) {
        return ResponseEntity.ok(goodDiffCodeService.queryGoodDiffCode(page,GoodDiffCodeRequestDto));
    }


    /**
     * 同名异归类顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getGoodDiffCodeTop")
    public ResponseEntity<DataTopVo> getGoodDiffCodeTop() {
        return ResponseEntity.ok(goodDiffCodeService.getGoodDiffCodeTop());
    }
}
