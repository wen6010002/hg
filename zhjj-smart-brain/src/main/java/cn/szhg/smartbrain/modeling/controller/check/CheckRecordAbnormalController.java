package cn.szhg.smartbrain.modeling.controller.check;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.check.CheckRecordAbnormalRequestDto;
import cn.szhg.smartbrain.modeling.service.CheckRecordAbnormalService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.CheckRecordAbnormalVo;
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
public class CheckRecordAbnormalController {


    private final CheckRecordAbnormalService checkRecordAbnormalService;


    /**
     * 查验记录异常列表页
     * @return 查验记录异常模型回参
     */
    @PostMapping ("/queryCheckRecordAbnormal")
    public ResponseEntity<Page<CheckRecordAbnormalVo>> queryCheckRecordAbnormal(Page<CheckRecordAbnormalRequestDto> page, @Validated @RequestBody CheckRecordAbnormalRequestDto CheckRecordAbnormalRequestDto) {
        return ResponseEntity.ok(checkRecordAbnormalService.queryCheckRecordAbnormal(page,CheckRecordAbnormalRequestDto));
    }


    /**
     * 查验记录异常顶部数量统计
     * @return 模型顶部数量统计
     */
    @GetMapping ("/getCheckRecordAbnormalTop")
    public ResponseEntity<DataTopVo> getCheckRecordAbnormalTop() {
        return ResponseEntity.ok(checkRecordAbnormalService.getCheckRecordAbnormalTop());
    }

    /**
     * 查验记录异常详情页
     * @return  货运查验统一回参
     */
    @PostMapping ("/queryCheckRecordAbnormalDetail")
    public ResponseEntity<List<CheckDetailResponseVo>> queryCheckRecordAbnormalDetail(@RequestBody CheckDetailRequestDto checkDetailRequestDto) {
        return ResponseEntity.ok(checkRecordAbnormalService.queryCheckRecordAbnormalDetail(checkDetailRequestDto));
    }
}
