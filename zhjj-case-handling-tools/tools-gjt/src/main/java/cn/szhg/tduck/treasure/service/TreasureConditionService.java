package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 关纪通- 条件表(treasure_condition)服务接口
 */
public interface TreasureConditionService extends IService<TreasureConditionEntity> {

    void deleteByIds(List<String> conditionListIds);
}
