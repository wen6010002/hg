package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.TreasureGroupingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据宝典-分组Mapper接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
public interface TreasureGroupingMapper extends BaseMapper<TreasureGroupingEntity> {
    /***
     * 分页查询数据宝典-分组
     * @param page 分页对象
     * @param entity 分页查询参数
     * @return 分页查询结果
     */
    Page<?> pageSelectGrouping(Page<TreasureGroupingEntity> page, @Param("entity") TreasureGroupingEntity entity);

    /***
     * 查询数据宝典面板-分组带对象
     * @param entity 查询参数
     * @return 查询结果
     */
    List<TreasureGroupingEntity> selectDashboardGroupingAndObject(@Param("entity") TreasureGroupingEntity entity);
}
