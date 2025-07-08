package cn.szhg.tduck.treasure.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.echart.EchartOption;
import cn.szhg.tduck.common.echart.EchartSeries;
import cn.szhg.tduck.common.echart.EchartSeriesData;
import cn.szhg.tduck.common.exception.BusinessException;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.dto.CardDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import cn.szhg.tduck.treasure.mapper.TreasureTransactionMapper;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.service.mange.TreasureRelationService;
import cn.szhg.tduck.treasure.service.rule.impl.TreasureRuleFilterServiceImpl;
import cn.szhg.tduck.treasure.util.QueryConditionUtils;
import cn.szhg.tduck.treasure.vo.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.Collator;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    private final TreasureRelationService treasureRelationService;


    private final QueryConditionUtils conditionUtils;

    private final CaffeineUtils caffeineUtils;


    /***
     * 分页查询数据宝典-对象
     * @param request       请求参数
     * @return 分页查询结果
     */
    @Override
    public Page<TreasureTransactionEntity> pageQueryCustom(QueryRequestVO request) {
        Page<TreasureTransactionEntity> page = new Page<>(request.getCurrent(), request.getSize());
        PageUtils.setPageOrderByParams(page, request.getParams());
        // 获取全局规则(自定义过滤规则)
        String wrapper = getQueryWrapper(request);
        // 共享全局过滤规则
        if(StrUtil.isNotBlank(wrapper)){
            caffeineUtils.put(CacheConstants.GLOBAL_CONDITIONS + request.getCaseId(), wrapper);
        }
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TreasureTransactionEntity> treasureTransactionEntities = baseMapper.pageQueryCustom(page, wrapper, shieldWrapper, request);
        page.setRecords(treasureTransactionEntities);
        return page;
    }

//    /***
//     * 列表查询数据宝典-对象
//     * @param request       请求参数
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TreasureTransactionEntity> listQueryCustom(QueryRequestVO request) {
//        String wrapper = getQueryWrapper(request);
//        String shieldWrapper = "";
//        if (request.getEnableShield()) {
//            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
//        }
//        return baseMapper.pageQueryCustom(wrapper, shieldWrapper, null, request);
//    }

    /**
     * 查询交易关系*
     *
     * @param request       请求参数
     * @return 关系结果
     */
    @Override
    public List<TransactionRelationGraphVO> selectGraphRelation(QueryRequestVO request) {
        String wrapper = getQueryWrapper(request);
//        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + request.getCaseId()))) {
//            caffeineUtils.put(CacheConstants.GLOBAL_CONDITIONS + request.getCaseId(), wrapper);
//        }
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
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
        // 获取全局规则
        String globalWrapper = "";
        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + entity.getCaseId()))){
            globalWrapper = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS+ entity.getCaseId());
        }
        switch (QueryMethodEnum.getMethodByCode(financeType)) {
//            含有理财
            case INCLUDE:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, null, null,globalWrapper);
                break;
//            并有理财
            case EQ:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceBothSummary(entity, shieldWrapper, yesWrapper, noWrapper,globalWrapper);
                break;
//            只有理财
            case FULL_EQ:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, yesWrapper, null,globalWrapper);
                break;
