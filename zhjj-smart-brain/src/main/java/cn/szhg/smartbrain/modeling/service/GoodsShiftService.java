package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface GoodsShiftService {
    /**
     * 通关漂移列表页
     * @param page 分页参数
     * @param GoodsShiftRequestDto 通关漂移模型入参
     * @return 通关漂移模型回参
     */
    Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, GoodsShiftRequestDto GoodsShiftRequestDto);

    /**
     * 通关漂移顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getGoodsShiftTop();

    /**
     *获取通关漂移模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createShiftEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
