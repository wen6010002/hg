package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import cn.szhg.tduck.treasure.entity.TreasureConditionGroupEntity;
import cn.szhg.tduck.treasure.vo.ConditionVO;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 关纪通- 条件分组表(treasure_condition_group)服务接口
 */
public interface TreasureConditionGroupService extends IService<TreasureConditionGroupEntity> {

    ConditionVO getByMyself(String id);

    Boolean saveByMyself(ConditionVO conditionVO);

    Boolean updateByMyself(ConditionVO conditionVO);

    void removeByMyself(List<String> ids);

    List<TreasureConditionEntity> getCondition(String groupId);

    List<ConditionVO> getGroup();
}
