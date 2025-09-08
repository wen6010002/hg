package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.common.echart.EchartOption;
import cn.szhg.tduck.common.echart.EchartSeriesData;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.vo.*;
import cn.szhg.tduck.treasure.vo.commonTrader.CommonTraderObject;
import cn.szhg.tduck.treasure.vo.commonTrader.TransactionJointVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 银行流水交易信息Service接口
 *
 * @author tduck
 * @date 2023-12-04 15:06:17
 */
public interface TreasureTransactionService extends IService<TreasureTransactionEntity> {
    /*----------------------------------------------------基础方法------------------------------------------------------------------------*/

//    int deleteBatchPhysicalByIds(List<String> ids);

    /*----------------------------------------------------流水分析------------------------------------------------------------------------*/


    void exportAll(QueryRequestVO request);



    /*----------------------------------------------------现金存取------------------------------------------------------------------------*/


    /**
     * 现金存取-分页查询*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @return 分页查询结果
     */
    Page<TransactionCashVO> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, TransactionCashVO entity);




    /**
     * 现金存取-更多详情对话框-分页查询*
     *
     * @param vo        查询参数
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> listQueryCashStoreAndPayMore(Page<TreasureTransactionEntity> page, TransactionCashVO vo);



    /**
     * 现金存取-文件导出
     *
     * @param vo        查询参数
     */
    void export(TransactionCashVO vo);


    /*----------------------------------------------------现金存取end------------------------------------------------------------------------*/




//    /**
//     * 共同交易
//     * @param vo
//     * @return
//     */
//
//    List<TransactionJointVO> getJointResult( TransactionJointVO vo);


//        /**
//     * 共同交易-分页查询*
//     *
//     * @param page          分页对象
//     * @param entity        查询参数
//     * @return 分页查询结果
//     */
//    JointPageVo<TransactionJointVO>  pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO entity);
//

//
//    /**
//     * 共同交易-更多详情对话框-分页查询*
//     *
//     * @param page          分页对象
//     * @param entity        查询参数
//     * @return 分页查询结果
//     */
//    Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, TransactionJointVO entity);
//
      List<TreasureTransactionEntity> queryPublicGroupName(Page<TreasureTransactionEntity> page, TransactionJointVO vo);

      List<String> queryAllBenNames(String caseId);

//    List<CommonTraderObject> listQueryJointTransactionGraph(TransactionJointVO vo);
//


