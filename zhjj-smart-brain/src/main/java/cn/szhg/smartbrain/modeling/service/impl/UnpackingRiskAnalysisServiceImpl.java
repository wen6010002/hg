package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.nonlaw.UnpackingRiskAnalysisEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.UnpackingRiskAnalysisMapper;
import cn.szhg.smartbrain.modeling.service.UnpackingRiskAnalysisService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class UnpackingRiskAnalysisServiceImpl implements UnpackingRiskAnalysisService {

    @Autowired
    private UnpackingRiskAnalysisMapper unpackingRiskAnalysisMapper;

    @Override
    public Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, UnpackingRiskAnalysisRequestDto UnpackingRiskAnalysisRequestDto) {
        if (UnpackingRiskAnalysisRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return unpackingRiskAnalysisMapper.queryUnpackingRiskAnalysisOther(page,UnpackingRiskAnalysisRequestDto,activeList);
        } else if (UnpackingRiskAnalysisRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return unpackingRiskAnalysisMapper.queryUnpackingRiskAnalysisOther(page,UnpackingRiskAnalysisRequestDto,activeList);
        }else {
            return unpackingRiskAnalysisMapper.queryUnpackingRiskAnalysis(page, UnpackingRiskAnalysisRequestDto);
        }
    }

    @Override
    public DataTopVo getUnpackingRiskAnalysisTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(unpackingRiskAnalysisMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(unpackingRiskAnalysisMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(unpackingRiskAnalysisMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createUnpackEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<UnpackingRiskAnalysisEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        UnpackingRiskAnalysisEntity unpackingRiskAnalysisEntity = unpackingRiskAnalysisMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(unpackingRiskAnalysisEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(unpackingRiskAnalysisEntity.getActive());
        allCluesEntityNew.setEntityName(unpackingRiskAnalysisEntity.getBidCompany());
        allCluesEntityNew.setEntityType("中标企业");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(unpackingRiskAnalysisEntity.getCustomsCode());
        allCluesEntityNew.setAscription(unpackingRiskAnalysisEntity.getRiskDepartment());
        allCluesEntityNew.setStartTime(unpackingRiskAnalysisEntity.getTimePeriod());
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
