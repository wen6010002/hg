package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffPriceRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.tariff.GoodDiffPriceEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodDiffPriceMapper;
import cn.szhg.smartbrain.modeling.service.GoodDiffPriceService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffPriceVo;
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
public class GoodDiffPriceServiceImpl implements GoodDiffPriceService {

    private final GoodDiffPriceMapper goodDiffPriceMapper;
    private final ActiveListByCodeUtils activeListByCodeUtils;



    @Override
    public Page<GoodDiffPriceVo> queryGoodDiffPrice(Page<GoodDiffPriceRequestDto> page, GoodDiffPriceRequestDto goodDiffPriceRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(goodDiffPriceRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return goodDiffPriceMapper.queryGoodDiffPriceOther(page,goodDiffPriceRequestDto,activeList,customsCodeList);
        }else {
            return goodDiffPriceMapper.queryGoodDiffPrice(page, goodDiffPriceRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getGoodDiffPriceTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodDiffPriceMapper.selectCount(
                    new LambdaQueryWrapper<GoodDiffPriceEntity>()
                            .eq(GoodDiffPriceEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(goodDiffPriceMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(goodDiffPriceMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createGoodsPriceEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        GoodDiffPriceEntity goodDiffPriceEntity = goodDiffPriceMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(goodDiffPriceEntity.getCustomsCode(),goodDiffPriceEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(goodDiffPriceEntity.getEntryId());
        allCluesEntityNew.setEntityType(ParamsType.CUSTOMS_DECLARATION_NUMBER.getCode());
        allCluesEntityNew.setAscription(goodDiffPriceEntity.getFullProcEr());

        return allCluesEntityNew;
    }
}
