package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.GoodsShiftEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsShiftMapper;
import cn.szhg.smartbrain.modeling.service.GoodsShiftService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static cn.szhg.smartbrain.home.untils.UUIDUtils.getUUIDWithoutDashes;


@Service
@Slf4j
public class GoodsShiftServiceImpl implements GoodsShiftService {

    @Autowired
    private GoodsShiftMapper goodsShiftMapper;

    @Override
    public Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, GoodsShiftRequestDto GoodsShiftRequestDto) {
        if (GoodsShiftRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return goodsShiftMapper.queryGoodsShiftOther(page,GoodsShiftRequestDto,activeList);
        } else if (GoodsShiftRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return goodsShiftMapper.queryGoodsShiftOther(page,GoodsShiftRequestDto,activeList);
        }else {
            return goodsShiftMapper.queryGoodsShift(page, GoodsShiftRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodsShiftTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsShiftMapper.selectHandleNum());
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
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<GoodsShiftEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        GoodsShiftEntity goodsShiftEntity = goodsShiftMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(goodsShiftEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(goodsShiftEntity.getActive());
        allCluesEntityNew.setEntityName(goodsShiftEntity.getEntityName());
        allCluesEntityNew.setEntityType(goodsShiftEntity.getEntityType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(goodsShiftEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(goodsShiftEntity.getStartMonth());
        allCluesEntityNew.setEndTime(goodsShiftEntity.getEndMonth());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(getUUIDWithoutDashes());
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
