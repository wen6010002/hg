package cn.szhg.smartbrain.modeling.controller.exportClues;


import cn.szhg.base.result.ResponseEntity;
import cn.szhg.base.utils.excel.ExcelUtils;
import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.service.ExportCluesService;
import cn.szhg.smartbrain.modeling.vo.exportClues.ExportCluesVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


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
     */
    @PostMapping ("/exportAllClues")
    public void exportAllClues(@RequestBody ExportCluesDto exportCluesDto) {
        List<ExportCluesVo> exportClues = exportCluesService.queryExportClues(exportCluesDto);
        ExcelUtils.exportExcel(exportClues, "线索总览信息", ExportCluesVo.class);
    }

}
