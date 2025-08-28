package cn.szhg.smartbrain.modeling.service;

import cn.szhg.smartbrain.modeling.dto.travel.TravelDrivewayRequestDto;
import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelDrivewayVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.TravelDrivewayDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;


public interface TravelDrivewayService {
    /**
     * 小车道连续跟科列表页
     * @param page 分页参数
     * @param TravelDrivewayRequestDto 小车道跟科模型入参
     * @return 小车道跟科模型出参
     */
    Page<TravelDrivewayVo> queryTravelDriveway(Page<TravelDrivewayRequestDto> page, TravelDrivewayRequestDto TravelDrivewayRequestDto);

    /**
     * 小车道连续跟科顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getTravelDrivewayTop();

    /**
     * 获取小车道跟科模型的具体实体，添加到总记录表中
     * @param modelCode 模型代码
     * @param problemId 问题id
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createDrivewayEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 小车道连续跟科详情页
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 小车道跟科模型详细回参
     */
    TravelDrivewayDetailVo queryTravelDrivewayDetail(TravelDetailRequestDto travelDetailRequestDto);

    /**
     * 小车道跟科总览页-通关分布散点
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 旅检模型散点回参
     */
    TravelSplashedVo queryTravelDrivewaySplashed(TravelDetailRequestDto travelDetailRequestDto);

    /**
     * 小车道跟科总览页-进出境情况
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 旅检模型散点回参
     */
    List<TravelPassOutVo> queryTravelDrivewayPassOut(TravelDetailRequestDto travelDetailRequestDto);

}
