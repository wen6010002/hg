package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.GoodsShiftEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsShiftMapper;
import cn.szhg.smartbrain.modeling.service.GoodsShiftService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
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
public class GoodsShiftServiceImpl implements GoodsShiftService {

    private final GoodsShiftMapper goodsShiftMapper;
    private final ActiveListByCodeUtils activeListByCodeUtils;


    @Override
    public Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, GoodsShiftRequestDto goodsShiftRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(goodsShiftRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return goodsShiftMapper.queryGoodsShiftOther(page,goodsShiftRequestDto,activeList,customsCodeList);
        }else {
            return goodsShiftMapper.queryGoodsShift(page, goodsShiftRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getGoodsShiftTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsShiftMapper.selectCount(
                    new LambdaQueryWrapper<GoodsShiftEntity>()
                            .eq(GoodsShiftEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(goodsShiftMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(goodsShiftMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createShiftEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        GoodsShiftEntity goodsShiftEntity = goodsShiftMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(goodsShiftEntity.getCustomsCode(),goodsShiftEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(goodsShiftEntity.getEntityName());
        allCluesEntityNew.setEntityType(goodsShiftEntity.getEntityType());
        allCluesEntityNew.setStartTime(goodsShiftEntity.getStartMonth());
        allCluesEntityNew.setEndTime(goodsShiftEntity.getEndMonth());

        return allCluesEntityNew;
    }
}
