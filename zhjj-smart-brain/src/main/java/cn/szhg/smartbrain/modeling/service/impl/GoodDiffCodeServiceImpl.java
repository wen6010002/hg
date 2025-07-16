package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffCodeRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.FinalClearanceEntity;
import cn.szhg.smartbrain.modeling.entity.tariff.GoodDiffCodeEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodDiffCodeMapper;
import cn.szhg.smartbrain.modeling.service.GoodDiffCodeService;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffCodeVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class GoodDiffCodeServiceImpl implements GoodDiffCodeService {

    private final GoodDiffCodeMapper goodDiffCodeMapper;
    private final ModelPublicService modelPublicService;


    @Override
    public Page<GoodDiffCodeVo> queryGoodDiffCode(Page<GoodDiffCodeRequestDto> page, GoodDiffCodeRequestDto goodDiffCodeRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(goodDiffCodeRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return goodDiffCodeMapper.queryGoodDiffCodeOther(page,goodDiffCodeRequestDto,activeList);
        }else {
            return goodDiffCodeMapper.queryGoodDiffCode(page, goodDiffCodeRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodDiffCodeTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodDiffCodeMapper.selectCount(
                    new LambdaQueryWrapper<GoodDiffCodeEntity>()
                            .eq(GoodDiffCodeEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(goodDiffCodeMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(goodDiffCodeMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createGoodsCodeEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {

        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<GoodDiffCodeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("entry_id", problemId);
        GoodDiffCodeEntity goodDiffCodeEntity = goodDiffCodeMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(goodDiffCodeEntity.getEntryId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(goodDiffCodeEntity.getActive());
        allCluesEntityNew.setEntityName(goodDiffCodeEntity.getEntryId());
        allCluesEntityNew.setEntityType("报关单号");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(goodDiffCodeEntity.getCustomsCode());
        allCluesEntityNew.setAscription(goodDiffCodeEntity.getFullProcEr());
        allCluesEntityNew.setStartTime(" ");
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
