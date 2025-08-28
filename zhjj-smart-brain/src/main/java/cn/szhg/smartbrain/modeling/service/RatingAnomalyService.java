package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.nonlaw.RatingAnomalyRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.nonlaw.RatingAnomalyVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface RatingAnomalyService {
    /**
     *评分异常列表页
     * @param page 分页参数
     * @param RatingAnomalyRequestDto 评分异常模型入参
     * @return 评分异常模型出参
     */
    Page<RatingAnomalyVo> queryRatingAnomaly(Page<RatingAnomalyRequestDto> page, RatingAnomalyRequestDto RatingAnomalyRequestDto);

    /**
     *评分异常顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getRatingAnomalyTop();

    /**
     *获取评分异常模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createRatingEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
