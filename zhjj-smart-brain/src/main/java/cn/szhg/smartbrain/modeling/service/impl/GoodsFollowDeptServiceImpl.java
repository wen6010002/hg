package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.GoodsFollowDeptEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.GoodsFollowDeptMapper;
import cn.szhg.smartbrain.modeling.service.GoodsFollowDeptService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsFollowDeptVo;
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
public class GoodsFollowDeptServiceImpl implements GoodsFollowDeptService {

    @Autowired
    private GoodsFollowDeptMapper goodsFollowDeptMapper;
    @Override
    public Page<GoodsFollowDeptVo> queryGoodsFollowDept(Page<GoodsFollowDeptRequestDto> page, GoodsFollowDeptRequestDto goodsFollowDeptRequestDto) {
        if (goodsFollowDeptRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return goodsFollowDeptMapper.queryGoodsFollowDeptOther(page,goodsFollowDeptRequestDto,activeList);
        } else if (goodsFollowDeptRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return goodsFollowDeptMapper.queryGoodsFollowDeptOther(page,goodsFollowDeptRequestDto,activeList);
        }else {
            return goodsFollowDeptMapper.queryGoodsFollowDept(page, goodsFollowDeptRequestDto);
        }
    }

    @Override
    public DataTopVo getGoodsFollowDeptTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(goodsFollowDeptMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(goodsFollowDeptMapper.selectCustomsNum());
            dataTopVoNew.setDeptNum(goodsFollowDeptMapper.selectDeptNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
    /**
    * 获取线索具体信息，为总记录表提供数据
    **/
    @Override
    public AllCluesEntity createModelEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime) {

        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<GoodsFollowDeptEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        GoodsFollowDeptEntity goodsFollowDeptEntity = goodsFollowDeptMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(goodsFollowDeptEntity.getId());
        allCluesEntityNew.setIEFlag(goodsFollowDeptEntity.getIEFlag());
        allCluesEntityNew.setStatus(goodsFollowDeptEntity.getActive());
        allCluesEntityNew.setEntityName(goodsFollowDeptEntity.getRegulatoryObjectName());
        allCluesEntityNew.setEntityType(goodsFollowDeptEntity.getRegulatoryObjectType());
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(goodsFollowDeptEntity.getCustomsCode());
        allCluesEntityNew.setAscription(goodsFollowDeptEntity.getSupervisoryObjectName());
        allCluesEntityNew.setStartTime(goodsFollowDeptEntity.getStartTime());
        allCluesEntityNew.setEndTime(goodsFollowDeptEntity.getEndTime());
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(getUUIDWithoutDashes());
        // TODO: 2025/5/26  操作人
        allCluesEntityNew.setCreateBy(getUUIDWithoutDashes());

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;

    }

}
