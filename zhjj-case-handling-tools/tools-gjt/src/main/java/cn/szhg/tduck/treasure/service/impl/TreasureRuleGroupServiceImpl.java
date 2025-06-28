package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.treasure.constants.enums.TreasureFileGroupStatusEnum;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleFilterEntity;
import cn.szhg.tduck.treasure.entity.TreasureRuleGroupEntity;
import cn.szhg.tduck.treasure.mapper.TreasureRuleGroupMapper;
import cn.szhg.tduck.treasure.service.TreasureRuleFilterService;
import cn.szhg.tduck.treasure.service.TreasureRuleGroupService;
import cn.szhg.tduck.treasure.vo.RuleFilterVO;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


/**
 * 关纪通-过滤规则组(TreasureRuleGroup)表服务实现类
 *
 * @author tduck
 * @date 2024-03-29 14:25:52
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureRuleGroupServiceImpl extends ServiceImpl<TreasureRuleGroupMapper, TreasureRuleGroupEntity> implements TreasureRuleGroupService {



    private final TreasureRuleFilterService treasureRuleFilterService;


    /**
     * 新增过滤规则组和过滤规则
     * @param ruleFilterVO
     * @return
     */

    //todo 改成编程式事务
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean saveByMyself(RuleFilterVO ruleFilterVO) {

        //先save过滤规则组，再save 过滤规则
        TreasureRuleGroupEntity treasureRuleGroupEntity = new TreasureRuleGroupEntity();
        List<TreasureRuleFilterEntity> treasureRuleFilter = ruleFilterVO.getCustomValList();
        treasureRuleGroupEntity.setGroupStatus(TreasureFileGroupStatusEnum.UN_MERGED.getCode());
        if (treasureRuleFilter.size()>1){
            treasureRuleGroupEntity.setGroupStatus(TreasureFileGroupStatusEnum.MERGED.getCode());
        }
        BeanUtil.copyProperties(ruleFilterVO, treasureRuleGroupEntity);
        boolean filter_group = save(treasureRuleGroupEntity);

        //1.利用treasureRuleGroupEntity的id，获取groupId
        String groupId = treasureRuleGroupEntity.getId();
        //2.将传来的List进行批量填充groupId
        treasureRuleFilter.forEach(item -> item.setGroupId(groupId));
        treasureRuleFilter.forEach(item -> item.setCaseId(ruleFilterVO.getCaseId()));

        boolean filter = treasureRuleFilterService.saveBatch(treasureRuleFilter);
        return filter_group && filter;


    }

    /**
     * 删除过滤规则组和过滤规则
     * @param ids
     * @return
     */
    //todo 改成编程式事务
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean removeByMyself(List<String> ids) {
        //先找出filter中group_id对应的id
        List<String> filterIds = treasureRuleFilterService.list().stream().filter(item -> ids.contains(item.getGroupId())).map(TreasureRuleFilterEntity::getId).collect(Collectors.toList());
        //删除filter_group
        boolean filter_group = removeByIds(ids);
        //再根据groupid查询出对应的filter
        boolean filter = treasureRuleFilterService.removeByIds(filterIds);
        return filter_group && filter;

    }


    /**
     * 修改过滤规则组和过滤规则
     * @param ruleFilterVO
     * @return
     */


    //todo 改成编程式事务
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean updateByMyself(RuleFilterVO ruleFilterVO) {

        //再修改过滤规则
        //删除过滤规则
        List<String> filterListIds = treasureRuleFilterService.list().stream().filter(item -> item.getGroupId().equals(ruleFilterVO.getId())).map(TreasureRuleFilterEntity::getId).collect(Collectors.toList());
        treasureRuleFilterService.deleteByIds(filterListIds);

        List<TreasureRuleFilterEntity> customValList = ruleFilterVO.getCustomValList();
        boolean filter = true;
        for (int i=0;i<customValList.size();i++) {
            TreasureRuleFilterEntity item = customValList.get(i);
            item.setCaseId(ruleFilterVO.getCaseId());
            item.setGroupId(ruleFilterVO.getId());
            item.setDelFlag(0);
            filter = filter && treasureRuleFilterService.saveOrUpdate(item);
        }
        //先修改过滤规则组
        TreasureRuleGroupEntity treasureRuleGroupEntity = new TreasureRuleGroupEntity();
        BeanUtil.copyProperties(ruleFilterVO, treasureRuleGroupEntity);
        if (customValList.size()>1){
            treasureRuleGroupEntity.setGroupStatus(TreasureFileGroupStatusEnum.MERGED.getCode());
        }
        else{
            treasureRuleGroupEntity.setGroupStatus(TreasureFileGroupStatusEnum.UN_MERGED.getCode());
        }
        boolean filter_group = saveOrUpdate(treasureRuleGroupEntity);
        return filter_group && filter;
    }


    /**
     * 获取过滤规则组和过滤规则
     * @param id
     * @return
     */


    @Override
    public RuleFilterVO getByMyself(String id) {
        //创建VO
        RuleFilterVO ruleFilterVO = new RuleFilterVO();
        TreasureRuleGroupEntity filter_group = getById(id);
        BeanUtil.copyProperties(filter_group, ruleFilterVO);
        //获得过滤规则
        List<TreasureRuleFilterEntity> filter = treasureRuleFilterService.list().stream().filter(item -> item.getGroupId().equals(id)).collect(Collectors.toList());
        ruleFilterVO.setCustomValList(filter);
        return ruleFilterVO;
    }

    /**
     * 获取过滤规则
     * @param groupId
     * @return
     */
    @Override
    public List<TreasureRuleFilterEntity> getFilter(String groupId) {
        List<TreasureRuleFilterEntity> filterList = treasureRuleFilterService.list().stream().filter(item -> item.getGroupId().equals(groupId)).collect(Collectors.toList());
        return filterList;
    }

}
