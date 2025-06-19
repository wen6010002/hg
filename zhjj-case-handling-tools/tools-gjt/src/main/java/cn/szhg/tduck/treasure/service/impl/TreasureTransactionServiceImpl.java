package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.echart.EchartOption;
import cn.szhg.tduck.common.echart.EchartSeries;
import cn.szhg.tduck.common.echart.EchartSeriesData;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.mapper.TreasureTransactionMapper;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.vo.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 银行流水交易信息Service业务层处理
 *
 * @author tduck
 * @date 2023-12-04 15:06:17
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TreasureTransactionServiceImpl extends ServiceImpl<TreasureTransactionMapper, TreasureTransactionEntity> implements TreasureTransactionService {


    private final TreasureRuleFilterServiceImpl treasureRuleFilterService;


    /***
     * 分页查询数据宝典-对象
     * @param page 分页对象
     * @param wrapper 分页查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request       请求参数
     * @return 分页查询结果
     */
    @Override
    public Page<TreasureTransactionEntity> pageQueryCustom(Page<TreasureTransactionEntity> page, String wrapper, String jointWrapper, String shieldWrapper, QueryRequestVO request) {
        return baseMapper.pageQueryCustom(page, wrapper, jointWrapper, shieldWrapper, request);
    }

    /***
     * 列表查询数据宝典-对象
     * @param wrapper 分页查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request       请求参数
     * @return 分页查询结果
     */
    @Override
    public List<TreasureTransactionEntity> listQueryCustom(String wrapper, String shieldWrapper, String jointWrapper, QueryRequestVO request) {
        System.out.println(shieldWrapper);
        return baseMapper.pageQueryCustom(wrapper, shieldWrapper, jointWrapper, request);
    }

    /**
     * 查询交易关系*
     *
     * @param wrapper       查询参数
     * @param shieldWrapper 屏蔽规则
     * @param request       请求参数
     * @return 关系结果
     */
    @Override
    public List<TransactionRelationGraphVO> selectGraphRelation(String wrapper, String shieldWrapper, QueryRequestVO request) {
        return baseMapper.selectGraphRelation(wrapper, shieldWrapper, request);
    }

    /**
     * 分页查询-单笔大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    @Override
    public Page<TransactionLargeAmountVO> pageQuerySingleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity entity, String shieldWrapper) {
        return baseMapper.pageQuerySingleLargeAmount(page, entity, shieldWrapper);
    }

    /**
     * 列表查询-单笔大金额*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    @Override
    public List<TransactionLargeAmountVO> listQuerySingleLargeAmount(TreasureTransactionEntity entity, String shieldWrapper) {
        return baseMapper.pageQuerySingleLargeAmount(entity, shieldWrapper);
    }

    /**
     * 分页查询-时段大金额*
     *
     * @param page          分页对象
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    @Override
    public Page<TransactionLargeAmountVO> pageQueryMultipleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity entity, String shieldWrapper) {
        return baseMapper.pageQueryMultipleLargeAmount(page, entity, shieldWrapper);
    }

    /**
     * 列表查询-时段大金额*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @return 分页查询结果
     */
    @Override
    public List<TransactionLargeAmountVO> listQueryMultipleLargeAmount(TreasureTransactionEntity entity, String shieldWrapper) {
        return baseMapper.pageQueryMultipleLargeAmount(entity, shieldWrapper);
    }

    /**
     * 查询收支汇总(理财)-柱状图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 柱状图数据
     */
    @Override
    public EchartOption<BigDecimal> selectQueryRevenueExpenseWithFinanceBarChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        EchartOption<BigDecimal> echartOption = new EchartOption<>();
        Set<String> legend = new HashSet<>();
        legend.add("收入");
        legend.add("支出");
        List<String> xData = new ArrayList<>();
        List<EchartSeries<BigDecimal>> series = new ArrayList<>();
        List<TransactionRevenueExpenseVO> queryResult = new ArrayList<>();
        String financeType = entity.getFinanceType();
        //  todo 改成策略模式
        switch (QueryMethodEnum.getMethodByCode(financeType)) {
//            含有理财
            case INCLUDE:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, null, null);
                break;
//            并有理财
            case EQ:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceBothSummary(entity, shieldWrapper, yesWrapper, noWrapper);
                break;
//            只有理财
            case FULL_EQ:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, yesWrapper, null);
                break;