//    void exportExcel(TransactionJointVO vo);

    /**
     * 共同交易-获取所有的本方交易集合
     *
     * @param caseId          专案id
     * @return 分页查询结果
     */
    List<CommonTraderObject> getTraderObject(String caseId, LocalDateTime start,LocalDateTime end);

    /*----------------------------------------------------共同交易end------------------------------------------------------------------------*/




    /**
     * 重点消费-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    Page<TransactionLargeScaleConsumptionVO> pageQueryLargeScaleConsumptionSummary(Page<TransactionLargeScaleConsumptionVO> page,
                                                                                   TransactionLargeScaleConsumptionVO vo);


    void exportLargeScaleConsumptionSummary(TransactionLargeScaleConsumptionVO vo);


    /**
     * 查询choiceList
     * @param caseId 专案id
     * @return ChoiceListVO
     */

    ChoiceListVO queryChoiceList(String caseId);



    /*----------------------------------------------------重点消费资金流动end------------------------------------------------------------------------*/




    /***
     * 分页查询数据宝典-对象
     * @param request 参数
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryCustom(QueryRequestVO request);



    /**
     * 查询交易关系*
     *
     * @param request       请求参数
     * @return 关系结果
     */
    List<TransactionRelationGraphVO> selectGraphRelation(QueryRequestVO request);

    /**
     * 分页查询-单笔大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @return 分页查询结果
     */
    Page<TransactionLargeAmountVO> pageQuerySingleLargeAmount(Page<TransactionLargeAmountVO> page,
                                                              TreasureTransactionEntity entity,
                                                              Boolean shieldFlag);

    /**
     * 列表查询-单笔大金额*
     *
     * @param entity        查询参数
     * @param shieldFlag    屏蔽规则标识
     * @return 分页查询结果
     */
    List<TransactionLargeAmountVO> listQuerySingleLargeAmount(TreasureTransactionEntity entity, Boolean shieldFlag);

    /**
     * 分页查询-时段大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldFlag    屏蔽规则标识
     * @return 分页查询结果
     */
    Page<TransactionLargeAmountVO> pageQueryMultipleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity entity, Boolean shieldFlag);

    /**
     * 列表查询-时段大金额*
     *
     * @param entity        查询参数
     * @param shieldFlag    屏蔽规则标识
     * @return 分页查询结果
     */
    List<TransactionLargeAmountVO> listQueryMultipleLargeAmount(TreasureTransactionEntity entity, Boolean shieldFlag);

    /**
     * 查询收支汇总(理财)-柱状图数据*
     *
     * @param entity        查询参数
     * @param shieldFlag    屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 柱状图数据
     */
    EchartOption<BigDecimal> selectQueryRevenueExpenseWithFinanceBarChart(TransactionRevenueExpenseVO entity, Boolean shieldFlag, String yesWrapper, String noWrapper);

    /**
     * 查询收支汇总(理财)-饼图数据*
     *
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 柱状图数据
     */
    EchartOption<EchartSeriesData<BigDecimal>>  selectQueryRevenueExpenseWithFinancePieChart(TransactionRevenueExpenseVO entity, Boolean shieldFlag, String yesWrapper, String noWrapper);

    /**
     * 分页查询-查询收入支出(理财)数据*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithFinanceSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity entity, Boolean shieldFlag, String yesWrapper, String noWrapper);



    /**
     * 查询收支汇总(现金)-柱状图数据*
     *
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 柱状图数据
     */
    EchartOption selectQueryRevenueExpenseWithCashBarChart(TransactionRevenueExpenseVO entity, Boolean shieldFlag, String yesWrapper, String noWrapper);

    /**
     * 查询收支汇总(现金)-饼图数据*
     *
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 柱状图数据
     */
    EchartOption selectQueryRevenueExpenseWithCashPieChart(TransactionRevenueExpenseVO entity, Boolean shieldFlag, String yesWrapper, String noWrapper);

    /**
     * 分页查询-查询收入支出(现金)数据*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithCashSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity entity, Boolean shieldFlag, String yesWrapper, String noWrapper);


    /**
     * 重点消费-图谱关系图*
     *
     * @param entity        查询参数
     * @param shieldFlag 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    List<TransactionLargeScaleConsumptionVO> selectQueryLargeScaleConsumptionGraphRelation(TransactionLargeScaleConsumptionVO entity,
                                                                                           Boolean shieldFlag,
                                                                                           String yesWrapper, String noWrapper,List<String> tradingName);

    /**
     * 根据专案id物理删除数据*
     *
     * @param caseId 专案id
     * @return 删除结果
     */
    boolean deleteTransactionByCaseId(String caseId);

    /**
     * 获取所有名称是无效的数据*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户
     * @return 查询结果
     */
    List<TreasureTransactionEntity> selectNameIsInvalidBlankBankAccountByName(String caseId, String anonymousName);

    /**
     * 获取所有交易对方名称是无效的数据*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户
     * @return 查询结果
     */
    List<TreasureTransactionEntity> selectNameIsInvalidBlankBankAccountByCounterpartyName(String caseId, String anonymousName);



    /**
     * 删除过滤规则数据
     * @param caseId 专案id
     * @return 是否成功
     */
    Boolean deleteShieldData(String caseId);


    int queryDuplicateCount(String caseId, String currentFileId);


    void addStatementAttributesForCash(String caseId);

    void addStatementAttributesForBank(String caseId);

    void addStatementAttributesForLargeCosummary(String caseId);


    List<String> listPeople(TransactionLargeScaleConsumptionVO vo, Boolean shieldFlag, String largeScaleConsumptionWrapper, String resourceWrapper);
}
