package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.nonlaw.PriceDeviationRiskEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PriceDeviationRiskMapper;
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
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, PriceDeviationRiskRequestDto priceDeviationRiskRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(priceDeviationRiskRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return priceDeviationRiskMapper.queryPriceDeviationRiskOther(page,priceDeviationRiskRequestDto,activeList,customsCodeList);
        }else {
            return priceDeviationRiskMapper.queryPriceDeviationRisk(page, priceDeviationRiskRequestDto,customsCodeList);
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
            
            dataTopVoNew.setPersonNum(priceDeviationRiskMapper.selectCount(null));

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createPriceDeviaEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        PriceDeviationRiskEntity priceDeviationRiskEntity = priceDeviationRiskMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(priceDeviationRiskEntity.getCustomsCode(),priceDeviationRiskEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(priceDeviationRiskEntity.getBidCompany());
        allCluesEntityNew.setEntityType(ParamsType.BID_WINNING_ENTERPRISE.getCode());
        allCluesEntityNew.setStartTime(priceDeviationRiskEntity.getTimePeriod());

        return allCluesEntityNew;
    }
}
