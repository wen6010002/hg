package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.UnpackingRiskAnalysisRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.nonlaw.UnpackingRiskAnalysisEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.UnpackingRiskAnalysisMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.UnpackingRiskAnalysisService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.UnpackingRiskAnalysisVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class UnpackingRiskAnalysisServiceImpl implements UnpackingRiskAnalysisService {

    private final UnpackingRiskAnalysisMapper unpackingRiskAnalysisMapper;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<UnpackingRiskAnalysisVo> queryUnpackingRiskAnalysis(Page<UnpackingRiskAnalysisRequestDto> page, UnpackingRiskAnalysisRequestDto unpackingRiskAnalysisRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(unpackingRiskAnalysisRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return unpackingRiskAnalysisMapper.queryUnpackingRiskAnalysisOther(page,unpackingRiskAnalysisRequestDto,activeList);
        }else {
            return unpackingRiskAnalysisMapper.queryUnpackingRiskAnalysis(page, unpackingRiskAnalysisRequestDto);
        }
    }

    @Override
    public DataTopVo getUnpackingRiskAnalysisTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(unpackingRiskAnalysisMapper.selectCount(
                    new LambdaQueryWrapper<UnpackingRiskAnalysisEntity>()
                            .eq(UnpackingRiskAnalysisEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(unpackingRiskAnalysisMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(unpackingRiskAnalysisMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createUnpackEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        UnpackingRiskAnalysisEntity unpackingRiskAnalysisEntity = unpackingRiskAnalysisMapper.selectById(problemId);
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
