package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.PriceDeviationRiskRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.nonlaw.PriceDeviationRiskEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.PriceDeviationRiskMapper;
import cn.szhg.smartbrain.modeling.service.PriceDeviationRiskService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.PriceDeviationRiskVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class PriceDeviationRiskServiceImpl implements PriceDeviationRiskService {

    @Autowired
    private PriceDeviationRiskMapper priceDeviationRiskMapper;

    @Override
    public Page<PriceDeviationRiskVo> queryPriceDeviationRisk(Page<PriceDeviationRiskRequestDto> page, PriceDeviationRiskRequestDto PriceDeviationRiskRequestDto) {
        if (PriceDeviationRiskRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return priceDeviationRiskMapper.queryPriceDeviationRiskOther(page,PriceDeviationRiskRequestDto,activeList);
        } else if (PriceDeviationRiskRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return priceDeviationRiskMapper.queryPriceDeviationRiskOther(page,PriceDeviationRiskRequestDto,activeList);
        }else {
            return priceDeviationRiskMapper.queryPriceDeviationRisk(page, PriceDeviationRiskRequestDto);
        }
    }

    @Override
    public DataTopVo getPriceDeviationRiskTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(priceDeviationRiskMapper.selectHandleNum());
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

        QueryWrapper<PriceDeviationRiskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        PriceDeviationRiskEntity priceDeviationRiskEntity = priceDeviationRiskMapper.selectOne(queryWrapper);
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
