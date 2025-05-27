package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.entity.nonlaw.RatingAnomalyEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.RatingAnomalyMapper;
import cn.szhg.smartbrain.modeling.service.RatingAnomalyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@Slf4j
public class RatingAnomalyServiceImpl implements RatingAnomalyService {

    @Autowired
    private RatingAnomalyMapper ratingAnomalyMapper;

    @Override
    public Page<RatingAnomalyVo> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, RatingAnomalyRequestDto RatingAnomalyRequestDto) {
        if (RatingAnomalyRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return ratingAnomalyMapper.queryRatingAnomalyOther(page,RatingAnomalyRequestDto,activeList);
        } else if (RatingAnomalyRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return ratingAnomalyMapper.queryRatingAnomalyOther(page,RatingAnomalyRequestDto,activeList);
        }else {
            return ratingAnomalyMapper.queryRatingAnomaly(page, RatingAnomalyRequestDto);
        }
    }

    @Override
    public DataTopVo getRatingAnomalyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(ratingAnomalyMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(ratingAnomalyMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(ratingAnomalyMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createRatingEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        AllCluesEntity allCluesEntityNew = new AllCluesEntity();

        QueryWrapper<RatingAnomalyEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", problemId);
        RatingAnomalyEntity ratingAnomalyEntity = ratingAnomalyMapper.selectOne(queryWrapper);
        allCluesEntityNew.setClueId(ratingAnomalyEntity.getId());
        allCluesEntityNew.setIEFlag(" ");
        allCluesEntityNew.setStatus(ratingAnomalyEntity.getActive());
        allCluesEntityNew.setEntityName(ratingAnomalyEntity.getBidCompany());
        allCluesEntityNew.setEntityType("中标企业");
        allCluesEntityNew.setModelCode(modelCode);
        allCluesEntityNew.setCustomCode(ratingAnomalyEntity.getCustomsCode());
        allCluesEntityNew.setAscription(" ");
        allCluesEntityNew.setStartTime(ratingAnomalyEntity.getBiddingTime());
        allCluesEntityNew.setEndTime(" ");
        allCluesEntityNew.setRemark(operateReason);
        allCluesEntityNew.setId(UUID.randomUUID().toString().replace("-", ""));
        allCluesEntityNew.setCreateBy(handlePerson);

        allCluesEntityNew.setCreateTime(handleTime);

        return allCluesEntityNew;
    }
}
