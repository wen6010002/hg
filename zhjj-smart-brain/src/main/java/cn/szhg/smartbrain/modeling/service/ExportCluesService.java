package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.vo.exportClues.ExportCluesVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.List;


public interface ExportCluesService {

    /**
     * 线索总览列表页
     * @return 所有线索数据
     */
    Page<ExportCluesVo> queryClues(Page<ExportCluesVo> page, ExportCluesDto exportCluesDto);


    /**
     * 线索总览导出全量查询
     * @return 所有线索数据
     */
    List<ExportCluesVo> queryExportClues(ExportCluesDto exportCluesDto);
}
