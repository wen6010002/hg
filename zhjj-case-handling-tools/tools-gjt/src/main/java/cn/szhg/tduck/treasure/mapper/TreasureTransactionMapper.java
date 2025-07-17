package cn.szhg.tduck.treasure.mapper;

import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.vo.*;
import cn.szhg.tduck.treasure.vo.commonTrader.TransactionJointVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 银行流水交易信息Mapper接口
 *
 * @author tduck
 * @date 2023-12-04 15:06:17
 */
public interface TreasureTransactionMapper extends BaseMapper<TreasureTransactionEntity> {


    /*----------------------------------------------------流水分析------------------------------------------------------------------------*/




    /*----------------------------------------------------现金存取------------------------------------------------------------------------*/






//    /**
//     * 现金存取-分页查询*
//     *
//     * @param page          分页对象
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    现金规则+可能交易网点地址规则
//     * @param noWrapper     无现金规则
//     * @return 分页查询结果
//     */
//    Page<TransactionCashVO> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, @Param("entity") TransactionCashVO entity, @Param("shieldWrapper") String shieldWrapper,
//                                                            @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

    /**
     * 现金存取-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    List<TransactionCashVO> listQueryCashStoreAndPaySummary(@Param("entity") TransactionCashVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                            @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

//    /**
//     * 现金存取-更多详情对话框--分页查询*
//     *
//     * @param page          分页对象 todo 删除
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    现金规则+可能交易网点地址规则
//     * @param noWrapper     无现金规则
//     * @return 分页查询结果
//     */
//    Page<TreasureTransactionEntity> pageQueryCashStoreAndPayMore(Page<TreasureTransactionEntity> page,
//                                                                 @Param("entity") TransactionCashVO entity,
//                                                                 @Param("shieldWrapper") String shieldWrapper,
//                                                                 @Param("yesWrapper") String yesWrapper,
//                                                                 @Param("noWrapper") String noWrapper);
//
//    /**
//     * 现金存取-更多详情对话框--列表查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    现金规则+可能交易网点地址规则
//     * @param noWrapper     无现金规则
//     * @return 分页查询结果
//     */
//    List<TreasureTransactionEntity> pageQueryCashStoreAndPayMore(@Param("entity") TransactionCashVO entity,
//                                                                 @Param("shieldWrapper") String shieldWrapper,
//                                                                 @Param("yesWrapper") String yesWrapper,
//                                                                 @Param("noWrapper") String noWrapper);
//

    Boolean deleteByCaseId(String caseId,String shieldWrapper);

    /*----------------------------------------------------现金存取------------------------------------------------------------------------*/




    /***
     * 分页查询-自定义分页查询数据宝典
     * @param page 分页对象
     * @param globalWrapper 分页查询参数（全局规则）
     * @param shieldWrapper 屏蔽规则
     * @param request 参数
     * @return 分页查询结果
     */
    List<TreasureTransactionEntity> pageQueryCustom(Page<TreasureTransactionEntity> page,
                                                    @Param("globalWrapper") String globalWrapper,
                                                    @Param("shieldWrapper") String shieldWrapper,
                                                    @Param("entity") QueryRequestVO request);

//
//    List<TreasureTransactionEntity> listQueryCash(Page<TreasureTransactionEntity> page,
//                                                  @Param("entity") TransactionCashVO entity,
//                                                  @Param("shieldWrapper") String shieldWrapper,
//                                                  @Param("cashWrapper") String cashWrapper,
//                                                  @Param("addressWrapper") String addressWrapper,
//                                                  @Param("globalWrapper") String globalWrapper

    /**
     * 列表查询-查询交易关系*
     *
     * @param customWrapper 查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request       请求参数
     * @return 关系结果
     */
    List<TransactionRelationGraphVO> selectGraphRelation(@Param("customWrapper") String customWrapper, @Param("shieldWrapper") String shieldWrapper, @Param("entity") QueryRequestVO request);

