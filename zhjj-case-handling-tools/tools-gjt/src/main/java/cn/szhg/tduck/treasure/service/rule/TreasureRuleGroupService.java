package cn.szhg.tduck.treasure.service.rule;


import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleGroupEntity;
import cn.szhg.tduck.treasure.vo.RuleFilterVO;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 关纪通-过滤规则组管理Service接口
 *
 * @author tduck
 * @date 2024-10-08 15:07:08
 */
public interface TreasureRuleGroupService extends IService<TreasureRuleGroupEntity> {


    /**
     * 新增关纪通-过滤规则组管理
     * @param ruleFilterVO
     * @return
     */
    Boolean saveByMyself(RuleFilterVO ruleFilterVO);


    /**
     * 删除关纪通-过滤规则组管理
     * @param ids
     * @return
     */

    Boolean removeByMyself(List<String> ids);

    /**
     * 修改关纪通-过滤规则组管理
     * @param ruleFilterVO 过滤规则 试图对象
     * @return 是否过滤成果
     */

    Boolean updateByMyself(RuleFilterVO ruleFilterVO);

    /**
     * 查询关纪通-过滤规则组管理
     * @param id
     * @return
     */

    RuleFilterVO getByMyself(String id);

    /**
     * 查询关纪通-过滤规则管理
     * @param groupId
     * @return
     */

    List<TreasureRuleFilterEntity> getFilter(String groupId);
}
