package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.politics.ExportControlCheckRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ExportControlCheckMapper;
import cn.szhg.smartbrain.modeling.service.ExportControlCheckService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ExportControlCheckVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class ExportControlCheckServiceImpl implements ExportControlCheckService {

    @Autowired
    private ExportControlCheckMapper ExportControlCheckMapper;

    @Override
    public Page<ExportControlCheckVo> queryExportControlCheck(Page<ExportControlCheckRequestDto> page, ExportControlCheckRequestDto ExportControlCheckRequestDto) {
        if (ExportControlCheckRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return ExportControlCheckMapper.queryExportControlCheckOther(page,ExportControlCheckRequestDto,activeList);
        } else if (ExportControlCheckRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return ExportControlCheckMapper.queryExportControlCheckOther(page,ExportControlCheckRequestDto,activeList);
        }else {
            return ExportControlCheckMapper.queryExportControlCheck(page, ExportControlCheckRequestDto);
        }
    }

    @Override
    public DataTopVo getExportControlCheckTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(ExportControlCheckMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(ExportControlCheckMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(ExportControlCheckMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
