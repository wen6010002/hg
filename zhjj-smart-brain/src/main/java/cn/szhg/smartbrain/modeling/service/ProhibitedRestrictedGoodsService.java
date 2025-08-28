package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.smartbrain.modeling.dto.politics.ProhibitedRestrictedGoodsRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.politics.ProhibitedRestrictedGoodsVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;


public interface ProhibitedRestrictedGoodsService {
    /**
     * 出口管制商品监督列表页
     * @param page 分页参数
     * @param ProhibitedRestrictedGoodsRequestDto 出口管制商品监督模型入参
     * @return 出口管制商品监督模型出参
     */
    Page<ProhibitedRestrictedGoodsVo> queryProhibitedRestrictedGoods(Page<ProhibitedRestrictedGoodsRequestDto> page, ProhibitedRestrictedGoodsRequestDto ProhibitedRestrictedGoodsRequestDto);

    /**
     * 出口管制商品监督顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getProhibitedRestrictedGoodsTop();

    /**
     *获取出口管制商品监督模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createProhibGoodsEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 出口管制商品监督详情页
     * @param checkDetailRequestDto 货运查验监督统一入参
     * @return 货运查验统一回参
     */
    CheckDetailResponseVo queryProhibitedRestrictedGoodsDetail(CheckDetailRequestDto checkDetailRequestDto);
}
