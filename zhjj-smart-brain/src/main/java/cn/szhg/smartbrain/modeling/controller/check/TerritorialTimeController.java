package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.TerritorialTimeRequestDto;
import cn.szhg.smartbrain.modeling.service.TerritorialTimeService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.TerritorialTimeVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class TerritorialTimeController {


    private final TerritorialTimeService territorialTimeService;


    /**
     * 属地查检时效列表页
     * @return 属地查检处置时效分析模型出参
     */
    @PostMapping ("/queryTerritorialTime")
    public ResponseEntity<Page<TerritorialTimeVo>> queryTerritorialTime(Page<TerritorialTimeRequestDto> page, @Validated @RequestBody TerritorialTimeRequestDto TerritorialTimeRequestDto) {
        return ResponseEntity.ok(territorialTimeService.queryTerritorialTime(page,TerritorialTimeRequestDto));
    }


    /**
     * 属地查检时效顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getTerritorialTimeTop")
    public ResponseEntity<DataTopVo> getTerritorialTimeTop() {
        return ResponseEntity.ok(territorialTimeService.getTerritorialTimeTop());
    }


    /**
     * 属地查检时效详情页
     * @return 货运查验统一回参
     */
    @PostMapping ("/queryTerritorialTimeDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryTerritorialTimeDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(territorialTimeService.queryTerritorialTimeDetail(checkDetailRequestDto));
    }
}