    /**
     * 分页查询-单笔大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    Page<TransactionLargeAmountVO> pageQuerySingleLargeAmount(Page<TransactionLargeAmountVO> page, @Param("entity") TreasureTransactionEntity entity, @Param("shieldWrapper") String shieldWrapper);

    /**
     * 列表查询-单笔大金额*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    List<TransactionLargeAmountVO> pageQuerySingleLargeAmount(@Param("entity") TreasureTransactionEntity entity, @Param("shieldWrapper") String shieldWrapper);

    /**
     * 分页查询-时段大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    Page<TransactionLargeAmountVO> pageQueryMultipleLargeAmount(Page<TransactionLargeAmountVO> page, @Param("entity") TreasureTransactionEntity entity, @Param("shieldWrapper") String shieldWrapper);

    /**
     * 列表查询-时段大金额*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    List<TransactionLargeAmountVO> pageQueryMultipleLargeAmount(@Param("entity") TreasureTransactionEntity entity, @Param("shieldWrapper") String shieldWrapper);




    /**
     * 收支汇总(理财)-分页查询-查询收入支出(理财)数据*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithFinanceSummary(Page<TreasureTransactionEntity> page,
                                                                              @Param("entity") TreasureTransactionEntity entity,
                                                                              @Param("shieldWrapper") String shieldWrapper,
                                                                              @Param("yesWrapper") String yesWrapper,
                                                                              @Param("noWrapper") String noWrapper);
//
//    /**
//     * 收支汇总(理财)-分页查询-查询收入支出(理财)数据*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    有理财规则
//     * @param noWrapper     无理财规则
//     * @return 分页查询结果
//     */
//    List<TreasureTransactionEntity> pageQueryRevenueExpenseWithFinanceSummary(@Param("entity") TreasureTransactionEntity entity, @Param("shieldWrapper") String shieldWrapper,
//                                                                              @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);


    /**
     * 收支汇总(现金)-列表查询-查询收入支出(现金)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithCashSummary(@Param("entity") TransactionRevenueExpenseVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                                               @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

    /**
     * 收支汇总(现金)-列表查询-查询收入支出(现金)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithCashBothSummary(@Param("entity") TransactionRevenueExpenseVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                                                   @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

    /**
     * 收支汇总(现金)-列表查询-查询收入支出(现金)数据-饼图*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithCashSummaryPieChart(@Param("entity") TransactionRevenueExpenseVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                                                       @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

    /**
     * 收支汇总(现金)-列表查询-查询收入支出(现金)数据-饼图-收入有划分*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithCashSummaryPieChartWithIncome(@Param("entity") TransactionRevenueExpenseVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                                                                 @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

    /**
     * 收支汇总(现金)-分页查询-查询收入支出(现金)数据*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithCashSummary(Page<TreasureTransactionEntity> page,
                                                                           @Param("entity") TreasureTransactionEntity entity,
                                                                           @Param("shieldWrapper") String shieldWrapper,
                                                                           @Param("yesWrapper") String yesWrapper,
                                                                           @Param("noWrapper") String noWrapper);

//    /**
//     * 收支汇总(现金)-分页查询-查询收入支出(现金)数据*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    有现金规则
//     * @param noWrapper     无现金规则
//     * @return 分页查询结果
//     */
//    List<TreasureTransactionEntity> pageQueryRevenueExpenseWithCashSummary(@Param("entity") TreasureTransactionEntity entity, @Param("shieldWrapper") String shieldWrapper,
//                                                                           @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

//    /**
//     * 共同交易-分页查询*
//     *
//     * @param page          分页对象
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    Page<TransactionJointVO> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, @Param("entity") TransactionJointVO entity, @Param("shieldWrapper") String shieldWrapper,
//                                                              @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);
//
//    /**
//     * 共同交易-列表查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    List<TransactionJointVO> pageQueryJointTransactionSummary(@Param("entity") TransactionJointVO entity, @Param("shieldWrapper") String shieldWrapper,
//                                                              @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

