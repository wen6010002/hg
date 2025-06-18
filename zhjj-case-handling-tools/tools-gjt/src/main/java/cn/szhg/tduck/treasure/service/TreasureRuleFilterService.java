package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import org.apache.ibatis.annotations.Delete;

import java.util.List;

/**
 * 关纪通-过滤规则管理Service接口
 *
 * @author tduck
 * @date 2024-03-29 14:25:52
 */
public interface TreasureRuleFilterService extends IService<TreasureRuleFilterEntity> {

    /**
     * 通过用户id获取该用户的符合filterType过滤类型规则的专案列表*
     *
     * @param userId     用户id
     * @param filterType 过滤类型
     * @return 列表
     */
    List<TreasureRuleFilterEntity> selectCaseListByUserId(String userId, String filterType);

    /**
     * 根据专案id获取 过滤规则wrapper
     *
     * @param caseId     专案id
     * @param remarks    备注
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    String getFilterWrapper(String caseId, String remarks, TreasureFilterTypeEnum filterType, boolean enabled);

    /**
     * 根据专案id获取 过滤规则wrapper
     *
     * @param caseId     专案id
     * @param remarks    备注
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    String getFilterWrapper(String caseId, String remarks, String filterType, boolean enabled);

    /**
     * 根据专案id获取 过滤规则wrapper
     *
     * @param caseId     专案id
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    String getFilterWrapper(String caseId, TreasureFilterTypeEnum filterType, boolean enabled);

    /**
     *
     * @param caseId
     * @param filterTypeEnum
     * @param enabled
     * @param name 根据name获取指定的组名称
     * @return
     */
    String getFilterWrapper(String caseId,TreasureFilterTypeEnum filterTypeEnum, boolean enabled,String name);

    /**
     * 根据专案id获取 过滤规则wrapper
     *
     * @param caseId     专案id
     * @param filterType 过滤类型
     * @param enabled    是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配。是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @return 规则wrapper
     */
    String getFilterWrapper(String caseId, String filterType, boolean enabled);

    /**
     * 构造过滤语句
     *
     * @param caseId       专案id
     * @param remarks      备注
     * @param filterType   过滤类型
     * @param shieldBuffer 过滤语句字符串
     * @param enabled      是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配。是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配,true为 等于，模糊等于；false为不等于,模糊不匹配
     */
    void buildRuleFilterQueryStatement(String caseId, String remarks, String filterType, StringBuffer shieldBuffer, Boolean enabled);

    /**
     * 构造过滤语句
     *
     * @param caseId       专案id
     * @param remarks      备注
     * @param filterType   过滤类型
     * @param shieldBuffer 过滤语句字符串
     * @param enabled      是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配。是否开启。是否开启,true为 等于，模糊等于；false为不等于,模糊不匹配,true为 等于，模糊等于；false为不等于,模糊不匹配
     * @param name  指定过滤规则中的ruleGroupNamej获取过滤规则.
     */

    void buildRuleFilterQueryStatement(String caseId, String remarks, String filterType, StringBuffer shieldBuffer, Boolean enabled,String name);

    /**
     * 获取流水属性*
     *
     * @param info     流水数据
     * @param ruleList 规则列表
     * @return 流水属性
     */
    String getStatementAttributes(TreasureTransactionEntity info, List<TreasureRuleFilterEntity> ruleList);




    Page myPage(Page page, TreasureRuleFilterEntity entity);


    /**
     * 物理删除过滤规则列表
     * @param filterListIds
     */
    @Delete("delete from treasure_rule_filter where id in (#{filterListIds}) ")
    void deleteByIds(List<String> filterListIds);
}
