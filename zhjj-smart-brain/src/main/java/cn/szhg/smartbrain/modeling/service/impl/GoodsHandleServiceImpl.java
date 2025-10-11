package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.GoodsCategoryMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsHandleMapper;
import cn.szhg.smartbrain.modeling.service.GoodsHandleService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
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
public class GoodsHandleServiceImpl implements GoodsHandleService {

    private final GoodsHandleMapper goodsHandleMapper;
    private final ActiveListByCodeUtils activeListByCodeUtils;
    private final SysUserFacadeService sysUserFacadeService;



    @Override
    public Page<GoodsHandleVo> queryGoodsHandle(Page<GoodsHandleRequestDto> page, GoodsHandleRequestDto goodsHandleRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(goodsHandleRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return goodsHandleMapper.queryGoodsHandleOther(page,goodsHandleRequestDto,activeList,customsCodeList);
        }else {
            return goodsHandleMapper.queryGoodsHandle(page, goodsHandleRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getGoodsHandleTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsHandleMapper.selectCount(
                    new LambdaQueryWrapper<GoodsHandleEntity>()
                            .eq(GoodsHandleEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(goodsHandleMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(sysUserFacadeService.getCoveredPeopleNumber().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createGoodsHandleEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        GoodsHandleEntity goodsHandleEntity = goodsHandleMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(goodsHandleEntity.getCustomsCode(),goodsHandleEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(goodsHandleEntity.getProblemEntity());
        allCluesEntityNew.setAscription(goodsHandleEntity.getDeptName());
        allCluesEntityNew.setStartTime(goodsHandleEntity.getStartDate().toString());
        allCluesEntityNew.setEndTime(goodsHandleEntity.getEndDate().toString());

        return allCluesEntityNew;
    }

    @Override
    public List<GoodsHandleDetailEntity> queryGoodsHandleDetail(TravelDetailRequestDto travelDetailRequestDto) {
        List<GoodsHandleDetailEntity> goodsHandleDetailEntities = goodsHandleMapper.selectId(travelDetailRequestDto.getId());
        for (GoodsHandleDetailEntity entity : goodsHandleDetailEntities) {
            String originalCategory = entity.getGCategory();
            String mappedCategory = GoodsCategoryMapperUtils.getMappingValue(originalCategory);
            entity.setGCategory(mappedCategory);
        }
        return goodsHandleDetailEntities;
    }

    @Override
    public List<GoodsHandleDetailEntity> getGoodsHandleOverview(String id) {
        TravelDetailRequestDto travelDetailRequestDto = new TravelDetailRequestDto();
        travelDetailRequestDto.setId(id);
        return queryGoodsHandleDetail(travelDetailRequestDto);
    }
}
