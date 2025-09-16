package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.manage.TreasureAccountEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 关纪通-银行账号管理Mapper接口
 *
 * @author tduck
 * @date 2024-03-25 14:05:53
 */
public interface TreasureAccountMapper extends BaseMapper<TreasureAccountEntity> {
//    /**
//     * 获取所有有效的银行账号信息数据列表*
//     *
//     * @param anonymousName 匿名用户名称
//     * @param caseId        专案id
//     * @return 有效数据列表
//     */
//    List<TreasureAccountEntity> selectAllValidBlankBankAccount(@Param("caseId") String caseId, @Param("anonymousName") String anonymousName);

    /**
     * 获取所有有效和不同的银行账号信息数据列表*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户名称
     * @return 有效数据列表
     */
    List<TreasureAccountEntity> selectAllValidAndDistinctBlankBankAccount(@Param("caseId") String caseId, @Param("anonymousName") String anonymousName);

    /**
     * 根据id物理删除数据*
     *
     * @param id id
     * @return 删除结果
     */
    int deleteTreasureAccountById(@Param("id") String id);

    /**
     * 根据id物理删除数据*
     *
     * @param id id
     * @return 删除结果
     */
    int deleteTreasureAccountByIds(@Param("id") String id);

    /**
     *  清空表
     */
    @Update("TRUNCATE TABLE treasure_account")
    void truncateTable();

    /**
     *  批量更新
     */
    boolean updateBatch(List<TreasureAccountEntity> updateList);

    /**
     *  批量插入
     */
    boolean batchInsert(List<TreasureAccountEntity> insertList);
}
