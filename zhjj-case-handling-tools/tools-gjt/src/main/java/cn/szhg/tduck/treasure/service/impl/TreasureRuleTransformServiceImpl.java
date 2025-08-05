package cn.szhg.tduck.treasure.service.impl;

import cn.szhg.tduck.common.constant.CommonConstants;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.mapper.TreasureRuleTransformMapper;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统转换规则Service业务层处理
 *
 * @author tduck
 * @date 2024-01-02 15:18:39
 */
@Service
public class TreasureRuleTransformServiceImpl extends ServiceImpl<TreasureRuleTransformMapper, TreasureRuleTransformEntity> implements TreasureRuleTransformService {

    @Override
    public List<TreasureRuleTransformEntity> queryAllRuleList() {
        return list(Wrappers.<TreasureRuleTransformEntity>lambdaQuery()
                .eq(TreasureRuleTransformEntity::getDelFlag, CommonConstants.FLAG_NO)
                .orderByAsc(TreasureRuleTransformEntity::getSort));
    }

}
