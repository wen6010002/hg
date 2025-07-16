package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.check.GoodsShiftRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.check.GoodsShiftVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface GoodsShiftService {
    /**
     *
     * @param page
     * @param GoodsShiftRequestDto
     * @return
     */
    Page<GoodsShiftVo> queryGoodsShift(Page<GoodsShiftRequestDto> page, GoodsShiftRequestDto GoodsShiftRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getGoodsShiftTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createShiftEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
