package cn.szhg.smartbrain.modeling.service;


import cn.szhg.smartbrain.modeling.dto.tariff.GoodDiffPriceRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.tariff.GoodDiffPriceVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

public interface GoodDiffPriceService {

    /**
     *  商品低报价列表页
     * @param page 分页参数
     * @param GoodDiffPriceRequestDto 商品低报价模型入参
     * @return 商品低报价模型出参
     */
    Page<GoodDiffPriceVo> queryGoodDiffPrice(Page<GoodDiffPriceRequestDto> page, GoodDiffPriceRequestDto GoodDiffPriceRequestDto);

    /**
     * 商品低报价顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getGoodDiffPriceTop();

    /**
     * 获取商品低报价模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createGoodsPriceEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);
}
