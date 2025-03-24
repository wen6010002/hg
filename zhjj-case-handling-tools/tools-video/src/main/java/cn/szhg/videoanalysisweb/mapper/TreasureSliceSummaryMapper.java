package cn.szhg.videoanalysisweb.mapper;//package com.szhg.videoanalysisweb.mapper;
//
//import com.baomidou.mybatisplus.core.mapper.BaseMapper;
//import com.szhg.videoanalysisweb.entity.TreasureSliceSummaryEntity;
//import org.apache.ibatis.annotations.Param;
//
//import java.util.List;
//
///**
// * 视频浓缩系统-切片Mapper接口
// *
// * @author tduck
// * @date 2023-10-18 15:20:48
// */
//public interface TreasureSliceSummaryMapper extends BaseMapper<TreasureSliceSummaryEntity> {
//    /**
//     * 根据专案id获取其所有车牌信息
//     *
//     * @param caseId 专案id
//     * @return 所有车牌信息
//     */
//    List<String> getAllPlateListByCaseId(@Param("caseId") String caseId);
//
//    /**
//     * 分组查询切片列表
//     *
//     * @param entity 查询条件
//     * @return 查询结果
//     */
//    List<TreasureSliceSummaryEntity> selectTreasureSliceSummaryGrouping(@Param("entity") TreasureSliceSummaryEntity entity);
//}
