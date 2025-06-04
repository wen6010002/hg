package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.detail.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.entity.travel.GoodsHandleEntity;
import cn.szhg.smartbrain.modeling.entity.utils.GoodsCategoryMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsHandleMapper;
import cn.szhg.smartbrain.modeling.service.GoodsHandleService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class GoodsHandleServiceImpl implements GoodsHandleService {

    @Autowired
    private GoodsHandleMapper goodsHandleMapper;
    @Override
    public Page<GoodsHandleVo> queryGoodsHandle(Page<GoodsHandleRequestDto> page, GoodsHandleRequestDto GoodsHandleRequestDto) {
        if (GoodsHandleRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return goodsHandleMapper.queryGoodsHandleOther(page,GoodsHandleRequestDto,activeList);
        } else if (GoodsHandleRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return goodsHandleMapper.queryGoodsHandleOther(page,GoodsHandleRequestDto,activeList);
        }else {
            return goodsHandleMapper.queryGoodsHandle(page, GoodsHandleRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodsHandleTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsHandleMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(goodsHandleMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(goodsHandleMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createGoodsHandleEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<GoodsHandleEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        GoodsHandleEntity goodsHandleEntity = goodsHandleMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(goodsHandleEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(goodsHandleEntity.getActive());
        allCluesEntityNew.setEntityName(goodsHandleEntity.getProblemEntity());
        allCluesEntityNew.setEntityType(" ");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(goodsHandleEntity.getCustomsCode());
        allCluesEntityNew.setAscription(goodsHandleEntity.getDeptName());
        allCluesEntityNew.setStartTime(goodsHandleEntity.getStartDate().toString());
        allCluesEntityNew.setEndTime(goodsHandleEntity.getEndDate().toString());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }

    @Override
    public GoodsHandleDetailEntity queryGoodsHandleDetail(TravelDetailRequestDto travelDetailRequestDto) {
        GoodsHandleDetailEntity goodsHandleDetailEntity = goodsHandleMapper.selectId(travelDetailRequestDto.getId());
        goodsHandleDetailEntity.setGCategory(GoodsCategoryMapperUtils.getMappingValue(goodsHandleDetailEntity.getGCategory()));
        return goodsHandleDetailEntity;
    }
}
