package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.treasure.entity.TreasureConditionEntity;
import cn.szhg.tduck.treasure.entity.TreasureConditionGroupEntity;
import cn.szhg.tduck.treasure.mapper.TreasureConditionGroupMapper;
import cn.szhg.tduck.treasure.service.TreasureConditionGroupService;
import cn.szhg.tduck.treasure.service.TreasureConditionService;
import cn.szhg.tduck.treasure.vo.ConditionVO;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *  关纪通- 条件分组表(treasure_condition_group)服务实现类
 */

@Slf4j
@Service

public class TreasureConditionGroupServiceImpl extends ServiceImpl<TreasureConditionGroupMapper, TreasureConditionGroupEntity> implements TreasureConditionGroupService {

    @Autowired
    private TreasureConditionService treasureConditionService;

    @Autowired

    private TreasureConditionGroupMapper treasureConditionGroupMapper;


    /**
     * 根据id获取条件组
     * @param id
     * @return
     */
    @Override
    public ConditionVO getByMyself(String id) {
        //创建VO
        ConditionVO conditionVO = new ConditionVO();
        TreasureConditionGroupEntity conditionGroup = getById(id);
        BeanUtil.copyProperties(conditionGroup, conditionVO);
        //获得过滤规则
        List<TreasureConditionEntity> filter = treasureConditionService.list().stream().filter(item -> item.getGroupId().equals(id)).collect(Collectors.toList());
        conditionVO.setCustomValList(filter);
        return conditionVO;
    }

    /**
     * 新增或修改
     * @param conditionVO
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean saveByMyself(ConditionVO conditionVO) {
        //先save过滤规则组，再save 过滤规则
        TreasureConditionGroupEntity treasureConditionGroupEntity = new TreasureConditionGroupEntity();
        List<TreasureConditionEntity> treasureCondition = conditionVO.getCustomValList();
        BeanUtil.copyProperties(conditionVO, treasureConditionGroupEntity);
        boolean filter_group = save(treasureConditionGroupEntity);
        //1.利用treasureRuleGroupEntity的id，获取groupId
        String groupId = treasureConditionGroupEntity.getId();
        //2.将传来的List进行批量填充groupId
        treasureCondition.forEach(item -> item.setGroupId(groupId));
        boolean filter = treasureConditionService.saveBatch(treasureCondition);
        return filter_group && filter;

    }

    /**
     * 修改
     * @param conditionVO
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean updateByMyself(ConditionVO conditionVO) {
        //再修改过滤规则
        //删除过滤规则
        List<String> conditionListIds = treasureConditionService.list().stream().filter(item -> item.getGroupId().equals(conditionVO.getId())).map(TreasureConditionEntity::getId).collect(Collectors.toList());
        treasureConditionService.deleteByIds(conditionListIds);

        List<TreasureConditionEntity> customValList = conditionVO.getCustomValList();
        boolean condition = true;
        for (int i=0;i<customValList.size();i++) {
            TreasureConditionEntity item = customValList.get(i);
            item.setGroupId(conditionVO.getId());
            item.setDelFlag(0);
            condition = condition && treasureConditionService.saveOrUpdate(item);
        }
        //先修改过滤规则组
        TreasureConditionGroupEntity treasureConditionGroupEntity = new TreasureConditionGroupEntity();
        BeanUtil.copyProperties(conditionVO, treasureConditionGroupEntity);
        boolean conditionGroup = saveOrUpdate(treasureConditionGroupEntity);
        return conditionGroup && condition;
    }


    /**
     * 删除
     * @param ids
     * @return
     */

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void removeByMyself(List<String> ids) {
        //先找出condition中group_id对应的id
        List<String> conditionIds = treasureConditionService.list().stream().filter(item -> ids.contains(item.getGroupId())).map(TreasureConditionEntity::getId).collect(Collectors.toList());
        //删除filter_group
         baseMapper.deleteByIds(ids);
        //再根据groupid查询出对应的condition
        if (ObjectUtil.isNotNull(conditionIds)&&conditionIds.size()>0) {
            treasureConditionService.deleteByIds(conditionIds);
        }

    }



    /**
     * 根据groupid获取条件规则
     * @param groupId
     * @return
     */
    @Override
    public List<TreasureConditionEntity> getCondition(String groupId) {
        List<TreasureConditionEntity> conditionList = treasureConditionService.list().stream().filter(item -> item.getGroupId().equals(groupId)).collect(Collectors.toList());
        return conditionList;
    }

    /**
     * 获取group以及对应的condition
     * @return
     */

    @Override
    public List<ConditionVO> getGroup() {
        List<ConditionVO> conditionVOS=new ArrayList<>();
        //group的list
        List<TreasureConditionGroupEntity> list = list();
        //condition的list
        List<TreasureConditionEntity> conditionEntityList = treasureConditionService.list();
        for (TreasureConditionGroupEntity treasureConditionGroup : list) {
            ConditionVO conditionVO=new ConditionVO();
            BeanUtil.copyProperties(treasureConditionGroup, conditionVO);
            List<TreasureConditionEntity> conditions = conditionEntityList.stream().filter(item -> StrUtil.equals(item.getGroupId(), treasureConditionGroup.getId())).collect(Collectors.toList());
            conditionVO.setCustomValList(conditions);
            conditionVOS.add(conditionVO);
        }

        return conditionVOS;
    }
}
