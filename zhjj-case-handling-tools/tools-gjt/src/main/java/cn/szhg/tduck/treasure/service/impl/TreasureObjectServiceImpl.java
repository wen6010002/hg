package cn.szhg.tduck.treasure.service.impl;

import cn.szhg.tduck.treasure.entity.TreasureObjectEntity;
import cn.szhg.tduck.treasure.mapper.TreasureObjectMapper;
import cn.szhg.tduck.treasure.service.TreasureObjectService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

/**
 * 数据宝典-对象Service业务层处理
 *
 * @author tduck
 * @date 2023-10-18 15:20:49
 */
@Service
public class TreasureObjectServiceImpl extends ServiceImpl<TreasureObjectMapper, TreasureObjectEntity> implements TreasureObjectService {
    /***
     * 分页查询数据宝典-对象
     * @param page 分页对象
     * @param entity 分页查询参数
     * @return 分页查询结果
     */
    @Override
    public Page<?> pageSelectObject(Page<TreasureObjectEntity> page, TreasureObjectEntity entity) {
        return baseMapper.pageSelectObject(page, entity);
    }
}
