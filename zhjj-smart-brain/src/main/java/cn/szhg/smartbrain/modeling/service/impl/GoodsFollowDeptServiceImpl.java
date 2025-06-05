package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.check.GoodsFollowDeptRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.check.GoodsFollowDeptEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.utils.EntityTypeMapperUtils;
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


@Service
@Slf4j
public class GoodsFollowDeptServiceImpl implements GoodsFollowDeptService {

    @Autowired
    private GoodsFollowDeptMapper goodsFollowDeptMapper;

    @Autowired
    private CheckFacadeService checkFacadeService;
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
    public AllCluesEntity createGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime,String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        GoodsFollowDeptEntity goodsFollowDeptEntity = goodsFollowDeptMapper.selectById(problemId);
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
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);
        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;

    }

    @Override
    public List<CheckDetailResponseVo> queryGoodsFollowDeptDetail(CheckDetailRequestDto checkDetailRequestDto) {
        checkDetailRequestDto.setEntityType(EntityTypeMapperUtils.getMappingValue(checkDetailRequestDto.getEntityType()));
        return checkFacadeService.selectGoodsFollowDetail(checkDetailRequestDto);
    }

}
