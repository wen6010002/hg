package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface RatingAnomalyService {
    /**
     *
     * @param page
     * @param RatingAnomalyRequestDto
     * @return
     */
    Page<RatingAnomalyVo> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, RatingAnomalyRequestDto RatingAnomalyRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getRatingAnomalyTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createRatingEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
