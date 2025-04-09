package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 关纪通- 条件表(treasure_condition)数据库访问层
 */

public interface TreasureConditionMapper extends BaseMapper<TreasureConditionEntity> {

    /**
     * 批量删除
     * @param conditionListIds
     */

    void deleteByIds(@Param("conditionListIds") List<String> conditionListIds);
}
