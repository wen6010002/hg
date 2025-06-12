package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.ExportControlCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ExportControlCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface ExportControlCheckService {

    Page<ExportControlCheckVo> queryExportControlCheck(Page<ExportControlCheckRequestDto> page, ExportControlCheckRequestDto ExportControlCheckRequestDto);

    DataTopVo getExportControlCheckTop();

    AllCluesEntity createExportCheckEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    CheckDetailResponseVo queryExportControlCheckDetail(CheckDetailRequestDto checkDetailRequestDto);
}