//            没有理财
            case NOT_INCLUDE:
                queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, null, noWrapper,globalWrapper);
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
            List<BigDecimal> yDataList = new ArrayList<>(xyDataMap.values());
            echartSeries.setData(yDataList);
            series.add(echartSeries);
            if (xData.isEmpty()) {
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
        // 获取全局规则
        String globalWrapper = "";
        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + entity.getCaseId()))){
            globalWrapper = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS+entity.getCaseId());
        }
        System.out.println("globalWrapper");
        System.out.println(globalWrapper);

        if (BooleanUtil.isTrue(entity.getEnableIncome())) {
            queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummaryPieChartWithIncome(entity, shieldWrapper, yesWrapper, noWrapper,globalWrapper);
        } else {
            queryResult = baseMapper.selectQueryRevenueExpenseWithFinanceSummaryPieChart(entity, shieldWrapper, null, null,globalWrapper);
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

//    /**
//     * 列表查询-查询收入支出(理财)数据*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    有理财规则
//     * @param noWrapper     无理财规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TreasureTransactionEntity> listQueryRevenueExpenseWithFinanceSummary(TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return baseMapper.pageQueryRevenueExpenseWithFinanceSummary(entity, shieldWrapper, yesWrapper, noWrapper);
//    }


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

//    /**
//     * 列表查询-查询收入支出(现金)数据*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    有现金规则
//     * @param noWrapper     无现金规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TreasureTransactionEntity> listQueryRevenueExpenseWithCashSummary(TreasureTransactionEntity entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return baseMapper.pageQueryRevenueExpenseWithCashSummary(entity, shieldWrapper, yesWrapper, noWrapper);
//    }




//    /**
//     * 现金存取-列表查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    现金规则+可能交易网点地址规则
//     * @param noWrapper     无现金规则
//     * @return 列表查询结果
//     */
//    @Override
//    public List<TransactionCashVO> listQueryCashStoreAndPaySummary(TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return baseMapper.listQueryCashStoreAndPaySummary(entity, shieldWrapper, yesWrapper, noWrapper);
//    }



//    /**
//     * 现金存取-更多详情对话框-列表查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    现金规则+可能交易网点地址规则
//     * @param noWrapper     无现金规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TreasureTransactionEntity> listQueryCashStoreAndPayMore(TransactionCashVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return baseMapper.pageQueryCashStoreAndPayMore(entity, shieldWrapper, yesWrapper, noWrapper);
//    }



//    /**
//     * 共同交易-列表查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TransactionJointVO> listQueryJointTransactionSummary(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return baseMapper.pageQueryJointTransactionSummary(entity, shieldWrapper, yesWrapper, noWrapper);
//    }

//    /**
//     * 共同交易-关系图谱（没有账号信息）
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TransactionJointVO> listQueryJointTransactionGraph(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return List.of();
//    }


//    /**
//     * 共同交易-更多详情对话框-分页查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    共同交易规则规则
//     * @param noWrapper     无规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TreasureTransactionEntity> listQueryJointTransactionMore(TransactionJointVO entity, String shieldWrapper, String yesWrapper, String noWrapper) {
//        return baseMapper.pageQueryJointTransactionMore(entity, shieldWrapper, yesWrapper, noWrapper);
//    }

    /**
     * 重点消费-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    @Override
    public Page<TransactionLargeScaleConsumptionVO> pageQueryLargeScaleConsumptionSummary(Page<TransactionLargeScaleConsumptionVO> page,
                                                                                          TransactionLargeScaleConsumptionVO vo) {

        // 获取全局规则
        String globalWrapper = "";
        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + vo.getCaseId()))){
            globalWrapper = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS+ vo.getCaseId());
        }

        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        // 查询数据
        PageUtils.setPageOrderByParams(page, vo.getParams());
        String largeScaleConsumptionWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LARGE_SCALE_CONSUMPTION, true);


        String resourceWrapper;
        if (ObjectUtil.equals(vo.getResourceType(), TreasureFilterTypeEnum.CASH.getCode())) {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
            if (StrUtil.isBlank(resourceWrapper)) {
                return null;
            }
            return baseMapper.pageQueryLargeScaleConsumptionSummary(page, vo, null, largeScaleConsumptionWrapper, resourceWrapper,globalWrapper);
        } else {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.OTHER_TRANSFER, false);
            Page<TransactionLargeScaleConsumptionVO> transactionLargeScaleConsumptionVOPage = baseMapper.pageQueryLargeScaleConsumptionSummary(page, vo, null, largeScaleConsumptionWrapper, resourceWrapper,globalWrapper);
            List<TransactionLargeScaleConsumptionVO> transactionLargeScaleConsumptionVOS = transactionLargeScaleConsumptionVOPage.getRecords();
            //对List集合按照指定的规则进行过滤
            List<String> noPeopleName = new ArrayList<>();
            noPeopleName.add("微信");
            noPeopleName.add("支付宝");
            noPeopleName.add("支付");
            noPeopleName.add("银行");
            List<TransactionLargeScaleConsumptionVO> res = transactionLargeScaleConsumptionVOS.stream()
                    .filter(i -> i.getTradingCounterpartyName().length() < 5)
                    .filter(i -> !noPeopleName.contains(i.getTradingCounterpartyName()))
                    .toList();
            transactionLargeScaleConsumptionVOPage.setRecords(res);
            transactionLargeScaleConsumptionVOPage.setTotal(transactionLargeScaleConsumptionVOPage.getTotal());
            return transactionLargeScaleConsumptionVOPage;

        }
    }

    @Override
    public void exportLargeScaleConsumptionSummary(TransactionLargeScaleConsumptionVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        // 获取全局规则
        String globalWrapper = "";
        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + vo.getCaseId()))){
            globalWrapper = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS+ vo.getCaseId());
        }

        String largeScaleConsumptionWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LARGE_SCALE_CONSUMPTION, true);
        String resourceWrapper;
        if (ObjectUtil.equals(vo.getResourceType(), TreasureFilterTypeEnum.CASH.getCode())) {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        } else {
            resourceWrapper = TreasureConstants.TRANSFER_OTHER + treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.OTHER_TRANSFER, false);
        }
        Page<TransactionLargeScaleConsumptionVO> page = baseMapper.pageQueryLargeScaleConsumptionSummary(null,vo, null, largeScaleConsumptionWrapper, resourceWrapper,globalWrapper);
        ExcelUtils.exportExcel(page.getRecords(), "银行流水交易信息数据-重点消费（大额消费）-资金来源为现金存入", TransactionLargeScaleConsumptionVO.class);
    }

//    /**
//     * 重点消费-列表查询*
//     *
//     * @param entity        查询参数
//     * @param shieldWrapper 屏蔽规则
//     * @param yesWrapper    重点消费规则（大额消费规则）
//     * @param noWrapper     现金规则|他人转账规则
//     * @return 分页查询结果
//     */
//    @Override
//    public List<TransactionLargeScaleConsumptionVO> listQueryLargeScaleConsumptionSummary(TransactionLargeScaleConsumptionVO entity, String shieldWrapper,
//                                                                                          String yesWrapper, String noWrapper) {
//        return baseMapper.pageQueryLargeScaleConsumptionSummary(entity, shieldWrapper, yesWrapper, noWrapper);
//    }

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

//    /**
//     * 获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    @Override
//    public Set<Long> selectHashMixValueList(String caseId) {
//        return baseMapper.selectHashMixValueList(caseId);
//    }

//    /**
//     * 获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    @Override
//    public Set<Long> selectHashHfValueList(String caseId) {
//        return baseMapper.selectHashHfValueList(caseId);
//    }


//    /**
//     * 获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    @Override
//    public Set<Long> selectHashMixValueListByFileIdAndCreateTime(String caseId, String fileId, String createTime) {
//        return baseMapper.selectHashMixValueListByFileIdAndCreateTime(caseId, fileId, createTime);
//    }

//    /**
//     * 获取已有的哈希列表*
//     *
//     * @param caseId 专案id
//     * @return 哈希列表
//     */
//    @Override
//    public Set<Long> selectHashHfValueListByFileIdAndCreateTime(String caseId, String fileId, String createTime) {
//        return baseMapper.selectHashHfValueListByFileIdAndCreateTime(caseId, fileId, createTime);
//    }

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

//    /**
//     * 处理数据，把其中的流水属性【其它】根据条件转为【工资】*
//     *
//     * @param caseId 专案id
//     * @return 是否处理成功
//     */
//    @Override
//    public boolean handleOtherDataToSalaryData(String caseId) {
//        try {
//            List<TreasureTransactionEntity> salaryList = list(Wrappers.<TreasureTransactionEntity>lambdaQuery()
//                    .eq(TreasureTransactionEntity::getCaseId, caseId)
//                    .eq(TreasureTransactionEntity::getStatementAttributes, TreasureConstants.STATEMENT_ATTRIBUTE_SALARY)
//            );
//
//            List<TreasureTransactionEntity> otherList = list(Wrappers.<TreasureTransactionEntity>lambdaQuery()
//                    .eq(TreasureTransactionEntity::getCaseId, caseId)
//                    .eq(TreasureTransactionEntity::getStatementAttributes, TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE)
//            );
//
//            Set<String> updateIdList = new HashSet<>();
//            for (TreasureTransactionEntity other : otherList) {
//                for (TreasureTransactionEntity salary : salaryList) {
////                匹配规则，名称和交易对方名称均相等
//                    if (ObjectUtil.equals(other.getName(), salary.getName())
//                            && ObjectUtil.equals(other.getTradingCounterpartyName(), salary.getTradingCounterpartyName())
//                    ) {
//                        updateIdList.add(other.getId());
//                        break;
//                    }
//                }
//            }
//            log.info("数量 salaryList={}，otherList={}，updateIdList={}", salaryList.size(), otherList.size(), updateIdList.size());
//            //判断updateIdList是否为空，为空则返回false
//            if (updateIdList.isEmpty()) {
//                return false;
//            }
//            boolean isUpdate = update(new TreasureTransactionEntity() {{
//                setStatementAttributes(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY);
//            }}, Wrappers.<TreasureTransactionEntity>lambdaQuery().in(TreasureTransactionEntity::getId, updateIdList));
//            return isUpdate;
//        } catch (Exception e) {
//            log.error("handleOtherDataToSalaryData error: {}", e.getMessage());
//            return false;
//        }
//    }

//    @Override
//    public List<TreasureTransactionEntity> handleOtherDataToSalaryDataByZzh(String caseId, List<TreasureTransactionEntity> infoLists) {
//        try {
//            List<TreasureTransactionEntity> salaryList = infoLists.stream().filter(transaction ->
//                    StrUtil.equals(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY, transaction.getStatementAttributes()) && StrUtil.equals(transaction.getCaseId(), caseId)).toList();
//            List<TreasureTransactionEntity> otherList = infoLists.stream().filter(transaction ->
//                    StrUtil.equals(TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE, transaction.getStatementAttributes()) && StrUtil.equals(transaction.getCaseId(), caseId)).toList();
//            //将infoList中不等于salaryList和otherList的数据
//            List<TreasureTransactionEntity> otherList1 = infoLists.stream().filter(transaction ->
//                    !StrUtil.equals(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY, transaction.getStatementAttributes()) && !StrUtil.equals(TreasureConstants.DEFAULT_STATEMENT_ATTRIBUTE, transaction.getStatementAttributes()) && StrUtil.equals(transaction.getCaseId(), caseId)
//            ).toList();
//            List<TreasureTransactionEntity> toRemove = new ArrayList<>();
//            List<TreasureTransactionEntity> toAdd = new ArrayList<>();
//            for (TreasureTransactionEntity other : otherList) {
//                for (TreasureTransactionEntity salary : salaryList) {
//                    // 匹配规则，名称和交易对方名称均相等
//                    if (ObjectUtil.equals(other.getName(), salary.getName())
//                            && ObjectUtil.equals(other.getTradingCounterpartyName(), salary.getTradingCounterpartyName())) {
//                        toRemove.add(other);
//                        TreasureTransactionEntity treasureTransactionEntity = other.setStatementAttributes(TreasureConstants.STATEMENT_ATTRIBUTE_SALARY);
//                        toAdd.add(treasureTransactionEntity);
//                        break;
//                    }
//                }
//            }
//            otherList.removeAll(toRemove);
//            otherList.addAll(toAdd);
//            otherList1.addAll(salaryList);
//            otherList1.addAll(otherList);
//            return otherList1;
//        } catch (Exception e) {
//            log.error("handleOtherDataToSalaryData error: {}", e.getMessage());
//            e.printStackTrace();
//            return null;
//        }
//    }

//    @Override
//    public List<TreasureTransactionEntity> selectByHashMixAndHashHf(Long hashMix, Long hashHf, String caseId) {
//        //根据hashMix和hashHf查询数据
//        return baseMapper.selectByHashMixAndHashHf(hashMix, hashHf, caseId);
//    }

    @Override
    public Boolean deleteByFileId(String fileId) {
        //根据fileId删除数据
        return SqlHelper.retBool(baseMapper.deleteByFileId(fileId));
    }



    @Override
    public ChoiceListVO queryChoiceList(String caseId) {
        LambdaQueryWrapper<TreasureTransactionEntity> lambdaQueryWrapper =
                Wrappers.lambdaQuery(TreasureTransactionEntity.class).eq(TreasureTransactionEntity::getCaseId, caseId);

        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + caseId))){
            String globalShield = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS + caseId);
            System.out.println(globalShield);
            if (globalShield != null && !globalShield.trim().isEmpty()) {
                lambdaQueryWrapper.apply(globalShield);
            }
        }
        List<TreasureTransactionEntity> list = baseMapper.selectList(lambdaQueryWrapper);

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





