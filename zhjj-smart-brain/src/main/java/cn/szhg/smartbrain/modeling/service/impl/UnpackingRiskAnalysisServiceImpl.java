package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.UnpackingRiskAnalysisMapper;
import cn.szhg.smartbrain.modeling.service.UnpackingRiskAnalysisService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class UnpackingRiskAnalysisServiceImpl implements UnpackingRiskAnalysisService {

    @Autowired
    private UnpackingRiskAnalysisMapper UnpackingRiskAnalysisMapper;

    @Override
    public Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto) {
        if (UnpackingRiskAnalysisRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return UnpackingRiskAnalysisMapper.queryUnpackingRiskAnalysisOther(page,UnpackingRiskAnalysisRequestDto,activeList);
        } else if (UnpackingRiskAnalysisRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return UnpackingRiskAnalysisMapper.queryUnpackingRiskAnalysisOther(page,UnpackingRiskAnalysisRequestDto,activeList);
        }else {
            return UnpackingRiskAnalysisMapper.queryUnpackingRiskAnalysis(page, UnpackingRiskAnalysisRequestDto);
        }
    }

    @Override
    public DataTopVo getUnpackingRiskAnalysisTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(UnpackingRiskAnalysisMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(UnpackingRiskAnalysisMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(UnpackingRiskAnalysisMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