    /**
     * 共同交易-关系图谱（没有账号信息）
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    List<TransactionJointVO> listQueryJointTransactionGraph(@Param("entity") TransactionJointVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                            @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);


//    /**
//     * 共同交易-更多详情对话框-分页查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    List<TreasureTransactionEntity> pageQueryJointTransactionMore(@Param("entity") TransactionJointVO entity, @Param("shieldWrapper") String shieldWrapper,
//                                                                  @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);



    /**
     * 重点消费-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    List<TransactionLargeScaleConsumptionVO> pageQueryLargeScaleConsumptionSummary(@Param("entity") TransactionLargeScaleConsumptionVO entity,
                                                                                   @Param("shieldWrapper") String shieldWrapper,
                                                                                   @Param("yesWrapper") String yesWrapper,
                                                                                   @Param("noWrapper") String noWrapper,
                                                                                   @Param("globalWrapper") String globalWrapper
    );

    /**
     * 重点消费-图谱关系图*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    List<TransactionLargeScaleConsumptionVO> selectQueryLargeScaleConsumptionGraphRelation(@Param("entity") TransactionLargeScaleConsumptionVO entity, @Param("shieldWrapper") String shieldWrapper,
                                                                                           @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);

//    /**
//     * 列表查询-获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    Set<Long> selectHashMixValueList(@Param("caseId") String caseId);

//    /**
//     * 列表查询-获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    Set<Long> selectHashHfValueList(@Param("caseId") String caseId);

//    /**
//     * 列表查询-获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    Set<Long> selectHashMixValueListByFileIdAndCreateTime(@Param("caseId") String caseId, @Param("fileId") String fileId, @Param("createTime")String createTime);

//    /**
//     * 列表查询-获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    Set<Long> selectHashHfValueListByFileIdAndCreateTime(@Param("caseId") String caseId,@Param("fileId") String fileId,@Param("createTime")String createTime);

    /**
     * 根据专案id物理删除数据*
     *
     * @param caseId 专案id
     * @return 删除结果
     */
    int deleteTransactionByCaseId(@Param("caseId") String caseId);

    /**
     * 获取所有名称是无效的数据*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户
     * @return 查询结果
     */
    List<TreasureTransactionEntity> selectNameIsInvalidBlankBankAccountByName(@Param("caseId") String caseId, @Param("anonymousName") String anonymousName);

    /**
     * 获取所有交易对方名称是无效的数据*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户
     * @return 查询结果
     */
    List<TreasureTransactionEntity> selectNameIsInvalidBlankBankAccountByCounterpartyName(@Param("caseId") String caseId, @Param("anonymousName") String anonymousName);

//    /**
//     * 根据哈希查询数据*
//     * @param hashMix
//     * @param hashHf
//     * @return
//     */
//    List<TreasureTransactionEntity> selectByHashMixAndHashHf(@Param("hashMix") Long hashMix, @Param("hashHf") Long hashHf, @Param("caseId") String caseId);

    /**
     * 根据文件id物理删除数据
     * @param fileId 文件id
     * @return 数量
     */
    int deleteByFileId(@Param("fileId") String fileId);






    List<TreasureTransactionEntity> getFileNameAndSheetNameByCaseId(@Param("caseId") String caseId, @Param("ids") List<String> ids);

    List<String> findDuplicateCodeStrs(String caseId);


    /*----------------------------------------------------共同交易------------------------------------------------------------------------*/

//    /***
//     * 列表查询-自定义列表查询数据宝典
//     * @param customWrapper 分页查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param request 参数
//     * @return 分页查询结果
//     */
//    List<TreasureTransactionEntity> pageQueryCustom(
//                @Param("customWrapper") String customWrapper,
//                @Param("shieldWrapper") String shieldWrapper,
//                @Param("jointWrapper") String jointWrapper,
//                @Param("entity") QueryRequestVO request
//    );



//    /**
//     * 共同交易-更多详情对话框-分页查询*
//     *
//     * @param page          分页对象
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, @Param("entity") TransactionJointVO entity, @Param("shieldWrapper") String shieldWrapper,
//                                                                  @Param("yesWrapper") String yesWrapper, @Param("noWrapper") String noWrapper);
//



