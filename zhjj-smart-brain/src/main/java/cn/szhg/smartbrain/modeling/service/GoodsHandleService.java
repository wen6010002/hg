package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.dto.travel.GoodsHandleRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.api.smartbrain.entity.GoodsHandleDetailEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.GoodsHandleVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;


public interface GoodsHandleService {
    /**
     * 物品处置列表页
     * @param page  分页参数
     * @param GoodsHandleRequestDto  物品处置模型入参
     * @return  物品处置模型回参
     */
    Page<GoodsHandleVo> queryGoodsHandle(Page<GoodsHandleRequestDto> page, GoodsHandleRequestDto GoodsHandleRequestDto);

    /**
     * 物品处置顶部数量统计
     * @return  模型顶部数量统计
     */
    DataTopVo getGoodsHandleTop();

    /**
     * 获取物品处置模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题ID
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createGoodsHandleEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 物品处置详情页
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 物品处置模型实体
     */
    List<GoodsHandleDetailEntity> queryGoodsHandleDetail(TravelDetailRequestDto travelDetailRequestDto);


    /**
     * 物品处置详情页参数所需参数+总览页全部数据
     * @param id 线索号
     * @return 详情数据
     */
    List<GoodsHandleDetailEntity> getGoodsHandleOverview(String id);
}