//            没有理财
            case NOT_INCLUDE:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, null, noWrapper);
                break;
            default:
                break;
        }
        String tradingTimeSlotFormat = entity.getTradingTimeSlotFormat();
        //对传进来的日期进行格式化
        if (ObjectUtil.isNotNull(tradingTimeSlotFormat) && ObjectUtil.equals(tradingTimeSlotFormat, TreasureConstants.TRADING_TIME_SLOT_YEAR)) {
            tradingTimeSlotFormat = "yyyy";
        } else if (ObjectUtil.isNotNull(tradingTimeSlotFormat) && ObjectUtil.equals(tradingTimeSlotFormat, TreasureConstants.TRADING_TIME_SLOT_MONTH)) {
            tradingTimeSlotFormat = "yyyy-MM";
        } else if (ObjectUtil.isNotNull(tradingTimeSlotFormat) && ObjectUtil.equals(tradingTimeSlotFormat, TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT)) {
            tradingTimeSlotFormat = "yyyy-MM-dd";
        }


        for (String name : legend) {
            EchartSeries<BigDecimal> echartSeries = new EchartSeries<>();
            echartSeries.setName(name);
            List<BigDecimal> yDataList = new ArrayList<>();
            Map<String, BigDecimal> xyDataMap = new TreeMap<>();
            for (TransactionRevenueExpenseVO transaction : queryResult) {
                if (ObjectUtil.isNull(transaction) || transaction.getTradingTimeSlot().length() < 5) {
                    continue;
                }
                //交易日期
                DateTime dateTime = DateUtil.parse(transaction.getTradingTimeSlot());
                String tradingTimeNow = DateUtil.format(dateTime, tradingTimeSlotFormat);
                //判断需要让其tradingflag等于name
                if (ObjectUtil.isNull(xyDataMap.get(tradingTimeNow)) && ObjectUtil.equals(name, transaction.getTradingFlag())) {
                    xyDataMap.put(tradingTimeNow, new BigDecimal(0));
                } else if (ObjectUtil.equals(name, transaction.getTradingFlag())) {
                    xyDataMap.put(tradingTimeNow, xyDataMap.get(tradingTimeNow).add(transaction.getTradeSumAmount()));
                }
            }
            yDataList.addAll(xyDataMap.values());
            echartSeries.setData(yDataList);
            series.add(echartSeries);
            if (xData.size() == 0) {
                xData.addAll(xyDataMap.keySet());
            }

        }
        echartOption.setLegend(legend);
        echartOption.setXAxisData(xData);
        echartOption.setSeriesData(series);
        return echartOption;
    }

    /**
     * 查询收支汇总(理财)-饼图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 柱状图数据
     */
    @Override
    public EchartOption<EchartSeriesData<BigDecimal>> selectQueryRevenueExpenseWithFinancePieChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        EchartOption<EchartSeriesData<BigDecimal>> echartOption = new EchartOption<>();
        Set<String> legend = new HashSet<>();
        List<EchartSeries<EchartSeriesData<BigDecimal>>> series = new ArrayList<>();
        List<TransactionRevenueExpenseVO> queryResult;

        if (BooleanUtil.isTrue(entity.getEnableIncome())) {
            queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummaryPieChartWithIncome(entity, shieldWrapper, yesWrapper, noWrapper);
        } else {
            queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummaryPieChart(entity, shieldWrapper, null, null);
        }
        EchartSeries<EchartSeriesData<BigDecimal>> pieSeries = new EchartSeries<>();
        List<EchartSeriesData<BigDecimal>> pieSeriesDataList = new ArrayList<>();
        for (TransactionRevenueExpenseVO transaction : queryResult) {
            legend.add(transaction.getTradingFlag());
            EchartSeriesData<BigDecimal> seriesData = new EchartSeriesData<>();
            seriesData.setName(transaction.getTradingFlag()).setValue(transaction.getTradeSumAmount());
            pieSeriesDataList.add(seriesData);
        }
        pieSeries.setData(pieSeriesDataList);
        series.add(pieSeries);
        echartOption.setLegend(legend);
        echartOption.setSeriesData(series);
        return echartOption;
    }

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
    @Override
    public Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithFinanceSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryRevenueExpenseWithFinanceSummary(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 列表查询-查询收入支出(理财)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有理财规则
     * @param noWrapper     无理财规则
     * @return 分页查询结果
     */
    @Override
    public List<TreasureTransactionEntity> listQueryRevenueExpenseWithFinanceSummary(TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, yesWrapper, noWrapper);
    }


    /**
     * 查询收支汇总(现金)-柱状图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 柱状图数据
     */
    @Override
    public EchartOption<BigDecimal> selectQueryRevenueExpenseWithCashBarChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        EchartOption<BigDecimal> echartOption = new EchartOption<>();
        Set<String> legend = new HashSet<>();
        legend.add("收入");
        legend.add("支出");
        List<String> xData = new ArrayList<>();
        List<EchartSeries<BigDecimal>> series = new ArrayList<>();
        List<TransactionRevenueExpenseVO> queryResult = new ArrayList<>();
        String financeType = entity.getCashType();
        switch (QueryMethodEnum.getMethodByCode(financeType)) {
//            含有现金
            case INCLUDE:
                queryResult = baseMapper.selectQueryRevenueExpenseWithCashSummary(entity, shieldWrapper, null, null);
                break;
//            并有现金
            case EQ:
                queryResult = baseMapper.selectQueryRevenueExpenseWithCashBothSummary(entity, shieldWrapper, yesWrapper, noWrapper);
                break;
//            只有现金
            case FULL_EQ:
                queryResult = baseMapper.selectQueryRevenueExpenseWithCashSummary(entity, shieldWrapper, yesWrapper, null);
                break;
//            没有现金
            case NOT_INCLUDE:
                queryResult = baseMapper.selectQueryRevenueExpenseWithCashSummary(entity, shieldWrapper, null, noWrapper);
                break;
            default:
                break;
        }

        String tradingTimeSlotFormat = entity.getTradingTimeSlotFormat();
        //对传进来的日期进行格式化

        if (ObjectUtil.isNotNull(tradingTimeSlotFormat) && ObjectUtil.equals(tradingTimeSlotFormat, TreasureConstants.TRADING_TIME_SLOT_YEAR)) {
            tradingTimeSlotFormat = "yyyy";
        } else if (ObjectUtil.isNotNull(tradingTimeSlotFormat) && ObjectUtil.equals(tradingTimeSlotFormat, TreasureConstants.TRADING_TIME_SLOT_MONTH)) {
            tradingTimeSlotFormat = "yyyy-MM";
        } else if (ObjectUtil.isNotNull(tradingTimeSlotFormat) && ObjectUtil.equals(tradingTimeSlotFormat, TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT)) {
            tradingTimeSlotFormat = "yyyy-MM-dd";
        }

        for (String name : legend) {
            EchartSeries<BigDecimal> echartSeries = new EchartSeries<>();
            echartSeries.setName(name);
            List<BigDecimal> yDataList = new ArrayList<>();
            Map<String, BigDecimal> xyDataMap = new TreeMap<>();
            for (TransactionRevenueExpenseVO transaction : queryResult) {
                if (ObjectUtil.isNull(transaction) || transaction.getTradingTimeSlot().length() < 5) {
                    continue;
                }
                //交易日期
                DateTime dateTime = DateUtil.parse(transaction.getTradingTimeSlot());
                String tradingTimeNow = DateUtil.format(dateTime, tradingTimeSlotFormat);
                if (ObjectUtil.isNull(xyDataMap.get(tradingTimeNow)) && ObjectUtil.equals(name, transaction.getTradingFlag())) {
                    xyDataMap.put(tradingTimeNow, new BigDecimal(0));
                } else if (ObjectUtil.equals(name, transaction.getTradingFlag())) {
                    xyDataMap.put(tradingTimeNow, xyDataMap.get(tradingTimeNow).add(transaction.getTradeSumAmount()));
                }
            }
            yDataList.addAll(xyDataMap.values());
            echartSeries.setData(yDataList);
            series.add(echartSeries);
            if (xData.size() == 0) {
                xData.addAll(xyDataMap.keySet());
            }
        }
        echartOption.setLegend(legend);
        echartOption.setXAxisData(xData);
        echartOption.setSeriesData(series);
        return echartOption;
    }

    /**
     * 查询收支汇总(现金)-饼图数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 柱状图数据
     */
    @Override
    public EchartOption<EchartSeriesData<BigDecimal>> selectQueryRevenueExpenseWithCashPieChart(TransactionRevenueExpenseVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        EchartOption<EchartSeriesData<BigDecimal>> echartOption = new EchartOption<>();
        Set<String> legend = new HashSet<>();
        List<EchartSeries<EchartSeriesData<BigDecimal>>> series = new ArrayList<>();
        List<TransactionRevenueExpenseVO> queryResult;

        if (BooleanUtil.isTrue(entity.getEnableIncome())) {
            queryResult = baseMapper.selectQueryRevenueExpenseWithCashSummaryPieChartWithIncome(entity, shieldWrapper, yesWrapper, noWrapper);
        } else {
            queryResult = baseMapper.selectQueryRevenueExpenseWithCashSummaryPieChart(entity, shieldWrapper, null, null);
        }
        EchartSeries<EchartSeriesData<BigDecimal>> pieSeries = new EchartSeries<>();
        List<EchartSeriesData<BigDecimal>> pieSeriesDataList = new ArrayList<>();
        for (TransactionRevenueExpenseVO transaction : queryResult) {
            legend.add(transaction.getTradingFlag());
            EchartSeriesData<BigDecimal> seriesData = new EchartSeriesData<>();
            seriesData.setName(transaction.getTradingFlag()).setValue(transaction.getTradeSumAmount());
            pieSeriesDataList.add(seriesData);
        }
        pieSeries.setData(pieSeriesDataList);
        series.add(pieSeries);
        echartOption.setLegend(legend);
        echartOption.setSeriesData(series);
        return echartOption;
    }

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
    @Override
    public Page<TreasureTransactionEntity> pageQueryRevenueExpenseWithCashSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryRevenueExpenseWithCashSummary(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 列表查询-查询收入支出(现金)数据*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    有现金规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    @Override
    public List<TreasureTransactionEntity> listQueryRevenueExpenseWithCashSummary(TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryRevenueExpenseWithCashSummary(entity, shieldWrapper, yesWrapper, noWrapper);
    }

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
    @Override
    public Page<TransactionCashVO> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryCashStoreAndPaySummary(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }


    /**
     *
     */

    /**
     * 现金存取-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 列表查询结果
     */
    @Override
    public List<TransactionCashVO> listQueryCashStoreAndPaySummary(TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryCashStoreAndPaySummary(entity, shieldWrapper, yesWrapper, noWrapper);
    }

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
    @Override
    public Page<TreasureTransactionEntity> pageQueryCashStoreAndPayMore(Page<TreasureTransactionEntity> page, TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryCashStoreAndPayMore(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 现金存取-更多详情对话框-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    现金规则+可能交易网点地址规则
     * @param noWrapper     无现金规则
     * @return 分页查询结果
     */
    @Override
    public List<TreasureTransactionEntity> listQueryCashStoreAndPayMore(TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryCashStoreAndPayMore(entity, shieldWrapper, yesWrapper, noWrapper);
    }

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
    @Override
    public Page<TransactionJointVO> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryJointTransactionSummary(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 共同交易-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    @Override
    public List<TransactionJointVO> listQueryJointTransactionSummary(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryJointTransactionSummary(entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 共同交易-关系图谱（没有账号信息）
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    @Override
    public List<TransactionJointVO> listQueryJointTransactionGraph(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return List.of();
    }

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
    @Override
    public Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryJointTransactionMore(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 共同交易-更多详情对话框-分页查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    共同交易规则规则
     * @param noWrapper     无规则
     * @return 分页查询结果
     */
    @Override
    public List<TreasureTransactionEntity> listQueryJointTransactionMore(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryJointTransactionMore(entity, shieldWrapper, yesWrapper, noWrapper);
    }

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
    @Override
    public Page<TransactionLargeScaleConsumptionVO> pageQueryLargeScaleConsumptionSummary(Page<TransactionLargeScaleConsumptionVO> page, TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
                                                                                          String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryLargeScaleConsumptionSummary(page, entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 重点消费-列表查询*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    @Override
    public List<TransactionLargeScaleConsumptionVO> listQueryLargeScaleConsumptionSummary(TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
                                                                                          String yesWrapper, String noWrapper) {
        return baseMapper.pageQueryLargeScaleConsumptionSummary(entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 重点消费-图谱关系图*
     *
     * @param entity        查询参数
     * @param shieldWrapper 屏蔽规则
     * @param yesWrapper    重点消费规则（大额消费规则）
     * @param noWrapper     现金规则|他人转账规则
     * @return 分页查询结果
     */
    @Override
    public List<TransactionLargeScaleConsumptionVO> selectQueryLargeScaleConsumptionGraphRelation(TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
                                                                                                  String yesWrapper, String noWrapper) {
        return baseMapper.selectQueryLargeScaleConsumptionGraphRelation(entity, shieldWrapper, yesWrapper, noWrapper);
    }

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    @Override
    public Set<Long> selectHashMixValueList(String caseId) {
        return baseMapper.selectHashMixValueList(caseId);
    }

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    @Override
    public Set<Long> selectHashHfValueList(String caseId) {
        return baseMapper.selectHashHfValueList(caseId);
    }


    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    @Override
    public Set<Long> selectHashMixValueListByFileIdAndCreateTime(String caseId, String fileId, String createTime) {
        return baseMapper.selectHashMixValueListByFileIdAndCreateTime(caseId, fileId, createTime);
    }

    /**
     * 获取已有的哈希列表*
     *
     * @param caseId 专案id
     * @return 哈希列表
     */
    @Override
    public Set<Long> selectHashHfValueListByFileIdAndCreateTime(String caseId, String fileId, String createTime) {
        return baseMapper.selectHashHfValueListByFileIdAndCreateTime(caseId, fileId, createTime);
    }

    /**
     * 根据专案id物理删除数据*
     *
     * @param caseId 专案id
     * @return 删除结果
     */
    @Override
    public boolean deleteTransactionByCaseId(String caseId) {
        return SqlHelper.retBool(baseMapper.deleteTransactionByCaseId(caseId));
    }

    /**
     * 获取所有名称是无效的数据*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户
     * @return 查询结果
     */

    @Override
    public List<TreasureTransactionEntity> selectNameIsInvalidBlankBankAccountByName(String caseId, String anonymousName) {
        return baseMapper.selectNameIsInvalidBlankBankAccountByName(caseId, anonymousName);
    }

    /**
     * 获取所有交易对方名称是无效的数据*
     *
     * @param caseId        专案id
     * @param anonymousName 匿名用户
     * @return 查询结果
     */
    @Override
    public List<TreasureTransactionEntity> selectNameIsInvalidBlankBankAccountByCounterpartyName(String caseId, String anonymousName) {
        return baseMapper.selectNameIsInvalidBlankBankAccountByCounterpartyName(caseId, anonymousName);
    }

    /**
     * 处理数据，把其中的流水属性【其它】根据条件转为【工资】*
     *
     * @param caseId 专案id
     * @return 是否处理成功
     */
    @Override
    public boolean handleOtherDataToSalaryData(String caseId) {
        try {
            List<TreasureTransactionEntity> salaryList = list(Wrappers.<TreasureTransactionEntity>lambdaQuery()
                    .eq(TreasureTransactionEntity::getCaseId, caseId)
                    .eq(TreasureTransactionEntity::getStatementAttributes, TreasureConstants.STATEMENT_ATTRIBUTE_SALARY)
            );

            List<TreasureTransactionEntity> otherList = list(Wrappers.<TreasureTransactionEntity>lambdaQuery()
                    .eq(TreasureTransactionEntity::getCaseId, caseId)
                    .eq(TreasureTransactionEntity::getStatementAttributes, TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE)
            );

            Set<String> updateIdList = new HashSet<>();
            for (TreasureTransactionEntity other : otherList) {
                for (TreasureTransactionEntity salary : salaryList) {
//                匹配规则，名称和交易对方名称均相等
                    if (ObjectUtil.equals(other.getName(), salary.getName())
                            && ObjectUtil.equals(other.getTradingCounterpartyName(), salary.getTradingCounterpartyName())
                    ) {
                        updateIdList.add(other.getId());
                        break;
                    }
                }
            }
            log.info("数量 salaryList={}，otherList={}，updateIdList={}", salaryList.size(), otherList.size(), updateIdList.size());
            //判断updateIdList是否为空，为空则返回false
            if (updateIdList.isEmpty()) {
                return false;
            }
            boolean isUpdate = update(new TreasureTransactionEntity() {{
                setStatementAttributes(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY);
            }}, Wrappers.<TreasureTransactionEntity>lambdaQuery().in(TreasureTransactionEntity::getId, updateIdList));
            return isUpdate;
        } catch (Exception e) {
            log.error("handleOtherDataToSalaryData error: {}", e.getMessage());
            return false;
        }
    }

    @Override
    public List<TreasureTransactionEntity> handleOtherDataToSalaryDataByZzh(String caseId, List<TreasureTransactionEntity> infoLists) {
        try {
            List<TreasureTransactionEntity> salaryList = infoLists.stream().filter(transaction ->
                    StrUtil.equals(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY, transaction.getStatementAttributes()) && StrUtil.equals(transaction.getCaseId(), caseId)).collect(Collectors.toList());
            List<TreasureTransactionEntity> otherList = infoLists.stream().filter(transaction ->
                    StrUtil.equals(TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE, transaction.getStatementAttributes()) && StrUtil.equals(transaction.getCaseId(), caseId)).collect(Collectors.toList());
            //将infoList中不等于salaryList和otherList的数据
            List<TreasureTransactionEntity> otherList1 = infoLists.stream().filter(transaction ->
                    !StrUtil.equals(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY, transaction.getStatementAttributes()) && !StrUtil.equals(TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE, transaction.getStatementAttributes()) && StrUtil.equals(transaction.getCaseId(), caseId)
            ).collect(Collectors.toList());
            List<TreasureTransactionEntity> toRemove = new ArrayList<>();
            List<TreasureTransactionEntity> toAdd = new ArrayList<>();
            for (TreasureTransactionEntity other : otherList) {
                for (TreasureTransactionEntity salary : salaryList) {
                    // 匹配规则，名称和交易对方名称均相等
                    if (ObjectUtil.equals(other.getName(), salary.getName())
                            && ObjectUtil.equals(other.getTradingCounterpartyName(), salary.getTradingCounterpartyName())) {
                        toRemove.add(other);
                        TreasureTransactionEntity treasureTransactionEntity = other.setStatementAttributes(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY);
                        toAdd.add(treasureTransactionEntity);
                        break;
                    }
                }
            }
            otherList.removeAll(toRemove);
            otherList.addAll(toAdd);
            otherList1.addAll(salaryList);
            otherList1.addAll(otherList);
//            log.info("数量 salaryList={}，otherList={}，updateIdList={}", salaryList.size(), otherList.size(), updateIdList.size());
            //判断updateIdList是否为空，为空则返回false
//            if (updateIdList.isEmpty()) {
//                return false;
//            }
//
//            boolean isUpdate = update(new TreasureTransactionEntity() {{
//                setStatementAttributes(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY);
//            }}, Wrappers.<TreasureTransactionEntity>lambdaQuery().in(TreasureTransactionEntity::getId, updateIdList));
            return otherList1;
        } catch (Exception e) {
            log.error("handleOtherDataToSalaryData error: {}", e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<TreasureTransactionEntity> selectByHashMixAndHashHf(Long hashMix, Long hashHf, String caseId) {
        //根据hashMix和hashHf查询数据
        return baseMapper.selectByHashMixAndHashHf(hashMix, hashHf, caseId);
    }

    @Override
    public Boolean deleteByFileId(String fileId) {
        //根据fileId删除数据
        return SqlHelper.retBool(baseMapper.deleteByFileId(fileId));
    }

    @Override
    public List<TreasureTransactionEntity> pageQueryCash(TransactionCashVO vo, String shieldWrapper, String cashWrapper, String addressWrapper) {
        return baseMapper.pageQueryCash(vo, shieldWrapper, cashWrapper, addressWrapper);
    }


    @Override
    public ChoiceListVO queryChoiceList(String caseId) {
        QueryWrapper<TreasureTransactionEntity> lwrap = new QueryWrapper<>();
        lwrap.eq("CASE_ID", caseId);
        List<TreasureTransactionEntity> list = baseMapper.selectList(lwrap);

        //先对名称、本方账号、本方卡号去重
        Set<String> uniqueName = new HashSet<>();
        Set<String> uniqueAcc = new HashSet<>();
        Set<String> uniqueCard = new HashSet<>();

        list.forEach(s -> {
            if (s.getName() != null) {
                if (!s.getName().isEmpty()) {
                    uniqueName.add(s.getName());
                }
            }
            if (s.getCurrentCount() != null) {
                if (!s.getCurrentCount().isEmpty()) {
                    uniqueAcc.add(s.getCurrentCount());
                }
            }
            if (s.getCurrentCard() != null) {
                if (!s.getCurrentCard().isEmpty()) {
                    uniqueCard.add(s.getCurrentCard());
                }
            }
        });

        List<ChoiceVO> names = new ArrayList<>();
        List<ChoiceVO> accs = new ArrayList<>();
        List<ChoiceVO> cards = new ArrayList<>();

        uniqueName.forEach(s -> names.add(new ChoiceVO(s, s)));
        uniqueAcc.forEach(s -> accs.add(new ChoiceVO(s, s)));
        uniqueCard.forEach(s -> cards.add(new ChoiceVO(s, s)));

        ChoiceListVO choiceListVO = new ChoiceListVO();
        choiceListVO.setNameOptions(names);
        choiceListVO.setCurrentCountOptions(accs);
        choiceListVO.setCurrentCardOptions(cards);

        return choiceListVO;
    }


    @Override
    public List<TreasureTransactionEntity> selectByFileId(String id) {
        return baseMapper.selectByFileId(id);
    }


    @Override
    public List<TransactionJointVO> getJointResult(TransactionJointVO vo) {
        //找出对应caseId的数据
        QueryRequestVO queryRequestVO = BeanUtil.copyProperties(vo, QueryRequestVO.class);

        String shieldWrapper = "";
        if (vo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        //todo 录入要用与
        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
        List<TreasureTransactionEntity> list = listQueryCustom(null, shieldWrapper, jointWrapper, null);


        Map<String, TransactionJointVO> resMap = new HashMap<>();
        for (TreasureTransactionEntity item : list) {
            String key = item.getName() + "-" + item.getBorrowFlag() + "-" + item.getTradingCounterpartyName();
            if (StrUtil.equals(vo.getGroupByFlag(), "count")) {
                key = key + "-" + item.getCurrentCount() + "-" + item.getTradingCounterpartyCount();
            }
            if (resMap.containsKey(key)) {
                TransactionJointVO transactionJointVO = resMap.get(key);
                Long tradeCount = transactionJointVO.getTradeCount();
                tradeCount++;
                BigDecimal add = transactionJointVO.getTradeSumAmount().add(item.getAmount());
                LocalDateTime tradingTimeSlotStart = transactionJointVO.getTradingTimeSlotStart();
                LocalDateTime tradingTimeSlotEnd = transactionJointVO.getTradingTimeSlotEnd();
                if (ObjectUtil.isNotNull(item.getTradingTime()) && ((ObjectUtil.isNull(tradingTimeSlotStart) || item.getTradingTime().isBefore(tradingTimeSlotStart)))) {
                    transactionJointVO.setTradingTimeSlotStart(item.getTradingTime());

                }
                if (ObjectUtil.isNotNull(item.getTradingTime()) && ((ObjectUtil.isNull(tradingTimeSlotEnd) || item.getTradingTime().isAfter(tradingTimeSlotEnd)))) {
                    transactionJointVO.setTradingTimeSlotEnd(item.getTradingTime());

                }
                transactionJointVO.setTradeCount(tradeCount);
                transactionJointVO.setTradeSumAmount(add);
                resMap.put(key, transactionJointVO);
            } else {
                TransactionJointVO transactionJointVO = new TransactionJointVO();
                transactionJointVO.setName(item.getName());
                transactionJointVO.setBorrowFlag(item.getBorrowFlag());
                transactionJointVO.setTradingCounterpartyName(item.getTradingCounterpartyName());
                if (StrUtil.equals(vo.getGroupByFlag(), "count")) {
                    transactionJointVO.setCurrentCount(item.getCurrentCount());
                    transactionJointVO.setTradingCounterpartyCount(item.getTradingCounterpartyCount());
                }
                transactionJointVO.setTradeCount(1L);

                transactionJointVO.setTradingTimeSlotStart(item.getTradingTime());
                transactionJointVO.setTradingTimeSlotEnd(item.getTradingTime());
                transactionJointVO.setTradeSumAmount(item.getAmount());
                resMap.put(key, transactionJointVO);
            }
        }
        Map<String, List<TransactionJointVO>> resMap1 = new HashMap<>();
        for (TransactionJointVO value : resMap.values()) {
            if (StrUtil.isBlank(value.getTradingCounterpartyName()) || (StrUtil.equals(vo.getGroupByFlag(), "count") && StrUtil.isBlank(value.getTradingCounterpartyCount()))) {
                continue;
            }
            if (resMap1.containsKey(value.getTradingCounterpartyName())) {
                resMap1.get(value.getTradingCounterpartyName()).add(value);
            } else {
                List<TransactionJointVO> transactionJointVOS = new ArrayList<>();
                transactionJointVOS.add(value);
                resMap1.put(value.getTradingCounterpartyName(), transactionJointVOS);
            }

        }
        return resMap1.values().stream()
                .filter(item -> item.size() > 1)
                .flatMap(List::stream)
                .collect(Collectors.toCollection(ArrayList::new));

//        // 构建有向图
//        Map<String, Set<String>> transactionGraph = new HashMap<>();
//        for (TransactionJointVO item : resMap.values()) {
//            String name = item.getName();
//            String counterparty = item.getTradingCounterpartyName();
//            String borrowFlag = item.getBorrowFlag();
//            if (StrUtil.isBlank(name) || StrUtil.isBlank(counterparty)) {
//                continue;
//            }
//            //不能出现A->A
//            if (StrUtil.equals(name, counterparty)) {
//                continue;
//            }
//            if (StrUtil.equals(borrowFlag, "出")) {
//                // A -> B
//                transactionGraph.computeIfAbsent(name, k -> new HashSet<>()).add(counterparty);
//            } else if (StrUtil.equals(borrowFlag, "进")) {
//                // B -> A
//                transactionGraph.computeIfAbsent(counterparty, k -> new HashSet<>()).add(name);
//            }
//        }
//        for (Map.Entry<String, Set<String>> entry : transactionGraph.entrySet()) {
//            System.out.println(entry.getKey() + " -> " + entry.getValue());
//        }
//        //求其关系
//        Set<String> visited2 = new HashSet<>();
//        List<TransactionJointVO> resList = new ArrayList<>();
//        //用resMap.values来处理一层关系 A-B B-C A-C推出B是共同交易
//        //模拟A->B,A->C,B->C;
//        for (Map.Entry<String, Set<String>> entry : transactionGraph.entrySet()) {
//            //A->B,C
//            String node = entry.getKey();
//            Set<String> neighbors = entry.getValue();
//            if (neighbors.size()<=1){
//                continue;
//            }
//            //BC
//            for (String joint : neighbors) {
//                //B
//                if (transactionGraph.containsKey(joint)) {
//                    Set<String> neighborNeighbors = transactionGraph.get(joint);
//                    if (neighborNeighbors.isEmpty()){
//                        continue;
//                    }
//                    Set<String> newNeighbors = new HashSet<>(neighbors);
//                    //求交集
//                    newNeighbors.retainAll(neighborNeighbors);
//                    System.out.println("++++++++++++++++");
//                    System.out.println(newNeighbors);
//                    if (!newNeighbors.isEmpty()) {
//
//                        for (String str : newNeighbors) {
//                            visited2.add(joint + "-" + str + "出");
//                            visited2.add(node + "-" +  str+ "出");
//                        }
//
//                        for (TransactionJointVO value : resMap.values()) {
//                            String borrowFlag = value.getBorrowFlag();
//                            String key1 = value.getName() + "-" + value.getTradingCounterpartyName() + borrowFlag;
//                            if (visited2.contains(key1)){
//                                resList.add(value);
//                            }
//                        }
//                        visited2.clear();
//
//                    }
//                }
//            }
//
//        }


    }

    @Override
    public List<TransactionJointVO> getJointResultGraph(List<TransactionJointVO> result, TransactionJointVO vo) {
        //对result进行过滤
        result = result.stream().filter(item -> StrUtil.isBlank(vo.getTradingCounterpartyName())
                || (StrUtil.isNotBlank(vo.getTradingCounterpartyName()) &&
                StrUtil.isNotBlank(item.getTradingCounterpartyName()) &&
                item.getTradingCounterpartyName().contains(vo.getTradingCounterpartyName()))).toList();
        //对tradeCount进行排序
        if (StrUtil.isNotBlank(vo.getOrderByColumn()) && StrUtil.equals(vo.getOrderByColumn(), "tradeCount")) {
            result = result.stream().sorted(Comparator.comparing(TransactionJointVO::getTradeCount).reversed()).toList();
        } else if (StrUtil.isNotBlank(vo.getOrderByColumn()) && StrUtil.equals(vo.getOrderByColumn(), "tradeSumAmount")) {
            result = result.stream().sorted(Comparator.comparing(TransactionJointVO::getTradeSumAmount).reversed()).toList();
        }
        Map<String, List<TransactionJointVO>> groupedByTradingCounterpartyName = result
                .stream()
                .collect(Collectors.groupingBy(TransactionJointVO::getTradingCounterpartyName, LinkedHashMap::new, Collectors.toList()));

//        //判断size
//        List<TransactionJointVO> ans = new ArrayList<>();
//        int size=Math.min(vo.getSize(), groupedByTradingCounterpartyName.size());
//        for(int i=0;i<size;i++){
//            //获取第i个的value
//            List<TransactionJointVO> transactionJointVOS = groupedByTradingCounterpartyName.values().stream().skip(i).findFirst().orElse(new ArrayList<>());
//            ans.addAll(transactionJointVOS);
//        }
        List<TransactionJointVO> ans = new ArrayList<>();
        //获取groupedByTradingCounterpartyName的全部数据
        for (Map.Entry<String, List<TransactionJointVO>> entry : groupedByTradingCounterpartyName.entrySet()) {
            //获取第i个的value
            List<TransactionJointVO> transactionJointVOS = entry.getValue();
            ans.addAll(transactionJointVOS);
        }
        return ans;
    }


    /**
     * 过滤共同交易结果
     *
     * @param result
     * @param vo
     * @return
     */
    @Override
    public List<TransactionJointVO> filterJointResult(List<TransactionJointVO> result, TransactionJointVO vo) {
        List<String> nameList = new ArrayList<>();
        // 对result进行过滤
        if (StrUtil.isNotBlank(vo.getName())) {
            // 如果包含逗号，则分割
            if (vo.getName().contains(",")) {
                nameList = StrUtil.split(vo.getName(), ",");
            } else {
                // 否则直接添加
                nameList.add(vo.getName());
            }
        }
        if (!nameList.isEmpty()) {
            List<String> finalNameList = nameList;
            result = result.stream().filter(item -> finalNameList.stream().anyMatch(name -> item.getName().contains(name))).toList();
        }
        result = result.stream()
                .filter(item -> StrUtil.isBlank(vo.getTradingCounterpartyName())
                        || (StrUtil.isNotBlank(vo.getTradingCounterpartyName()) && item.getTradingCounterpartyName().contains(vo.getTradingCounterpartyName())))
                .filter(item -> !item.getTradingCounterpartyName().contains("银行"))
                .filter(item -> vo.getTradeSumAmount().equals(BigDecimal.ZERO) || item.getTradeSumAmount().compareTo(vo.getTradeSumAmount()) >= 0)
                .filter(item -> vo.getTradeCount().equals(0L) || item.getTradeCount().compareTo(vo.getTradeCount()) >= 0)
                .filter(item -> StrUtil.isBlank(vo.getBorrowFlag()) || item.getBorrowFlag().equals(vo.getBorrowFlag())).toList();

        //过滤交易时间
        if (ObjectUtil.isNotNull(vo.getParams().get("beginTime")) && ObjectUtil.isNotNull(vo.getParams().get("endTime"))) {

            LocalDateTime beginTime = DateUtil.parse(vo.getParams().get("beginTime").toString()).toLocalDateTime();
            LocalDateTime endTime = DateUtil.parse(vo.getParams().get("endTime").toString()).toLocalDateTime();
            result = result.stream().filter(item -> {
                if (ObjectUtil.isNotNull(item.getTradingTimeSlotStart()) && ObjectUtil.isNotNull(item.getTradingTimeSlotEnd())) {
                    return item.getTradingTimeSlotStart().isAfter(beginTime) && item.getTradingTimeSlotEnd().isBefore(endTime);
                } else {
                    return false;
                }
            }).toList();
        }
        //如果是账号类型
        if (StrUtil.equals(vo.getGroupByFlag(), "count")) {
            List<String> accountList = new ArrayList<>();
            // 对result进行过滤
            if (StrUtil.isNotBlank(vo.getCurrentCount())) {
                // 如果包含逗号，则分割
                if (vo.getCurrentCount().contains(",")) {
                    accountList = StrUtil.split(vo.getCurrentCount(), ",");
                } else {
                    // 否则直接添加
                    accountList.add(vo.getCurrentCount());
                }
            }
            if (!accountList.isEmpty()) {
                List<String> finalAccountList = accountList;
                result = result.stream().filter(item -> finalAccountList.stream().anyMatch(account -> item.getCurrentCount().contains(account))).toList();
            }
            result = result.stream()
                    .filter(item -> StrUtil.isBlank(vo.getTradingCounterpartyCount())
                            || (StrUtil.isNotBlank(vo.getTradingCounterpartyCount()) && item.getTradingCounterpartyCount().contains(vo.getTradingCounterpartyCount())))
                    .toList();
        }
        return result;


    }

    @Override
    public List<TreasureTransactionEntity> getFileNameAndSheetNameByCaseId(String caseId) {
        return baseMapper.getFileNameAndSheetNameByCaseId(caseId);
    }
}
