package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.nonlaw.PriceDeviationRiskEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PriceDeviationRiskMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.PriceDeviationRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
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
public class PriceDeviationRiskServiceImpl implements PriceDeviationRiskService {

    private final PriceDeviationRiskMapper priceDeviationRiskMapper;
    private final ModelPublicService modelPublicService;

    @Override
    public Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, PriceDeviationRiskRequestDto priceDeviationRiskRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(priceDeviationRiskRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return priceDeviationRiskMapper.queryPriceDeviationRiskOther(page,priceDeviationRiskRequestDto,activeList);
        }else {
            return priceDeviationRiskMapper.queryPriceDeviationRisk(page, priceDeviationRiskRequestDto);
        }
    }

    @Override
    public DataTopVo getPriceDeviationRiskTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(priceDeviationRiskMapper.selectCount(
                    new LambdaQueryWrapper<PriceDeviationRiskEntity>()
                            .eq(PriceDeviationRiskEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(priceDeviationRiskMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(priceDeviationRiskMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createPriceDeviaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        PriceDeviationRiskEntity priceDeviationRiskEntity = priceDeviationRiskMapper.selectById(problemId);
        allCluesEntityNew.setClueId(priceDeviationRiskEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(priceDeviationRiskEntity.getActive());
        allCluesEntityNew.setEntityName(priceDeviationRiskEntity.getBidCompany());
        allCluesEntityNew.setEntityType("中标企业");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(priceDeviationRiskEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(priceDeviationRiskEntity.getTimePeriod());
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
