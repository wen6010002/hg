package cn.szhg.tduck.treasure.service;

import cn.szhg.tduck.common.echart.EchartOption;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.vo.*;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;
import java.util.Set;

/**
 * 银行流水交易信息Service接口
 *
 * @author tduck
 * @date 2023-12-04 15:06:17
 */
public interface TreasureTransactionService extends IService<TreasureTransactionEntity> {

    /***
     * 分页查询数据宝典-对象
     * @param page 分页对象
     * @param wrapper 分页查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request 参数
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryCustom(Page<TreasureTransactionEntity> page, String wrapper,String jointWrapper, String shieldWrapper, QueryRequestVO request);

    /***
     * 列表查询数据宝典-对象
     * @param wrapper 分页查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request 参数
     * @return 分页查询结果
     */
    List<TreasureTransactionEntity> listQueryCustom(String wrapper, String shieldWrapper,String jointWrapper, QueryRequestVO request);

    /**
     * 查询交易关系*
     *
     * @param wrapper       查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request       请求参数
     * @return 关系结果
     */
    List<TransactionRelationGraphVO> selectGraphRelation(String wrapper, String shieldWrapper, QueryRequestVO request);

    /**
     * 分页查询-单笔大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    Page<TransactionLargeAmountVO> pageQuerySingleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity entity, String shieldWrapper);

    /**
     * 列表查询-单笔大金额*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    List<TransactionLargeAmountVO> listQuerySingleLargeAmount(TreasureTransactionEntity entity, String shieldWrapper);

    /**
     * 分页查询-时段大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    Page<TransactionLargeAmountVO> pageQueryMultipleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity entity, String shieldWrapper);

    /**
     * 列表查询-时段大金额*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    List<TransactionLargeAmountVO> listQueryMultipleLargeAmount(TreasureTransactionEntity entity, String shieldWrapper);

    /**
     * 查询收支汇总(理财)-柱状图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 柱状图数据
     */
    EchartOption selectQueryRevenueExpenseWithFinanceBarChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 查询收支汇总(理财)-饼图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 柱状图数据
     */
    EchartOption selectQueryRevenueExpenseWithFinancePieChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 分页查询-查询收入支出(理财)数据*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithFinanceSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 列表查询-查询收入支出(理财)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 分页查询结果
     */
    List<TreasureTransactionEntity> listQueryRevenueExpenseWithFinanceSummary(TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper);


    /**
     * 查询收支汇总(现金)-柱状图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 柱状图数据
     */
    EchartOption selectQueryRevenueExpenseWithCashBarChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 查询收支汇总(现金)-饼图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 柱状图数据
     */
    EchartOption selectQueryRevenueExpenseWithCashPieChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 分页查询-查询收入支出(现金)数据*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithCashSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 列表查询-查询收入支出(现金)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    List<TreasureTransactionEntity> listQueryRevenueExpenseWithCashSummary(TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 现金存取-分页查询*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    Page<TransactionCashVO> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 现金存取-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    List<TransactionCashVO> listQueryCashStoreAndPaySummary(TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 现金存取-更多详情对话框-分页查询*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryCashStoreAndPayMore(Page<TreasureTransactionEntity> page, TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 现金存取-更多详情对话框-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    List<TreasureTransactionEntity> listQueryCashStoreAndPayMore(TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 共同交易-分页查询*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    Page<TransactionJointVO> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 共同交易-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    List<TransactionJointVO> listQueryJointTransactionSummary(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 共同交易-关系图谱（没有账号信息）
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    List<TransactionJointVO> listQueryJointTransactionGraph(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 共同交易-更多详情对话框-分页查询*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

    /**
     * 共同交易-更多详情对话框-分页查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    List<TreasureTransactionEntity> listQueryJointTransactionMore(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper);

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
    Page<TransactionLargeScaleConsumptionVO> pageQueryLargeScaleConsumptionSummary(Page<TransactionLargeScaleConsumptionVO> page, TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
                                                                                   String yesWrapper, String noWrapper);

    /**
     * 重点消费-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    List<TransactionLargeScaleConsumptionVO> listQueryLargeScaleConsumptionSummary(TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
                                                                                   String yesWrapper, String noWrapper);

    /**
     * 重点消费-图谱关系图*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    List<TransactionLargeScaleConsumptionVO> selectQueryLargeScaleConsumptionGraphRelation(TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
                                                                                           String yesWrapper, String noWrapper);

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    Set<Long> selectHashMixValueList(String caseId);

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    Set<Long> selectHashHfValueList(String caseId);

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    Set<Long> selectHashMixValueListByFileIdAndCreateTime(String caseId, String fileId, String createTime);

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    Set<Long> selectHashHfValueListByFileIdAndCreateTime(String caseId,String fileId,String createTime);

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
     * 处理数据，把其中的流水属性【其它】根据条件转为【工资】*
     *
     * @param caseId 专案id
     * @return 是否处理成功
     */
    boolean handleOtherDataToSalaryData(String caseId);


    /**
     * 处理数据，把其中的流水属性【其它】根据条件转为【工资】*
     * @param caseId
     * @return
     */
    List<TreasureTransactionEntity> handleOtherDataToSalaryDataByZzh(String caseId,List<TreasureTransactionEntity> infoLists);


    /**
     * 根据hashMix和hashHf查询出对应的数据集
     */
    List<TreasureTransactionEntity> selectByHashMixAndHashHf(Long hashMix, Long hashHf, String caseId);


    /**
     * 根据fileId删除数据
     * @param fileId
     * @return
     */
    Boolean deleteByFileId(String fileId);


    /**
     * 查询现金交易
     * @param vo
     * @param shieldWrapper
     * @param cashWrapper
     * @param addressWrapper
     * @return
     */
    List<TreasureTransactionEntity> pageQueryCash(TransactionCashVO vo, String shieldWrapper, String cashWrapper, String addressWrapper);


    /**
     * 根据fileId查询数据
     * @param id
     * @return
     */

    List<TreasureTransactionEntity> selectByFileId(String id);

    /**
     * 查询choiceList
     * @param caseId
     * @return
     */

    ChoiceListVO queryChoiceList(String caseId);

    /**
     * 共同交易
     * @param vo
     * @return
     */

    List<TransactionJointVO> getJointResult( TransactionJointVO vo);

    /**
     * 共同交易图谱
     * @param result
     * @param vo
     */

    List<TransactionJointVO> getJointResultGraph(List<TransactionJointVO> result, TransactionJointVO vo);


    /**
     * 过滤共同交易结果
     * @param result
     * @param vo
     * @return
     */

    List<TransactionJointVO> filterJointResult(List<TransactionJointVO> result, TransactionJointVO vo);

    /**
     * 获取文件名和sheet名
     * @param caseId
     * @return
     */
    List<TreasureTransactionEntity> getFileNameAndSheetNameByCaseId(String caseId);
}
