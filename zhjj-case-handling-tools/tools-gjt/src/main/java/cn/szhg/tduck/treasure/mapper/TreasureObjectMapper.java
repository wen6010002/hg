package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.TreasureObjectEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;

/**
 * 数据宝典-对象Mapper接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
public interface TreasureObjectMapper extends BaseMapper<TreasureObjectEntity> {
    /***
     * 分页查询数据宝典-对象
     * @param page 分页对象
     * @param entity 分页查询参数
     * @return 分页查询结果
     */
    Page<?> pageSelectObject(Page<TreasureObjectEntity> page, @Param("entity") TreasureObjectEntity entity);
}
