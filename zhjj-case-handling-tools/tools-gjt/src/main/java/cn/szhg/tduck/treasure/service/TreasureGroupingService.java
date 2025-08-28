package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.entity.TreasureGroupingEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 数据宝典-分组Service接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
public interface TreasureGroupingService extends IService<TreasureGroupingEntity> {
    /***
     * 分页查询数据宝典-分组
     * @param page 分页对象
     * @param entity 分页查询参数
     * @return 分页查询结果
     */
    Page<?> pageSelectGrouping(Page<TreasureGroupingEntity> page, TreasureGroupingEntity entity);

    /***
     * 查询数据宝典面板-分组带对象
     * @param entity 查询参数
     * @return 查询结果
     */
    List<TreasureGroupingEntity> selectDashboardGroupingAndObject(TreasureGroupingEntity entity);
}
