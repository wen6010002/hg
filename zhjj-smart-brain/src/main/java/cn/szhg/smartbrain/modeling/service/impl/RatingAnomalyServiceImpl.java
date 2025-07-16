package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.UUID;
import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.nonlaw.RatingAnomalyEntity;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.RatingAnomalyMapper;
import cn.szhg.smartbrain.modeling.service.ModelPublicService;
import cn.szhg.smartbrain.modeling.service.RatingAnomalyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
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
public class RatingAnomalyServiceImpl implements RatingAnomalyService {

    private final RatingAnomalyMapper ratingAnomalyMapper;
    private final ModelPublicService modelPublicService;

    @Override
    public Page<RatingAnomalyVo> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, RatingAnomalyRequestDto ratingAnomalyRequestDto) {
        List<String> activeList = modelPublicService.getActiveListByCode(ratingAnomalyRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return ratingAnomalyMapper.queryRatingAnomalyOther(page,ratingAnomalyRequestDto,activeList);
        }else {
            return ratingAnomalyMapper.queryRatingAnomaly(page, ratingAnomalyRequestDto);
        }
    }

    @Override
    public DataTopVo getRatingAnomalyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(ratingAnomalyMapper.selectCount(
                    new LambdaQueryWrapper<RatingAnomalyEntity>()
                            .eq(RatingAnomalyEntity::getActive, 1)
            ));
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

        RatingAnomalyEntity ratingAnomalyEntity = ratingAnomalyMapper.selectById(problemId);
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
