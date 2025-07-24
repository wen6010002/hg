package cn.szhg.smartbrain.modeling.controller.exportClues;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.service.ExportCluesService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.exportClues.ExportCluesVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


/**
 * 模型分析模块
 */
@RequestMapping("CheckSupervise")
@RestController
@RequiredArgsConstructor
public class ExportCluesController {


    private final ExportCluesService exportCluesService;


    /**
     * 线索总览列表页
     * @return 所有线索数据
     */
    @PostMapping ("/queryAllClues")
    public ResponseEntity<Page<ExportCluesVo>> queryClues(Page<ExportCluesVo> page, @RequestBody ExportCluesDto exportCluesDto) {
        return ResponseEntity.ok(exportCluesService.queryClues(page,exportCluesDto));
    }


    /**
     * 线索总览导出
     * @return 筛选导出
     */
//    @GetMapping ("/exportClues")
//    public ResponseEntity<DataTopVo> exportClues(@RequestBody ExportCluesDto exportCluesDto) {
//        return ResponseEntity.ok(exportCluesService.exportClues(exportCluesDto));
//    }

}
