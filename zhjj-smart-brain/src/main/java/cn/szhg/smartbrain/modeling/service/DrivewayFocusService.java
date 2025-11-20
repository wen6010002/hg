package cn.szhg.smartbrain.modeling.service;


import cn.szhg.api.customsbusiness.dto.travel.TravelDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.travel.TravelPassOutVo;
import cn.szhg.api.smartbrain.vo.overview.CheckStatisticsVo;
import cn.szhg.api.smartbrain.vo.overview.TravelSplashedVo;
import cn.szhg.smartbrain.modeling.dto.travel.DrivewayFocusRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.api.smartbrain.vo.executiveTrace.TravelDataVO;
import cn.szhg.smartbrain.modeling.vo.travel.DrivewayFocusVo;
import cn.szhg.smartbrain.modeling.vo.travel.detail.DrivewayFocusDetailVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface DrivewayFocusService {

    /**
     * 车道查验集中度列表页
     * @param page 分页参数
     * @param DrivewayFocusRequestDto   车道集中模型请求参数
     * @return 车道集中查验模型回参
     */
    Page<DrivewayFocusVo> queryDrivewayFocus(Page<DrivewayFocusRequestDto> page, DrivewayFocusRequestDto DrivewayFocusRequestDto);

    /**
     * 车道查验集中度顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getDrivewayFocusTop();

    /**
     * 获取车道集中模型的具体实体，添加到总记录表中
     * @param modelCode 模型编码
     * @param problemId 线索id
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 车道模型实体
     */
    AllCluesEntity createDriveFocusEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 小车道集中详情页
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 车道集中模型细节回参
     */
    DrivewayFocusDetailVo queryDrivewayFocusDetail(TravelDetailRequestDto travelDetailRequestDto);

    /**
     * 小车道集中总览页-通关分布散点
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 旅检模型散点回参
     */
    TravelSplashedVo queryDrivewayFocusSplashed(TravelDetailRequestDto travelDetailRequestDto);

    /**
     *  小车道集中总览页-进出境情况
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 旅检模型散点回参
     */
    List<TravelPassOutVo> queryDrivewayFocusPassOut(TravelDetailRequestDto travelDetailRequestDto);

    /**
     * 车道集中度总览页-查验/审批统计
     * @param travelDetailRequestDto 旅检监督统一入参
     * @return 货运查验审批信息统计
     */
    List<CheckStatisticsVo> queryTravelStatistics(TravelDetailRequestDto travelDetailRequestDto);

    /**
     * 车道集中总览页参数所需参数+总览页全部数据
     * @param id 线索号
     * @return 详情数据
     */
    TravelDataVO getDriveFocusOverview(String id, String modelCode);
}
