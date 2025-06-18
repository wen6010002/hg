package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 关纪通-过滤规则管理Mapper接口
 *
 * @author tduck
 * @date 2024-03-29 14:25:52
 */
public interface TreasureRuleFilterMapper extends BaseMapper<TreasureRuleFilterEntity> {

    /**
     * 列表查询-过滤规则*
     *
     * @param entity 查询条件
     * @return 列表
     */
    List<TreasureRuleFilterEntity> selectTreasureRuleFilterList(TreasureRuleFilterEntity entity);

    /**
     * 分页查询-过滤规则*
     *
     * @param page   分页条件
     * @param entity 查询条件
     * @return 列表
     */
    Page<TreasureRuleFilterEntity> selectTreasureRuleFilterList(Page<TreasureRuleFilterEntity> page, TreasureRuleFilterEntity entity);


    /**
     * 根据id物理删除数据*
     *
     * @param id id
     * @return 删除结果
     */
    int deleteTreasureRuleFilterById(@Param("id") String id);

    /**
     * 根据id物理删除数据*
     *
     * @param id id
     * @return 删除结果
     */
    int deleteTreasureRuleFilterByIds(@Param("id") String id);


    /**
     * 通过用户id获取该用户的符合filterType过滤类型规则的专案列表
     *
     * @param userId     用户id
     * @param filterType 过滤类型
     * @return 列表
     */
    List<TreasureRuleFilterEntity> selectCaseListByUserId(@Param("userId") String userId, @Param("filterType") String filterType);

    Page myPage(Page page, @Param("entity") TreasureRuleFilterEntity entity);

    /**
     * 物理删除过滤规则列表
     * @param filterListIds
     */
    void deleteByIds(@Param("filterListIds") List<String> filterListIds);
}
