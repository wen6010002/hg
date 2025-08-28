package cn.szhg.tduck.treasure.service.impl;

import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureConditionMapper;
import cn.szhg.tduck.treasure.service.TreasureConditionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *  关纪通- 条件表(treasure_condition)服务实现类
 */

@Slf4j
@Service
public class TreasureConditionServiceImpl extends ServiceImpl<TreasureConditionMapper, TreasureConditionEntity> implements TreasureConditionService {
    @Override
    public void deleteByIds(List<String> conditionListIds) {
        baseMapper.deleteByIds(conditionListIds);
    }
}