//    @Override
//    public List<TransactionJointVO> getJointResultGraph(List<TransactionJointVO> result, TransactionJointVO vo) {
//        //对result进行过滤
//        result = result.stream().filter(item -> StrUtil.isBlank(vo.getTradingCounterpartyName())
//                || (StrUtil.isNotBlank(vo.getTradingCounterpartyName()) &&
//                StrUtil.isNotBlank(item.getTradingCounterpartyName()) &&
//                item.getTradingCounterpartyName().contains(vo.getTradingCounterpartyName()))).toList();
//        //对tradeCount进行排序
//        if (StrUtil.isNotBlank(vo.getOrderByColumn()) && StrUtil.equals(vo.getOrderByColumn(), "tradeCount")) {
//            result = result.stream().sorted(Comparator.comparing(TransactionJointVO::getTradeCount).reversed()).toList();
//        } else if (StrUtil.isNotBlank(vo.getOrderByColumn()) && StrUtil.equals(vo.getOrderByColumn(), "tradeSumAmount")) {
//            result = result.stream().sorted(Comparator.comparing(TransactionJointVO::getTradeSumAmount).reversed()).toList();
//        }
//        Map<String, List<TransactionJointVO>> groupedByTradingCounterpartyName = result
//                .stream()
//                .collect(Collectors.groupingBy(TransactionJointVO::getTradingCounterpartyName, LinkedHashMap::new, Collectors.toList()));
//
////        //判断size
////        List<TransactionJointVO> ans = new ArrayList<>();
////        int size=Math.min(vo.getSize(), groupedByTradingCounterpartyName.size());
////        for(int i=0;i<size;i++){
////            //获取第i个的value
////            List<TransactionJointVO> transactionJointVOS = groupedByTradingCounterpartyName.values().stream().skip(i).findFirst().orElse(new ArrayList<>());
////            ans.addAll(transactionJointVOS);
////        }
//        List<TransactionJointVO> ans = new ArrayList<>();
//        //获取groupedByTradingCounterpartyName的全部数据
//        for (Map.Entry<String, List<TransactionJointVO>> entry : groupedByTradingCounterpartyName.entrySet()) {
//            //获取第i个的value
//            List<TransactionJointVO> transactionJointVOS = entry.getValue();
//            ans.addAll(transactionJointVOS);
//        }
//        return ans;
//    }