    /**
     * 列表查询-分页查询*
     * @param shieldWrapper 屏蔽规则
     * @param globalWrapper 全局规则
     * @return List<TreasureTransactionEntity>
     */
    List<TreasureTransactionEntity> queryPublicGroupName(
            @Param("page") Page<TreasureTransactionEntity> page,
            @Param("entity")TransactionJointVO vo,
            @Param("globalWrapper") String globalWrapper,
            @Param("shieldWrapper") String shieldWrapper);

    /*----------------------------------------------------现金存储------------------------------------------------------------------------*/

    /**
     * 列表查询-分页查询*
     * @param entity TransactionCashVO对象
     * @param shieldWrapper 屏蔽规则
     * @param cashWrapper 现金规则
     * @param addressWrapper 地址规则
     * @return List<TreasureTransactionEntity>
     */

    List<TreasureTransactionEntity> listQueryCash(Page<TreasureTransactionEntity> page,
                                                  @Param("entity") TransactionCashVO entity,
                                                  @Param("shieldWrapper") String shieldWrapper,
                                                  @Param("cashWrapper") String cashWrapper,
                                                  @Param("addressWrapper") String addressWrapper,
                                                  @Param("globalWrapper") String globalWrapper
    );


    /*----------------------------------------------------全览收支汇总------------------------------------------------------------------------*/

    /**
     * 收支汇总(理财)-列表查询-查询收入支出(理财)数据-饼图*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithFinanceSummaryPieChart(@Param("entity") TransactionRevenueExpenseVO entity,
                                                                                          @Param("shieldWrapper") String shieldWrapper,
                                                                                          @Param("yesWrapper") String yesWrapper,
                                                                                          @Param("noWrapper") String noWrapper,
                                                                                          @Param("globalWrapper") String globalWrapper);



    /**
     * 收支汇总(理财)-列表查询-查询收入支出(理财)数据-饼图-收入有划分*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithFinanceSummaryPieChartWithIncome(@Param("entity") TransactionRevenueExpenseVO entity,
                                                                                                    @Param("shieldWrapper") String shieldWrapper,
                                                                                                    @Param("yesWrapper") String yesWrapper,
                                                                                                    @Param("noWrapper") String noWrapper,
                                                                                                    @Param("globalWrapper") String globalWrapper);

    /**
     * 收支汇总(理财)-列表查询-查询收入支出(理财)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithFinanceSummary(@Param("entity") TransactionRevenueExpenseVO entity,
                                                                                  @Param("shieldWrapper") String shieldWrapper,
                                                                                  @Param("yesWrapper") String yesWrapper,
                                                                                  @Param("noWrapper") String noWrapper,
                                                                                  @Param("globalWrapper") String globalWrapper
    );

    /**
     * 收支汇总(理财)-列表查询-查询收入支出(理财)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 查询结果
     */
    List<TransactionRevenueExpenseVO> selectQueryRevenueExpenseWithFinanceBothSummary(@Param("entity") TransactionRevenueExpenseVO entity,
                                                                                      @Param("shieldWrapper") String shieldWrapper,
                                                                                      @Param("yesWrapper") String yesWrapper,
                                                                                      @Param("noWrapper") String noWrapper,
                                                                                      @Param("globalWrapper") String globalWrapper
    );


    /*----------------------------------------------------重点消费------------------------------------------------------------------------*/

    /**
     * 重点消费-分页查询*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    Page<TransactionLargeScaleConsumptionVO> pageQueryLargeScaleConsumptionSummary(Page<TransactionLargeScaleConsumptionVO> page,
                                                                                   @Param("entity") TransactionLargeScaleConsumptionVO entity,
                                                                                   @Param("shieldWrapper") String shieldWrapper,
                                                                                   @Param("yesWrapper") String yesWrapper,
                                                                                   @Param("noWrapper") String noWrapper,
                                                                                   @Param("globalWrapper") String globalWrapper);



}
