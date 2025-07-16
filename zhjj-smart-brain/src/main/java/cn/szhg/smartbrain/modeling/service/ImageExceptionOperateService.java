package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface ImageExceptionOperateService {
    /**
     *
     * @param page
     * @param ImageExceptionOperateRequestDto
     * @return
     */
    Page<ImageExceptionOperateVo> queryImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto);

    /**
     *
     * @return
     */
    DataTopVo getImageExceptionOperateTop();

    /**
     *
     * @param modelCode
     * @param problemId
     * @param operateReason
     * @param handleTime
     * @param handlePerson
     * @return
     */
    AllCluesEntity createImageExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
