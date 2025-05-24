package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.entity.constants.CustomsConstants;
import cn.szhg.smartbrain.modeling.entity.enums.HandelStatus;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.RatingAnomalyMapper;
import cn.szhg.smartbrain.modeling.service.RatingAnomalyService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class RatingAnomalyServiceImpl implements RatingAnomalyService {

    @Autowired
    private RatingAnomalyMapper RatingAnomalyMapper;

    @Override
    public Page<RatingAnomalyVo> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, RatingAnomalyRequestDto RatingAnomalyRequestDto) {
        if (RatingAnomalyRequestDto.getActive().equals(HandelStatus.COMPLETELY_UNPROCESSED.getCode())) {
            // 当 active 为 -1 时，设置为 0, 4, 5, 6
            List<String> activeList = CustomsConstants.getUnActiveList();
            return RatingAnomalyMapper.queryRatingAnomalyOther(page,RatingAnomalyRequestDto,activeList);
        } else if (RatingAnomalyRequestDto.getActive().equals(HandelStatus.ALL_PROCESSED.getCode())) {
            // 当 active 为 -2 时，设置为 1, 3
            List<String> activeList = CustomsConstants.getReActiveList();
            return RatingAnomalyMapper.queryRatingAnomalyOther(page,RatingAnomalyRequestDto,activeList);
        }else {
            return RatingAnomalyMapper.queryRatingAnomaly(page, RatingAnomalyRequestDto);
        }
    }

    @Override
    public DataTopVo getRatingAnomalyTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(RatingAnomalyMapper.selectHandleNum());
            dataTopVoNew.setCustomsNum(RatingAnomalyMapper.selectCustomsNum());
            
            dataTopVoNew.setPersonNum(RatingAnomalyMapper.selectPersonNum());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }
}
