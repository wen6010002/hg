package cn.szhg.tduck.treasure.service.mange.impl;

import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import cn.szhg.tduck.treasure.mapper.TreasureRelationMapper;
import cn.szhg.tduck.treasure.service.mange.TreasureRelationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

/**
 * 人员关系Service业务层处理
 *
 * @author tduck
 * @date 2024-02-05 14:18:58
 */
@Service
public class TreasureRelationServiceImpl extends ServiceImpl<TreasureRelationMapper, TreasureRelationEntity> implements TreasureRelationService {

    @Override
    public Boolean saveTreasureRelationEntity(TreasureRelationEntity treasureRelation) {
        treasureRelation.buildGroupName();
        return save(treasureRelation);
    }
}
