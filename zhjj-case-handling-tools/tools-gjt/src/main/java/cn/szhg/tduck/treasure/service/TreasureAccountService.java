package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * 关纪通-银行账号管理Service接口
 *
 * @author tduck
 * @date 2024-03-25 14:05:53
 */
public interface TreasureAccountService extends IService<TreasureAccountEntity> {
    /**
     * 获取所有有效的银行账号信息数据列表*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户名称
     * @return 有效数据列表
     */
    List<TreasureAccountEntity> selectAllValidBlankBankAccount(String caseId, String anonymousName);

//    /**
//     * 获取所有有效和不同的银行账号信息数据列表*
//     *
//     * @param caseId        专案id
//     * @param anonymousName 匿名用户名称
//     * @return 有效数据列表
//     */
//    List<TreasureAccountEntity> selectAllValidAndDistinctBlankBankAccount(String caseId, String anonymousName);

    /**
     * 数据补全名称无效数据,用来对名称和交易对方名称缺失的数据进行补全
     *
     * @param caseId 专案id
     * @return 是否处理成功
     */
    boolean handleCompleteInvalidNameData(String caseId);


    /**
     *
     * 数据补全名称无效数据,用来对名称和交易对方名称缺失的数据进行补全
     * @param caseId
     * @param infoLists
     * @return
     */
    List<TreasureTransactionEntity>  handleCompleteInvalidNameDataByZzh(String caseId, List<TreasureTransactionEntity> infoLists);

    /**
     * 保存数据
     * @param treasureAccount
     * @return
     */

    boolean saveByMyself(TreasureAccountEntity treasureAccount);

    /**
     * 更新数据
     * @param treasureAccount
     * @return
     */

    boolean updateByMyself(TreasureAccountEntity treasureAccount);
}
