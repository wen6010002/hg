package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.politics.ExportControlCheckRequestDto;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ExportControlCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface ExportControlCheckService {

    Page<ExportControlCheckVo> queryExportControlCheck(Page<ExportControlCheckRequestDto> page, ExportControlCheckRequestDto ExportControlCheckRequestDto);

    DataTopVo getExportControlCheckTop();

}
