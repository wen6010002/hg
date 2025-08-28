package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.entity.TreasureObjectEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


/**
 * 数据宝典-对象Service接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
public interface TreasureObjectService extends IService<TreasureObjectEntity> {
    /***
     * 分页查询数据宝典-对象
     * @param page 分页对象
     * @param entity 分页查询参数
     * @return 分页查询结果
     */
    Page<?> pageSelectObject(Page<TreasureObjectEntity> page, TreasureObjectEntity entity);
}
