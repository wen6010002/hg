package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.integrated.ImageExceptionOperateRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.integrated.ImageExceptionOperateVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface ImageExceptionOperateService {
    /**
     * 审单异常操作列表页
     * @param page 分页参数
     * @param ImageExceptionOperateRequestDto 审单异常操作模型入参
     * @return 审单异常操作模型回参
     */
    Page<ImageExceptionOperateVo> queryImageExceptionOperate(Page<ImageExceptionOperateRequestDto> page, ImageExceptionOperateRequestDto ImageExceptionOperateRequestDto);

    /**
     *审单异常操作顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getImageExceptionOperateTop();

    /**
     *获取审单异常操作模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createImageExceptionEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
