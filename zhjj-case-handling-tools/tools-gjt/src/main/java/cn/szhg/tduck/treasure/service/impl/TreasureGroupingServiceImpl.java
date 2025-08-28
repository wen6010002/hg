package cn.szhg.tduck.treasure.service.impl;

import cn.szhg.tduck.treasure.entity.TreasureGroupingEntity;
import cn.szhg.tduck.treasure.mapper.TreasureGroupingMapper;
import cn.szhg.tduck.treasure.service.TreasureGroupingService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据宝典-分组Service业务层处理
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
@Service
public class TreasureGroupingServiceImpl extends ServiceImpl<TreasureGroupingMapper, TreasureGroupingEntity> implements TreasureGroupingService {
    /***
     * 分页查询数据宝典-分组
     * @param page 分页对象
     * @param entity 分页查询参数
     * @return 分页查询结果
     */
    @Override
    public Page<?> pageSelectGrouping(Page<TreasureGroupingEntity> page, TreasureGroupingEntity entity) {
        return baseMapper.pageSelectGrouping(page, entity);
    }

    /***
     * 查询数据宝典面板-分组带对象
     * @param entity 查询参数
     * @return 查询结果
     */
    @Override
    public List<TreasureGroupingEntity> selectDashboardGroupingAndObject(@Param("entity") TreasureGroupingEntity entity) {
        return baseMapper.selectDashboardGroupingAndObject(entity);
    }
}
