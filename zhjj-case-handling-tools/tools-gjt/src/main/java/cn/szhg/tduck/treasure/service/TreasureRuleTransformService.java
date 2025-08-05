package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;


/**
 * 系统转换规则Service接口
 *
 * @author tduck
 * @date 2024-01-02 15:18:39
 */
public interface TreasureRuleTransformService extends IService<TreasureRuleTransformEntity> {

    List<TreasureRuleTransformEntity> queryAllRuleList();

}
