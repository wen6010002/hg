package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.TreasureConditionGroupEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 关纪通- 条件分组表(treasure_condition_group)数据库访问层
 */

public interface TreasureConditionGroupMapper extends BaseMapper<TreasureConditionGroupEntity> {


    void deleteByIds(@Param("conditionGroupListIds") List<String> ids);
}
