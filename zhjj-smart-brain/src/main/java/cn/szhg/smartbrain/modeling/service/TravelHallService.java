package cn.szhg.smartbrain.modeling.service;

import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.PeerRelationshipVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelHallSplashedVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.List;


public interface TravelHallService {
    /**
     * 旅检大厅列表页
     * @param page 分页参数
     * @param TravelHallRequestDto 旅检大厅模型入参
     * @return 旅检大厅模型出参
     */
    Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, TravelHallRequestDto TravelHallRequestDto);

    /**
     * 旅检大厅顶部数量统计
     * @return 模型顶部数量统计
     */
    DataTopVo getTravelHallTop();

    /**
     * 旅检大厅模型
     * @param modelCode 模型代码
     * @param problemId 问题id
     * @param operateReason 操作原因
     * @param handleTime 处理时间
     * @param handlePerson 处理人
     * @return 模型实体
     */
    AllCluesEntity createHallEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson);

    /**
     * 旅检大厅详情页
     * @param travelHallDetailDto 旅检大厅模型详情请求参数
     * @return  旅检大厅模型详细返回参数
     */
    List<TravelHallDetailVo> queryTravelHallDetail(TravelHallDetailDto travelHallDetailDto);


    /**
     * 旅检大厅总览-散点
     * @param travelHallDetailDto 旅检大厅模型详情请求参数
     * @return  旅检大厅模型散点返回参数
     */
    TravelHallSplashedVo queryTravelDrivewaySplashed(TravelHallDetailDto travelHallDetailDto);


    /**
     * 旅检大厅总览-同行关系
     * @param travelHallDetailDto 旅检大厅模型详情请求参数
     * @return  旅检大厅模型同行关系返回参数
     */
    List<PeerRelationshipVo> queryPeerRelationship(TravelHallDetailDto travelHallDetailDto);
}
