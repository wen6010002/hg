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
     * 清空数据库中的数据
     */
    void truncateTable();

    /**
     * 加载数据库中的账户信息（在存入账户数据之前触发）
     */
    void loadDbAccount();

    /**
     * 保存数据
     * @param treasureAccount 账户信息
     * @return 是否存入成功
     */
    boolean saveByMyself(TreasureAccountEntity treasureAccount);

    /**
     * 更新数据
     * @param treasureAccount 账户信息
     * @return 是否跟新成功
     */

    boolean updateByMyself(TreasureAccountEntity treasureAccount);

    /**
     * 存储银行账户信息到内存中
     * @param list 数组
     */
    void saveTreasureAccountToMap(List<TreasureTransactionEntity> list);


    /**
     * 存储银行账户信息
     */
    void saveTreasureAccountToDb();

    /**
     * 填充匿名用户名称
     */
    void fillAnonymousNames();

}