//    /**
//     * 过滤共同交易结果
//     *
//     * @param result
//     * @param vo
//     * @return
//     */
//    @Override
//    public List<TransactionJointVO> filterJointResult(List<TransactionJointVO> result, TransactionJointVO vo) {
//        List<String> nameList = new ArrayList<>();
//        // 对result进行过滤
//        if (StrUtil.isNotBlank(vo.getName())) {
//            // 如果包含逗号，则分割
//            if (vo.getName().contains(",")) {
//                nameList = StrUtil.split(vo.getName(), ",");
//            } else {
//                // 否则直接添加
//                nameList.add(vo.getName());
//            }
//        }
//        if (!nameList.isEmpty()) {
//            List<String> finalNameList = nameList;
//            result = result.stream().filter(item -> finalNameList.stream().anyMatch(name -> item.getName().contains(name))).toList();
//        }
//        result = result.stream()
//                .filter(item -> StrUtil.isBlank(vo.getTradingCounterpartyName())
//                        || (StrUtil.isNotBlank(vo.getTradingCounterpartyName()) && item.getTradingCounterpartyName().contains(vo.getTradingCounterpartyName())))
//                .filter(item -> !item.getTradingCounterpartyName().contains("银行"))
//                .filter(item -> vo.getTradeSumAmount().equals(BigDecimal.ZERO) || item.getTradeSumAmount().compareTo(vo.getTradeSumAmount()) >= 0)
//                .filter(item -> vo.getTradeCount().equals(0L) || item.getTradeCount().compareTo(vo.getTradeCount()) >= 0)
//                .filter(item -> StrUtil.isBlank(vo.getBorrowFlag()) || item.getBorrowFlag().equals(vo.getBorrowFlag())).toList();
//
//        //过滤交易时间
//        if (ObjectUtil.isNotNull(vo.getParams().get("beginTime")) && ObjectUtil.isNotNull(vo.getParams().get("endTime"))) {
//
//            LocalDateTime beginTime = DateUtil.parse(vo.getParams().get("beginTime").toString()).toLocalDateTime();
//            LocalDateTime endTime = DateUtil.parse(vo.getParams().get("endTime").toString()).toLocalDateTime();
//            result = result.stream().filter(item -> {
//                if (ObjectUtil.isNotNull(item.getTradingTimeSlotStart()) && ObjectUtil.isNotNull(item.getTradingTimeSlotEnd())) {
//                    return item.getTradingTimeSlotStart().isAfter(beginTime) && item.getTradingTimeSlotEnd().isBefore(endTime);
//                } else {
//                    return false;
//                }
//            }).toList();
//        }
//        //如果是账号类型
//        if (StrUtil.equals(vo.getGroupByFlag(), "count")) {
//            List<String> accountList = new ArrayList<>();
//            // 对result进行过滤
//            if (StrUtil.isNotBlank(vo.getCurrentCount())) {
//                // 如果包含逗号，则分割
//                if (vo.getCurrentCount().contains(",")) {
//                    accountList = StrUtil.split(vo.getCurrentCount(), ",");
//                } else {
//                    // 否则直接添加
//                    accountList.add(vo.getCurrentCount());
//                }
//            }
//            if (!accountList.isEmpty()) {
//                List<String> finalAccountList = accountList;
//                result = result.stream().filter(item -> finalAccountList.stream().anyMatch(account -> item.getCurrentCount().contains(account))).toList();
//            }
//            result = result.stream()
//                    .filter(item -> StrUtil.isBlank(vo.getTradingCounterpartyCount())
//                            || (StrUtil.isNotBlank(vo.getTradingCounterpartyCount()) && item.getTradingCounterpartyCount().contains(vo.getTradingCounterpartyCount())))
//                    .toList();
//        }
//        return result;
//
//
//    }



    /**
     * 根据QueryRequestVO 请求获取查询条件wrapper
     *
     * @param request 请求
     * @return 查询条件wrapper
     */
    private String getQueryWrapper(QueryRequestVO request) {
        StringBuffer whereBufferParams = new StringBuffer();
        Map<String, Object> fields = conditionUtils.getFiledListInfo(new TreasureTransactionEntity());
        conditionUtils.buildQueryStatement("treasure_transaction", fields, request.getConditionList(), whereBufferParams);
        return whereBufferParams.toString();
    }



    /*----------------------------------------------------共同交易------------------------------------------------------------------------*/

        /**
     * 共同交易-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    @Override
    @SuppressWarnings("unchecked")
    public JointPageVo<TransactionJointVO> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO vo) {
        if (ObjectUtil.isEmpty(vo)){
            return null;
        }
        List<TransactionJointVO> jointTransactionVoList = (List<TransactionJointVO>) caffeineUtils.get(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + vo.getCaseId());
        if(ObjectUtil.isEmpty(jointTransactionVoList)){
            jointTransactionVoList = getTransactionJointVOS(vo);
            // 5.将结果存储到缓存中
            caffeineUtils.put(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + vo.getCaseId(), jointTransactionVoList);
        }

        if(ObjectUtil.isNotEmpty(jointTransactionVoList)){
//            jointTransactionVoList = jointTransactionVoList.parallelStream().filter(item -> StrUtil.equals(item.getName(),item.getTradingCounterpartyName())).toList();
//            jointTransactionVoList = jointTransactionVoList.parallelStream().filter(item -> StrUtil.equals(item.getName(),item.getTradingCounterpartyName())).toList();
            if (ObjectUtil.isNotEmpty(vo.getName())) {
                jointTransactionVoList = jointTransactionVoList.parallelStream().filter(item -> !(StrUtil.equals(item.getName(), vo.getTradingCounterpartyName())|| StrUtil.equals(item.getName2(), vo.getTradingCounterpartyName()))).toList();
            }
            if (ObjectUtil.isNotEmpty(vo.getTradingCounterpartyName())) {
                jointTransactionVoList = jointTransactionVoList.parallelStream().filter(item -> !StrUtil.equals(item.getTradingCounterpartyName(),vo.getTradingCounterpartyName())).toList();
            }
            if (ObjectUtil.isNotEmpty(vo.getTradeCount())) {
                jointTransactionVoList = jointTransactionVoList.parallelStream().filter(item -> item.getTradeCount().compareTo(vo.getTradeCount()) >= 0).toList();

            }
            if (ObjectUtil.isNotEmpty(vo.getTradeSumAmount())) {
                jointTransactionVoList = jointTransactionVoList.parallelStream().filter(item -> item.getTradeSumAmount().compareTo(vo.getTradeSumAmount()) >= 0).toList();

            }
            if (ObjectUtil.isNotNull(vo.getTradingTimeSlotStart()) || ObjectUtil.isNotNull(vo.getTradingTimeSlotEnd())) {
                jointTransactionVoList = jointTransactionVoList.parallelStream()
                        .filter(transactionCashVO -> {
                            LocalDateTime tradeTime1 = vo.getTradingTimeSlotStart();
                            LocalDateTime tradeTime2 = vo.getTradingTimeSlotEnd();
                            if (tradeTime1 == null || tradeTime2 == null) return false;

                            boolean afterStart = true;
                            boolean beforeEnd = true;

                            // 如果 vo 有开始时间，则交易时间必须大于等于该时间
                            if (ObjectUtil.isNotNull(vo.getTradingTimeSlotStart())) {
                                afterStart = !tradeTime2.isBefore(vo.getTradingTimeSlotStart());
                            }

                            // 如果 vo 有结束时间，则交易时间必须小于等于该时间
                            if (ObjectUtil.isNotNull(vo.getTradingTimeSlotEnd())) {
                                beforeEnd = !tradeTime1.isAfter(vo.getTradingTimeSlotEnd());
                            }

                            return afterStart && beforeEnd;
                        })
                        .collect(Collectors.toList());
            }
        }


//        //对result进行过滤
//        result = this.filterJointResult(result, vo);
//
        JointPageVo<TransactionJointVO> transactionJointVOJointPageVo = null;
        if(ObjectUtil.isNotEmpty(page)){
            PageUtils.setPageOrderByParams(page, vo.getParams());
            page.setRecords(jointTransactionVoList);
            //防止越界问题
            if (page.getCurrent() <= 0) {
                page.setCurrent(1);
            }
            int total = jointTransactionVoList.size();
            long startIndex = (page.getCurrent() - 1) * page.getSize();
            if (startIndex >= total) {
                return null;
            }
            jointTransactionVoList = jointTransactionVoList.stream().skip(startIndex).limit(page.getSize()).toList();
            transactionJointVOJointPageVo = new JointPageVo<>(jointTransactionVoList, total, page.getSize(), page.getCurrent(), page.getPages());

        }else {
            transactionJointVOJointPageVo = new JointPageVo<>(jointTransactionVoList, 0, 0L, 0L, 0L);
        }
        return transactionJointVOJointPageVo;
    }

    @NotNull
    private List<TransactionJointVO> getTransactionJointVOS(TransactionJointVO vo) {
        List<TransactionJointVO> jointTransactionVoList;
        // 1. 获取屏蔽规则 & 查询交易数据
        String shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        String globalWrapper = null;
        List<TreasureTransactionEntity> treasureTransactionEntities = baseMapper.queryPublicGroupName(null, vo, globalWrapper, shieldWrapper,Boolean.FALSE);
        // 2. 按 groupName 分组
        Map<String, List<TreasureTransactionEntity>> groupMap = treasureTransactionEntities.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getGroupName));

        // 3. 构建反向索引：Map<Counterparty, Set<groupName>>
        Map<String, Set<String>> counterpartyToGroups = new HashMap<>();
        for (var entry : groupMap.entrySet()) {
            String groupName = entry.getKey();
            Set<String> counterparties = entry.getValue().stream()
                    .map(TreasureTransactionEntity::getTradingCounterpartyName)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());

            for (String cp : counterparties) {
                counterpartyToGroups.computeIfAbsent(cp, k -> new HashSet<>()).add(groupName);
            }
        }

        // 4. 收集结果容器
        jointTransactionVoList = new ArrayList<>();

        // 5. 遍历每个 counterparty，对其关联的 groups 进行两两组合
        for (Map.Entry<String, Set<String>> entry : counterpartyToGroups.entrySet()) {
            String counterparty = entry.getKey();
            Set<String> groups = entry.getValue();

            if (groups.size() < 2) continue; // 只有一个 group 不构成关系

            List<String> groupList = new ArrayList<>(groups);

            // 两两组合（i < j）
            for (int i = 0; i < groupList.size(); i++) {
                for (int j = i + 1; j < groupList.size(); j++) {
                    String groupA = groupList.get(i);
                    String groupB = groupList.get(j);

                    // 获取两个 group 的 name（只需取第一个）
                    String name1 = groupMap.get(groupA).getFirst().getName();
                    String name2 = groupMap.get(groupB).getFirst().getName();

                    // 合并交易记录，统计金额、次数、时间等
                    List<TreasureTransactionEntity> filteredA = groupMap.get(groupA).stream()
                            .filter(t -> counterparty.equals(t.getTradingCounterpartyName()))
                            .toList();

                    List<TreasureTransactionEntity> filteredB = groupMap.get(groupB).stream()
                            .filter(t -> counterparty.equals(t.getTradingCounterpartyName()))
                            .toList();

                    int totalCount = filteredA.size() + filteredB.size();
                    BigDecimal totalAmount = BigDecimal.ZERO;
                    LocalDateTime earliest = null;
                    LocalDateTime latest = null;

                    for (TreasureTransactionEntity t : Stream.concat(filteredA.stream(), filteredB.stream()).toList()) {
                        totalAmount = totalAmount.add(Optional.ofNullable(t.getAmount()).orElse(BigDecimal.ZERO));
                        LocalDateTime tradeTime = t.getTradingTime();
                        if (tradeTime != null) {
                            if (earliest == null || tradeTime.isBefore(earliest)) earliest = tradeTime;
                            if (latest == null || tradeTime.isAfter(latest)) latest = tradeTime;
                        }
                    }

                    TransactionJointVO dto = new TransactionJointVO();
                    dto.setName(name1);
                    dto.setName2(name2);
                    dto.setTradingCounterpartyName(counterparty);
                    dto.setTradeCount((long) totalCount);
                    dto.setTradeSumAmount(totalAmount);
                    dto.setTradingTimeSlotStart(earliest);
                    dto.setTradingTimeSlotEnd(latest);
                    dto.buildGroupName();
                    jointTransactionVoList.add(dto);
                }
            }
        }
        return jointTransactionVoList;
    }


    /**
     * 共同交易-更多详情对话框-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    @Override
    public Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, TransactionJointVO vo) {
        PageUtils.setPageOrderByParams(page, vo.getParams());
        String shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        String globalWrapper = "";
        List<TreasureTransactionEntity> treasureTransactionEntities = baseMapper.queryPublicGroupName(page,vo,globalWrapper,shieldWrapper,Boolean.TRUE);
        page.setRecords(treasureTransactionEntities);
        return page;
    }


//    @Override
//    public List<TransactionJointVO> getJointResult(TransactionJointVO vo) {
//        //找出对应caseId的数据
//        //QueryRequestVO queryRequestVO = BeanUtil.copyProperties(vo, QueryRequestVO.class);
//        // todo 这是什么？
//        String shieldWrapper = "";
//        if (vo.getEnableShield()) {
//            shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
//        }
//
//        // 获取共同交易规则
//        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
//        List<TreasureTransactionEntity> list =  baseMapper.pageQueryCustom(null,null, shieldWrapper, jointWrapper, null).getRecords();
//        Map<String, TransactionJointVO> resMap = new HashMap<>();
//        for (TreasureTransactionEntity item : list) {
//            String key = item.getName() + "-" + item.getBorrowFlag() + "-" + item.getTradingCounterpartyName();
//            if (StrUtil.equals(vo.getGroupByFlag(), "count")) {
//                key = key + "-" + item.getCurrentCount() + "-" + item.getTradingCounterpartyCount();
//            }
//            if (resMap.containsKey(key)) {
//                TransactionJointVO transactionJointVO = resMap.get(key);
//                Long tradeCount = transactionJointVO.getTradeCount();
//                tradeCount++;
//                BigDecimal add = transactionJointVO.getTradeSumAmount().add(item.getAmount());
//                LocalDateTime tradingTimeSlotStart = transactionJointVO.getTradingTimeSlotStart();
//                LocalDateTime tradingTimeSlotEnd = transactionJointVO.getTradingTimeSlotEnd();
//                if (ObjectUtil.isNotNull(item.getTradingTime()) && ((ObjectUtil.isNull(tradingTimeSlotStart) || item.getTradingTime().isBefore(tradingTimeSlotStart)))) {
//                    transactionJointVO.setTradingTimeSlotStart(item.getTradingTime());
//
//                }
//                if (ObjectUtil.isNotNull(item.getTradingTime()) && ((ObjectUtil.isNull(tradingTimeSlotEnd) || item.getTradingTime().isAfter(tradingTimeSlotEnd)))) {
//                    transactionJointVO.setTradingTimeSlotEnd(item.getTradingTime());
//
//                }
//                transactionJointVO.setTradeCount(tradeCount);
//                transactionJointVO.setTradeSumAmount(add);
//                resMap.put(key, transactionJointVO);
//            } else {
//                TransactionJointVO transactionJointVO = new TransactionJointVO();
//                transactionJointVO.setName(item.getName());
//                transactionJointVO.setBorrowFlag(item.getBorrowFlag());
//                transactionJointVO.setTradingCounterpartyName(item.getTradingCounterpartyName());
//                if (StrUtil.equals(vo.getGroupByFlag(), "count")) {
//                    transactionJointVO.setCurrentCount(item.getCurrentCount());
//                    transactionJointVO.setTradingCounterpartyCount(item.getTradingCounterpartyCount());
//                }
//                transactionJointVO.setTradeCount(1L);
//
//                transactionJointVO.setTradingTimeSlotStart(item.getTradingTime());
//                transactionJointVO.setTradingTimeSlotEnd(item.getTradingTime());
//                transactionJointVO.setTradeSumAmount(item.getAmount());
//                resMap.put(key, transactionJointVO);
//            }
//        }
//        Map<String, List<TransactionJointVO>> resMap1 = new HashMap<>();
//        for (TransactionJointVO value : resMap.values()) {
//            if (StrUtil.isBlank(value.getTradingCounterpartyName()) || (StrUtil.equals(vo.getGroupByFlag(), "count") && StrUtil.isBlank(value.getTradingCounterpartyCount()))) {
//                continue;
//            }
//            if (resMap1.containsKey(value.getTradingCounterpartyName())) {
//                resMap1.get(value.getTradingCounterpartyName()).add(value);
//            } else {
//                List<TransactionJointVO> transactionJointVOS = new ArrayList<>();
//                transactionJointVOS.add(value);
//                resMap1.put(value.getTradingCounterpartyName(), transactionJointVOS);
//            }
//
//        }
//        return resMap1.values().stream()
//                .filter(item -> item.size() > 1)
//                .flatMap(List::stream)
//                .collect(Collectors.toCollection(ArrayList::new));
//
////        // 构建有向图
////        Map<String, Set<String>> transactionGraph = new HashMap<>();
////        for (TransactionJointVO item : resMap.values()) {
////            String name = item.getName();
////            String counterparty = item.getTradingCounterpartyName();
////            String borrowFlag = item.getBorrowFlag();
////            if (StrUtil.isBlank(name) || StrUtil.isBlank(counterparty)) {
////                continue;
////            }
////            //不能出现A->A
////            if (StrUtil.equals(name, counterparty)) {
////                continue;
////            }
////            if (StrUtil.equals(borrowFlag, "出")) {
////                // A -> B
////                transactionGraph.computeIfAbsent(name, k -> new HashSet<>()).add(counterparty);
////            } else if (StrUtil.equals(borrowFlag, "进")) {
////                // B -> A
////                transactionGraph.computeIfAbsent(counterparty, k -> new HashSet<>()).add(name);
////            }
////        }
////        for (Map.Entry<String, Set<String>> entry : transactionGraph.entrySet()) {
////            System.out.println(entry.getKey() + " -> " + entry.getValue());
////        }
////        //求其关系
////        Set<String> visited2 = new HashSet<>();
////        List<TransactionJointVO> resList = new ArrayList<>();
////        //用resMap.values来处理一层关系 A-B B-C A-C推出B是共同交易
////        //模拟A->B,A->C,B->C;
////        for (Map.Entry<String, Set<String>> entry : transactionGraph.entrySet()) {
////            //A->B,C
////            String node = entry.getKey();
////            Set<String> neighbors = entry.getValue();
////            if (neighbors.size()<=1){
////                continue;
////            }
////            //BC
////            for (String joint : neighbors) {
////                //B
////                if (transactionGraph.containsKey(joint)) {
////                    Set<String> neighborNeighbors = transactionGraph.get(joint);
////                    if (neighborNeighbors.isEmpty()){
////                        continue;
////                    }
////                    Set<String> newNeighbors = new HashSet<>(neighbors);
////                    //求交集
////                    newNeighbors.retainAll(neighborNeighbors);
////                    System.out.println("++++++++++++++++");
////                    System.out.println(newNeighbors);
////                    if (!newNeighbors.isEmpty()) {
////
////                        for (String str : newNeighbors) {
////                            visited2.add(joint + "-" + str + "出");
////                            visited2.add(node + "-" +  str+ "出");
////                        }
////
////                        for (TransactionJointVO value : resMap.values()) {
////                            String borrowFlag = value.getBorrowFlag();
////                            String key1 = value.getName() + "-" + value.getTradingCounterpartyName() + borrowFlag;
////                            if (visited2.contains(key1)){
////                                resList.add(value);
////                            }
////                        }
////                        visited2.clear();
////
////                    }
////                }
////            }
////
////        }
//
//
//    }



    @Override
    @SuppressWarnings("unchecked")
    public void exportExcel(TransactionJointVO vo) {
        List<TransactionJointVO> jointTransactionVoList = (List<TransactionJointVO>) caffeineUtils.get(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + vo.getCaseId());
        if(ObjectUtil.isEmpty(jointTransactionVoList)){
            jointTransactionVoList = getTransactionJointVOS(vo);
            if (ObjectUtil.isEmpty(jointTransactionVoList)){
                return ;
            }
            // 5.将结果存储到缓存中
            caffeineUtils.put(CacheConstants.JOINT_TRANSACTION_CACHE_KEY + vo.getCaseId(), jointTransactionVoList);
        }
        ExcelUtils.exportExcel(jointTransactionVoList, "银行流水交易信息数据-共同交易", TransactionJointVO.class);
    }


    /*----------------------------------------------------现金存取------------------------------------------------------------------------*/


    @Override
    public Page<TreasureTransactionEntity> listQueryCashStoreAndPayMore(Page<TreasureTransactionEntity> page, TransactionCashVO vo) {
        // 1. 设置分页与排序
        PageUtils.setPageOrderByParams(page, vo.getParams());

        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }

        // 构建 cashWrapper
        String name = "现金支取;现金存入";
        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true, name);

        if (StrUtil.isBlank(cashWrapper)) {
            return new Page<>(page.getCurrent(), page.getSize(), 0);
        }

        // 构建 addressWrapper
        String addressWrapper = null;
        if (StrUtil.isNotBlank(vo.getAddress())) {
            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
        }
        // 获取全局规则
        String globalWrapper = "";
        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + vo.getCaseId()))){
            globalWrapper = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS+ vo.getCaseId());
        }
        // 调用 Mapper 查询（MyBatis Plus 自动分页）
        List<TreasureTransactionEntity> treasureTransactionEntities = baseMapper.listQueryCash(page, vo, null, cashWrapper, addressWrapper,globalWrapper);
        page.setRecords(treasureTransactionEntities);
        return  page;
    }


    @Override
    public void exportAll(QueryRequestVO request) {
        // 获取全局规则(自定义过滤规则)
        String wrapper = getQueryWrapper(request);
        // 共享全局过滤规则
        if(StrUtil.isNotBlank(wrapper)){
            caffeineUtils.put(CacheConstants.GLOBAL_CONDITIONS + request.getCaseId(), wrapper);
        }
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TreasureTransactionEntity> records = baseMapper.pageQueryCustom(null, wrapper, shieldWrapper, request);
        if (CollectionUtils.isEmpty(records)) {
            throw new BusinessException("没有可导出的数据");
        }
        ExcelUtils.exportExcel(records, "银行流水交易信息数据", TreasureTransactionEntity.class);
    }

    /**
     * 现金存取-分页查询*
     *
     * @param page          分页对象
     * @param vo        查询参数
     * @return 分页查询结果
     */
    @Override
    public Page<TransactionCashVO> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, TransactionCashVO vo) {
        List<TransactionCashVO> dataList = getTransactionCashVOS(vo);

        if (dataList == null || dataList.isEmpty()) {
            return new Page<>(page.getCurrent(), page.getSize(), 0);
        }

        Map<String, Object> params = vo.getParams();

        // 排序
        if (params != null && params.containsKey("orderByColumn") && params.containsKey("isAsc")) {
            String orderByColumn = (String) params.get("orderByColumn");
            String isAsc = (String) params.get("isAsc");
            //todo尝试改为反射
            Comparator<TransactionCashVO> comparator = getComparator(orderByColumn);
            if ("descending".equalsIgnoreCase(isAsc)) {
                comparator = comparator.reversed();
            }
            dataList = new ArrayList<>(dataList);
            dataList.sort(comparator);
        }

        // 分页
        long total = dataList.size();
        int current = (int) page.getCurrent();
        int size = (int) page.getSize();

        int fromIndex = (current - 1) * size;
        int toIndex = Math.min(fromIndex + size, dataList.size());

        List<TransactionCashVO> paginatedList = dataList.subList(fromIndex, toIndex);

        return new Page<TransactionCashVO>(current, size, total).setRecords(paginatedList);
    }

    private Comparator<TransactionCashVO> getComparator(String field) {
        return switch (field) {
            case "storeTradeSumAmount" -> Comparator.comparing(TransactionCashVO::getStoreTradeSumAmount);
            case "storeTradeCount" -> Comparator.comparing(TransactionCashVO::getStoreTradeCount);
            case "payTradeSumAmount" -> Comparator.comparing(TransactionCashVO::getPayTradeSumAmount);
            case "payTradeCount" -> Comparator.comparing(TransactionCashVO::getPayTradeCount);
            case "tradingTimeSlotStart" -> Comparator.comparing(TransactionCashVO::getTradingTimeSlotStart);
            default -> Comparator.comparing(TransactionCashVO::getStoreTradeSumAmount);
        };
    }

    @Nullable
    private List<TransactionCashVO> getTransactionCashVOS(TransactionCashVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        //走过滤规则组名
        String name = "现金支取;现金存入";
        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true, name);
        String addressWrapper = null;
        // 区域规则
        if (StrUtil.isNotBlank(vo.getAddress())) {
            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
        }
        if (StrUtil.isBlank(cashWrapper)) {
            return null;
        }
        // 获取全局规则
        String globalWrapper = "";
        if (Boolean.TRUE.equals(caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS_FLAG + vo.getCaseId()))){
            globalWrapper = (String) caffeineUtils.get(CacheConstants.GLOBAL_CONDITIONS+ vo.getCaseId());
        }
        // 现金数据
        List<TreasureTransactionEntity> transactions = baseMapper.listQueryCash(null, vo, null, cashWrapper, addressWrapper,globalWrapper);
        //按照交易时间进行升序排序
        //List<TreasureTransactionEntity> sortedTransactions = transactions.stream().sorted(Comparator.comparing(TreasureTransactionEntity::getTradingTime)).toList();
        List<TransactionCashVO> calculate = calculate(transactions, vo.getIntervalDays());
        // 查询关系信息
        // 1. 获取人名组合字符串，并设置到 VO 的 groupName 字段
        List<String> names = calculate.parallelStream().map(transactionCashVO -> {
            String payName = transactionCashVO.getPayName();
            String storeName = transactionCashVO.getStoreName();

            if (payName == null || storeName == null) {
                return ""; // 跳过无效数据
            }

            String[] nameArray = {payName, storeName};
            Collator collator = Collator.getInstance(Locale.CHINA);
            Arrays.sort(nameArray, collator::compare);
            String groupName = String.join("-", nameArray);
            transactionCashVO.setGroupName(groupName);
            return groupName;
        }).distinct().toList(); // 去重减少数据库压力

        // 2. 查询关系并构建成 Map<groupName, relation>
        Map<String, String> relationMap = new HashMap<>();
        if (!names.isEmpty()) {
            LambdaQueryWrapper<TreasureRelationEntity> wrapper = Wrappers.<TreasureRelationEntity>lambdaQuery()
                    .in(TreasureRelationEntity::getGroupName, names)
                    .select(TreasureRelationEntity::getGroupName, TreasureRelationEntity::getRelation);

            List<TreasureRelationEntity> relations = treasureRelationService.list(wrapper);
            for (TreasureRelationEntity entity : relations) {
                relationMap.put(entity.getGroupName(), entity.getRelation());
            }
        }

        // 3. 设置关系信息到每个 TransactionCashVO
        calculate.forEach(v -> {
            String relation = relationMap.getOrDefault(v.getGroupName(), "");
            v.setRelation(relation);
        });


        //根据vo中的name,过滤出指定的规则
        if (ObjectUtil.isNotNull(vo.getPayName())) {
            calculate = calculate.stream().filter(transactionCashVO -> StrUtil.contains(transactionCashVO.getPayName(), vo.getPayName())).toList();
        }
        if (ObjectUtil.isNotNull(vo.getStoreName())) {
            calculate = calculate.stream().filter(transactionCashVO -> StrUtil.contains(transactionCashVO.getStoreName(), vo.getStoreName())).toList();
        }
        if (ObjectUtil.isNotNull(vo.getPayTradeSumAmount())) {
            calculate = calculate.stream().filter(transactionCashVO -> transactionCashVO.getPayTradeSumAmount().compareTo(vo.getPayTradeSumAmount()) >= 0).toList();
        }
        if (ObjectUtil.isNotNull(vo.getStoreTradeSumAmount())) {
            calculate = calculate.stream().filter( transactionCashVO -> transactionCashVO.getStoreTradeSumAmount().compareTo(vo.getStoreTradeSumAmount()) >= 0).toList();
        }
        // 取出方地点过滤（E）
        if (CollUtil.isNotEmpty(vo.getTransactionProxyNameE())) {
            String filterLocation = vo.getTransactionProxyNameE().getFirst();
            calculate = calculate.parallelStream()
                    .filter(item -> {
                        List<String> locations = item.getTransactionProxyNameE();
                        if (CollUtil.isEmpty(locations)) return false;
                        return locations.stream().anyMatch(loc -> loc.contains(filterLocation));
                    })
                    .collect(Collectors.toList());
        }

        // 存入方地点过滤（I）
        if (CollUtil.isNotEmpty(vo.getTransactionProxyNameI())) {
            String filterLocation = vo.getTransactionProxyNameI().getFirst();
            calculate = calculate.parallelStream()
                    .filter(item -> {
                        List<String> locations = item.getTransactionProxyNameI();
                        if (CollUtil.isEmpty(locations)) return false;
                        return locations.stream().anyMatch(loc -> loc.contains(filterLocation));
                    })
                    .collect(Collectors.toList());
        }
        return calculate;
    }


    public static List<TransactionCashVO> calculate(List<TreasureTransactionEntity> events, Long stepSize) {
        if (events == null || stepSize == null || stepSize <= 0) {
            return Collections.emptyList();
        }

        // 先按交易时间排序
        List<TreasureTransactionEntity> sortedEvents = events.stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(TreasureTransactionEntity::getTradingTime))
                .toList();

        List<TransactionCashVO> results = new ArrayList<>();
        Set<LocalDate> processedDates = new HashSet<>(); // 防止重复处理自然天
        for (int i = 0; i < sortedEvents.size(); i++) {
            TreasureTransactionEntity event = sortedEvents.get(i);
            //if (!isOutgoing(event)) continue;
            LocalDate tradingDate = event.getTradingTime().toLocalDate(); // 取日期部分
            // 判断是否在当前自然天 如果已经计算过了则不再计算
            if (processedDates.contains(tradingDate)) continue;

            processedDates.add(tradingDate);
            LocalDateTime windowStart = tradingDate.atStartOfDay();
            LocalDateTime windowEnd = tradingDate.plusDays(stepSize).atTime(23, 59, 59);

            Map<String, CardDto> cardDtoMap = new HashMap<>();
            for (int j = i; j < sortedEvents.size(); j++) {
                TreasureTransactionEntity nextEvent = sortedEvents.get(j);
                LocalDateTime tradingTime = nextEvent.getTradingTime();

                if (tradingTime == null || tradingTime.isAfter(windowEnd)) {
                    // 时间超出窗口，进行匹配分析
                    processAndCollectMatches(cardDtoMap, windowStart, windowEnd, results);
                    break;
                }

                if (shouldSkip(nextEvent, event)) {
                    continue;
                }

                updateCardDtoMap(cardDtoMap, nextEvent);
            }
        }

        return results;
    }


    // 处理匹配关系并收集结果
    private static void processAndCollectMatches(Map<String, CardDto> cardDtoMap,
                                                 LocalDateTime windowStart,
                                                 LocalDateTime windowEnd,
                                                 List<TransactionCashVO> results) {
        if (cardDtoMap.isEmpty()) return;

        List<CardDto> outList = cardDtoMap.values().stream()
                .filter(dto -> "出".equals(dto.getType()))
                .toList();

        List<CardDto> inList = cardDtoMap.values().stream()
                .filter(dto -> "进".equals(dto.getType()))
                .toList();

        for (CardDto out : outList) {
            for (CardDto in : inList) {
                if (StrUtil.equals(out.getName(), in.getName())) {
                    continue;
                }

                if (isValidMatch(out.getAmount(), in.getAmount())) {
                    TransactionCashVO vo = new TransactionCashVO();
                    vo.setPayName(out.getName());

                    vo.setPayTradeSumAmount(out.getAmount());
                    vo.setStoreName(in.getName());
                    vo.setPayTradeCount(out.getNumber());
                    vo.setStoreTradeCount(in.getNumber());
                    vo.setStoreTradeSumAmount(in.getAmount());
                    vo.setTradingTimeSlotStart(windowStart);
                    vo.setTradingTimeSlotEnd(windowEnd);
                    // 设置交易地点
                    vo.setTransactionProxyNameE(out.getLocations().stream().distinct().toList()); // 取出方地点
                    vo.setTransactionProxyNameI(in.getLocations().stream().distinct().toList()); // 存入方地点
                    results.add(vo);
                }
            }
        }
    }

    // 判断是否是出账
    private static boolean isOutgoing(TreasureTransactionEntity event) {
        return StrUtil.equals(event.getBorrowFlag(), "出");
    }

    // 是否跳过该事件
    private static boolean shouldSkip(TreasureTransactionEntity nextEvent, TreasureTransactionEntity baseEvent) {
        return StrUtil.equals(nextEvent.getBorrowFlag(), "出")
                && !StrUtil.equals(nextEvent.getName(), baseEvent.getName());
    }

    // 更新卡信息
    private static void updateCardDtoMap(Map<String, CardDto> cardDtoMap, TreasureTransactionEntity event) {
        String key = event.getName() + "_" + event.getBorrowFlag();
        CardDto dto = cardDtoMap.getOrDefault(
                key,
                new CardDto(event.getName(), BigDecimal.ZERO, 0L, event.getBorrowFlag(), event.getTransactionProxyName())
        );
        dto.setAmount(dto.getAmount().add(event.getAmount()));
        dto.setNumber(dto.getNumber() + 1);
        if (event.getTransactionProxyName() != null && !event.getTransactionProxyName().isEmpty()) {
            dto.getLocations().add(event.getTransactionProxyName());
        }
        cardDtoMap.put(key, dto);
    }

    /**
     * 判断两个金额是否满足匹配条件：相互之间不超过 10%
     */
    private static boolean isValidMatch(BigDecimal outAmount, BigDecimal inAmount) {
        if (outAmount == null || inAmount == null || outAmount.compareTo(BigDecimal.ZERO) <= 0 || inAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        // 计算允许的最大偏差（10%）
        BigDecimal tenPercentOut = outAmount.multiply(BigDecimal.valueOf(1.1));
        BigDecimal tenPercentIn = inAmount.multiply(BigDecimal.valueOf(1.1));

        // 双向限制：出账和进账都不能超过对方的 110%
        return outAmount.compareTo(tenPercentIn) <= 0 && inAmount.compareTo(tenPercentOut) <= 0;
    }








    @Override
    public void export(TransactionCashVO vo) {
        ExcelUtils.exportExcel(getTransactionCashVOS(vo), "银行流水交易信息数据-现金存取", TransactionCashVO.class);
    }


}
