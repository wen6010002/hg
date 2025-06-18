package cn.szhg.tduck.treasure.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.common.util.QueryWrapperUtils;
import cn.szhg.tduck.common.util.Result;
import cn.szhg.tduck.common.util.SecurityUtils;
import cn.szhg.tduck.common.validator.group.AddGroup;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.framework.oplog.annotation.Log;
import cn.szhg.tduck.framework.oplog.enums.BusinessType;
import cn.szhg.tduck.treasure.constants.TreasureConstants;
import cn.szhg.tduck.treasure.constants.enums.QueryMethodEnum;
import cn.szhg.tduck.treasure.constants.enums.TreasureFilterTypeEnum;
import cn.szhg.tduck.treasure.dto.CardDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleFilterService;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.util.QueryConditionUtils;
import cn.szhg.tduck.treasure.vo.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


/**
 * 银行流水交易信息
 *
 * @author tduck
 * @since 2023-12-04 15:06:17
 */
@Tag(name = "关纪通-银行流水交易数据管理模块")
@RequiredArgsConstructor
@RestController
@RequestMapping("/treasure/transaction")
public class TreasureTransactionController {
    private final TreasureTransactionService transactionInfoService;
    private final TreasureRuleFilterService treasureRuleFilterService;
    private final QueryConditionUtils conditionUtils;

    /**
     * 分页查询-查询银行流水交易信息列表
     */
    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<?> pageQuery(Page<TreasureTransactionEntity> page, TreasureTransactionEntity transactionInfo) {
        System.out.println(transactionInfo);
        PageUtils.setPageOrderByParams(page, transactionInfo.getParams());
        LambdaQueryWrapper<TreasureTransactionEntity> wrapper = Wrappers.<TreasureTransactionEntity>lambdaQuery()
                .eq(TreasureTransactionEntity::getCreateBy, SecurityUtils.getUserId())
                .eq(ObjectUtil.isNotNull(transactionInfo.getCaseId()), TreasureTransactionEntity::getCaseId, transactionInfo.getCaseId())
                .like(ObjectUtil.isNotNull(transactionInfo.getImportantDate()), TreasureTransactionEntity::getImportantDate, transactionInfo.getImportantDate());
        return Result.success(transactionInfoService.page(page, wrapper));
    }


    /**
     * 分页查询-自定义查询银行流水交易信息列表
     */
    @Operation(summary = "分页查询-自定义查询银行流水交易信息列表")
    @PostMapping("/page/custom")
    public Result<?> pageQueryCustom(@RequestBody QueryRequestVO request) {
        Page<TreasureTransactionEntity> page = new Page<>(request.getCurrent(), request.getSize());
        PageUtils.setPageOrderByParams(page, request.getParams());
        String wrapper = getQueryWrapper(request);
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        return Result.success(transactionInfoService.pageQueryCustom(page, wrapper, null, shieldWrapper, request));
    }

    /**
     * 关系图谱数据-查询银行流水交易信息列表 todo 分页优化
     */
    @Operation(summary = "关系图谱数据-查询银行流水交易信息列表")
    @PostMapping("/custom/relationGraph")
    public Result<?> selectGraphRelation(@RequestBody QueryRequestVO request) {
        String wrapper = getQueryWrapper(request);
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        return Result.success(transactionInfoService.selectGraphRelation(wrapper, shieldWrapper, request));
    }

    /**
     * 大金额-分页查询-单笔大金额
     */
    @Operation(summary = "大金额-分页查询-单笔大金额")
    @GetMapping("/page/largeAmount/single")
    public Result<?> pageQuerySingleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity transactionInfo) {
        PageUtils.setPageOrderByParams(page, transactionInfo.getParams());
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        return Result.success(transactionInfoService.pageQuerySingleLargeAmount(page, transactionInfo, shieldWrapper));
    }

    /**
     * 大金额-分页查询-时段大金额
     */
    @Operation(summary = "大金额-分页查询-时段大金额")
    @GetMapping("/page/largeAmount/multiple")
    public Result<?> pageQueryMultipleLargeAmount(Page<TransactionLargeAmountVO> page, TreasureTransactionEntity transactionInfo) {
        if (ObjectUtil.isNull(transactionInfo.getIntervalDays())) {
            transactionInfo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        PageUtils.setPageOrderByParams(page, transactionInfo.getParams());
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        return Result.success(transactionInfoService.pageQueryMultipleLargeAmount(page, transactionInfo, shieldWrapper));
    }

    /**
     * 收入支出(理财)-柱状图数据查询
     */
    @Operation(summary = "收入支出(理财)-柱状图数据查询")
    @GetMapping("/revenueExpense/finance/bar/query")
    public Result<?> selectQueryRevenueExpenseWithFinanceBarChart(TransactionRevenueExpenseVO vo) {
        // todo 过滤规则修改
        if (ObjectUtil.isNull(vo.getTradingTimeSlotFormat())) {
            vo.setTradingTimeSlotFormat(TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT);
        }
        String shieldWrapper = "";
        if (vo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        String yesWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.FINANCE, true);
        String noWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.FINANCE, false);
        return Result.success(transactionInfoService.selectQueryRevenueExpenseWithFinanceBarChart(vo, shieldWrapper, yesWrapper, noWrapper));
    }

    /**
     * 收入支出(理财)-饼图数据查询
     */
    @Operation(summary = "收入支出(理财)-饼图数据查询")
    @GetMapping("/revenueExpense/finance/pie/query")
    public Result<?> selectQueryRevenueExpenseWithFinancePieChart(TransactionRevenueExpenseVO vo) {
        String shieldWrapper = "";
        if (vo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        String yesWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, true);
        String noWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, false);
        return Result.success(transactionInfoService.selectQueryRevenueExpenseWithFinancePieChart(vo, shieldWrapper, yesWrapper, noWrapper));
    }

    /**
     * 收入支出(理财)-分页查询
     */
    @Operation(summary = "收入支出(理财)-分页查询")
    @GetMapping("/page/revenueExpense/finance")
    public Result<?> pageQueryRevenueExpenseWithFinanceSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity transactionInfo) {
        PageUtils.setPageOrderByParams(page, transactionInfo.getParams());
        if (ObjectUtil.isNull(transactionInfo.getTradingTimeSlotFormat())) {
            transactionInfo.setTradingTimeSlotFormat(TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT);
        }
        if (ObjectUtil.isNotNull(transactionInfo.getTradingTimeSlotFormat()) && ObjectUtil.equals(transactionInfo.getTradingTimeSlotFormat(), TreasureConstants.TRADING_TIME_SLOT_YEAR)) {
            transactionInfo.setTradingTimeSlotFormat("yyyy");
        } else if (ObjectUtil.isNotNull(transactionInfo.getTradingTimeSlotFormat()) && ObjectUtil.equals(transactionInfo.getTradingTimeSlotFormat(), TreasureConstants.TRADING_TIME_SLOT_MONTH)) {
            transactionInfo.setTradingTimeSlotFormat("yyyy-MM");
        } else if (ObjectUtil.isNotNull(transactionInfo.getTradingTimeSlotFormat()) && ObjectUtil.equals(transactionInfo.getTradingTimeSlotFormat(), TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT)) {
            transactionInfo.setTradingTimeSlotFormat("yyyy-MM-dd");
        }


        if (StrUtil.contains(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_REVENUE)) {
            transactionInfo.setBorrowFlag(TreasureConstants.BORROW_FLAG_REVENUE);
        }
        if (StrUtil.contains(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_EXPENSE)) {
            transactionInfo.setBorrowFlag(TreasureConstants.BORROW_FLAG_EXPENSE);
        }
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        String yesWrapper = null;
        String noWrapper = null;
//         使用收入规则
        if (BooleanUtil.isTrue(transactionInfo.getEnableIncome())) {
            if (StrUtil.equals(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_LAWFUL_REVENUE)) {
                yesWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, true);
            } else if (StrUtil.equals(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_OTHER_REVENUE)) {
                noWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, false);
            }
        } else {//           使用理财规则
            String financeType = transactionInfo.getFinanceType();
            switch (QueryMethodEnum.getMethodByCode(financeType)) {
//            含有理财
                case INCLUDE:
                    break;
//            并有理财
                case EQ: {
                    if (StrUtil.contains(transactionInfo.getTradingFlag(), TreasureConstants.FINANCE_STR)) {
                        yesWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.FINANCE, true);
                    } else {
                        noWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.FINANCE, false);
                    }
                    break;
                }
//            只有理财
                case FULL_EQ:
                    yesWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.FINANCE, true);
                    break;
//            没有理财
                case NOT_INCLUDE:
                    noWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.FINANCE, false);
                    break;
                default:
                    break;
            }
        }

        return Result.success(transactionInfoService.pageQueryRevenueExpenseWithFinanceSummary(page, transactionInfo, shieldWrapper, yesWrapper, noWrapper));
    }


    /**
     * 收入支出(现金)-柱状图数据查询
     */
    @Operation(summary = "收入支出(现金)-柱状图数据查询")
    @GetMapping("/revenueExpense/cash/bar/query")
    public Result<?> selectQueryRevenueExpenseWithCashBarChart(TransactionRevenueExpenseVO vo) {
        if (ObjectUtil.isNull(vo.getTradingTimeSlotFormat())) {
            vo.setTradingTimeSlotFormat(TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT);
        }
        String shieldWrapper = "";
        if (vo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        String yesWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        String noWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, false);
        return Result.success(transactionInfoService.selectQueryRevenueExpenseWithCashBarChart(vo, shieldWrapper, yesWrapper, noWrapper));
    }

    /**
     * 收入支出(现金)-饼图数据查询
     */
    @Operation(summary = "收入支出(现金)-饼图数据查询")
    @GetMapping("/revenueExpense/cash/pie/query")
    public Result<?> selectQueryRevenueExpenseWithCashPieChart(TransactionRevenueExpenseVO vo) {
        String shieldWrapper = "";
        if (vo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        String yesWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, true);
        String noWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, false);
        return Result.success(transactionInfoService.selectQueryRevenueExpenseWithCashPieChart(vo, shieldWrapper, yesWrapper, noWrapper));
    }

    /**
     * 收入支出(现金)-分页查询
     */
    @Operation(summary = "收入支出(现金)-分页查询")
    @GetMapping("/page/revenueExpense/cash")
    public Result<?> pageQueryRevenueExpenseWithCashSummary(Page<TreasureTransactionEntity> page, TreasureTransactionEntity transactionInfo) {
        PageUtils.setPageOrderByParams(page, transactionInfo.getParams());
        if (ObjectUtil.isNull(transactionInfo.getTradingTimeSlotFormat())) {
            transactionInfo.setTradingTimeSlotFormat(TreasureConstants.DEFAULT_TRADING_TIME_SLOT_FORMAT);
        }
        if (StrUtil.contains(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_REVENUE)) {
            transactionInfo.setBorrowFlag(TreasureConstants.BORROW_FLAG_REVENUE);
        }
        if (StrUtil.contains(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_EXPENSE)) {
            transactionInfo.setBorrowFlag(TreasureConstants.BORROW_FLAG_EXPENSE);
        }
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        String yesWrapper = null;
        String noWrapper = null;
//         使用收入规则
        if (BooleanUtil.isTrue(transactionInfo.getEnableIncome())) {
            if (StrUtil.equals(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_LAWFUL_REVENUE)) {
                yesWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, true);
            } else if (StrUtil.equals(transactionInfo.getTradingFlag(), TreasureConstants.TRADING_FLAG_OTHER_REVENUE)) {
                noWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.LEGITIMATE_INCOME, false);
            }
        } else {//           使用现金规则
            String cash = transactionInfo.getCashType();
            switch (QueryMethodEnum.getMethodByCode(cash)) {
//            含有现金
                case INCLUDE:
                    break;
//            并有现金
                case EQ: {
                    if (StrUtil.contains(transactionInfo.getTradingFlag(), TreasureConstants.FINANCE_STR)) {
                        yesWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
                    } else {
                        noWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.CASH, false);
                    }
                    break;
                }
//            只有现金
                case FULL_EQ:
                    yesWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
                    break;
//            没有现金
                case NOT_INCLUDE:
                    noWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.CASH, false);
                    break;
                default:
                    break;
            }
        }
        return Result.success(transactionInfoService.pageQueryRevenueExpenseWithCashSummary(page, transactionInfo, shieldWrapper, yesWrapper, noWrapper));
    }

//    /**
//     * 现金存取-分页查询
//     */
//    @Operation(summary = "现金存取-分页查询")
//    @GetMapping("/page/cashStorePay")
//    public Result<?> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, TransactionCashVO vo) {
//        if (ObjectUtil.isNull(vo.getIntervalDays())) {
//            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
//        }
//        PageUtils.setPageOrderByParams(page, vo.getParams());
//        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
//        String addressWrapper = null;
//        if (StrUtil.isNotBlank(vo.getAddress())) {
//            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
//        }
//        if (StrUtil.isBlank(cashWrapper)) {
//            return Result.failed("现金规则为空！请在“现金规则管理”页面添加规则！");
//        }
//        Page<TransactionCashVO> transactionCashVOPage = transactionInfoService.pageQueryCashStoreAndPaySummary(page, vo, null, cashWrapper, addressWrapper);
//        return Result.success(transactionCashVOPage);
//    }

    /**
     * 现金存取-分页查询
     */
    @Operation(summary = "现金存取-分页查询")
    @GetMapping("/page/cashStorePay")
    public Result<?> pageQueryCashStoreAndPaySummary(Page<TransactionCashVO> page, TransactionCashVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        //走过滤规则组名
        String name = "现金支取;现金存入";
        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true, name);
        String addressWrapper = null;
        if (StrUtil.isNotBlank(vo.getAddress())) {
            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
        }
        if (StrUtil.isBlank(cashWrapper)) {
            return Result.failed("现金规则为空！请在“现金规则管理”页面添加规则！");
        }
        List<TreasureTransactionEntity> transactions = transactionInfoService.pageQueryCash(vo, null, cashWrapper, addressWrapper);
        //过滤掉amount<1000的数据
        transactions = transactions.stream().filter(transaction -> transaction.getAmount().compareTo(BigDecimal.valueOf(1000)) > 0).collect(Collectors.toList());
        //按照交易时间进行升序排序
        List<TreasureTransactionEntity> sortedTransactions = transactions.stream().filter(transaction -> transaction.getTradingTime() != null).sorted(Comparator.comparing(TreasureTransactionEntity::getTradingTime)).collect(Collectors.toList());
        List<TransactionCashVO> calculate = calculate(sortedTransactions, vo.getIntervalDays());
        //根据vo中的name,过滤出指定的规则
        if (ObjectUtil.isNotNull(vo.getPayName())) {
            calculate = calculate.stream().filter(transactionCashVO -> StrUtil.contains(transactionCashVO.getPayName(), vo.getPayName())).collect(Collectors.toList());
        }
        if (ObjectUtil.isNotNull(vo.getStoreName())) {
            calculate = calculate.stream().filter(transactionCashVO -> StrUtil.contains(transactionCashVO.getStoreName(), vo.getStoreName())).collect(Collectors.toList());
        }
        if (ObjectUtil.isNotNull(vo.getPayTradeSumAmount())) {
            calculate = calculate.stream().filter(transactionCashVO -> transactionCashVO.getPayTradeSumAmount().compareTo(vo.getPayTradeSumAmount()) >= 0).collect(Collectors.toList());
        }
        if (ObjectUtil.isNotNull(vo.getStoreTradeSumAmount())) {
            calculate = calculate.stream().filter(transactionCashVO -> transactionCashVO.getStoreTradeSumAmount().compareTo(vo.getStoreTradeSumAmount()) >= 0).collect(Collectors.toList());
        }
        Page<TransactionCashVO> transactionCashVOS = PageUtils.getPage(page.getCurrent(), page.getSize(), vo.getParams());

        // 计算分页后的数据
        List<TransactionCashVO> paginatedList = calculate.stream()
                .skip((long) (transactionCashVOS.getCurrent() - 1) * transactionCashVOS.getSize())
                .limit(transactionCashVOS.getSize())
                .collect(Collectors.toList());
        //将list构造成Page对象返回
        transactionCashVOS.setRecords(paginatedList);
        transactionCashVOS.setTotal(calculate.size());

        return Result.success(transactionCashVOS);

    }

    /**
     * 计算滑动窗口内的count总和，并记录超过阈值的时间段。
     *
     * @param events   输入的事件列表
     * @param stepSize 步长，单位为分钟
     * @return 包含时间段和总count值的列表
     */
    public static List<TransactionCashVO> calculate(List<TreasureTransactionEntity> events, Long stepSize) {
        List<TransactionCashVO> results = new ArrayList<>();
        events = events.stream().sorted(Comparator.comparing(TreasureTransactionEntity::getTradingTime)).collect(Collectors.toList());
        for (int i = 0; i < events.size(); i++) {
            TreasureTransactionEntity event = events.get(i);
            Map<String, CardDto> cardDtoMap = new HashMap<>();
            if (StrUtil.equals(event.getBorrowFlag(), "出")) {
                LocalDateTime windowStart = event.getTradingTime();
                LocalDateTime windowEnd = windowStart.plusDays(stepSize);
                for (int j = i; j < events.size(); j++) {
                    TreasureTransactionEntity nextEvent = events.get(j);
                    LocalDateTime tradingTime = nextEvent.getTradingTime();
                    if (!tradingTime.isAfter(windowEnd)) {
                        if (StrUtil.equals(nextEvent.getBorrowFlag(), "出") && !StrUtil.equals(nextEvent.getName(), event.getName())) {
                            continue;
                        }
                        String key = nextEvent.getName() + "_" + nextEvent.getBorrowFlag();
                        if (cardDtoMap.containsKey(key)) {
                            CardDto cardDto = cardDtoMap.get(key);
                            cardDto.setAmount(cardDto.getAmount().add(nextEvent.getAmount()));
                            cardDto.setNumber(Long.valueOf(cardDto.getNumber() + 1));
                            cardDtoMap.put(key, cardDto);
                        } else {
                            cardDtoMap.put(key, new CardDto(nextEvent.getName(), nextEvent.getAmount(), Long.valueOf(1), nextEvent.getBorrowFlag()));
                        }
                    } else {
                        //遍历cardDto的key,取出进账的key
                        String key = cardDtoMap.keySet().stream().filter(res -> res.contains("出")).collect(Collectors.toList()).get(0);
                        CardDto cardDto = cardDtoMap.get(key);
                        //当出的amount大于进的超过10%

                        List<CardDto> cardDtos = cardDtoMap.entrySet().stream().filter(item -> {
                            //存的金额
                            BigDecimal amount = item.getValue().getAmount();
                            if (cardDto.getAmount().compareTo(amount) >= 0 && StrUtil.equals(item.getValue().getType(), "进")) {
                                //当出的amount大于进的超过10%
                                return cardDto.getAmount().compareTo(amount.multiply(BigDecimal.valueOf(1.1))) <= 0;
                            } else {
                                return false;
                            }
                        }).map(Map.Entry::getValue).collect(Collectors.toList());

                        for (CardDto dto : cardDtos) {
                            TransactionCashVO transactionCashVO = new TransactionCashVO();
                            transactionCashVO.setPayName(cardDto.getName());
                            transactionCashVO.setPayTradeCount(cardDto.getNumber());
                            transactionCashVO.setPayTradeSumAmount(cardDto.getAmount());
                            transactionCashVO.setStoreName(dto.getName());
                            transactionCashVO.setStoreTradeCount(dto.getNumber());
                            transactionCashVO.setStoreTradeSumAmount(dto.getAmount());
                            transactionCashVO.setTradingTimeSlotStart(windowStart);
                            transactionCashVO.setTradingTimeSlotEnd(windowEnd);
                            results.add(transactionCashVO);
                        }
                        cardDtoMap.clear();
                        break;
                    }

                }

            }
        }


        return results;
    }

    /**
     * 现金存取-更多详情对话框--分页查询
     */
    @Operation(summary = "现金存取-更多详情对话框--分页查询")
    @GetMapping("/page/cashStorePay/more")
    public Result<?> pageQueryCashStoreAndPayMore(Page<TreasureTransactionEntity> page, TransactionCashVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        PageUtils.setPageOrderByParams(page, vo.getParams());
        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        String addressWrapper = null;
        if (StrUtil.isNotBlank(vo.getAddress())) {
            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
        }
        if (StrUtil.isBlank(cashWrapper)) {
            return Result.failed("现金规则为空！请在“现金规则管理”页面添加规则！");
        }
        return Result.success(transactionInfoService.pageQueryCashStoreAndPayMore(page, vo, null, cashWrapper, addressWrapper));
    }

    /**
     * 共同交易-分页查询
     */
    @Operation(summary = "共同交易-分页查询")
    @GetMapping("/page/jointTransaction1")
    public Result<?> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO vo) {
        System.out.println(vo);
        PageUtils.setPageOrderByParams(page, vo.getParams());
        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
        return Result.success(transactionInfoService.pageQueryJointTransactionSummary(page, vo, null, jointWrapper, null));
    }

    /**
     * 共同交易-分页查询---byzzh
     */
    @Operation(summary = "共同交易-分页查询-zzh")
    @GetMapping("/page/jointTransaction")
    public Result<?> pageQueryJointTransactionSummary1(Page<TransactionJointVO> page, TransactionJointVO vo) {
//        PageUtils.setPageOrderByParams(page, vo.getParams());
//        return Result.success(transactionInfoService.pageQueryJointTransactionSummary(page, vo, null, jointWrapper, null));

        //System.out.println(vo);

        List<TransactionJointVO> result = transactionInfoService.getJointResult(vo);
        if (ObjectUtil.isNotEmpty(result)) {
            result = result.stream().filter(item -> !StrUtil.equals(item.getName(), item.getTradingCounterpartyName())).toList();
        }
        //对result进行过滤
        result = transactionInfoService.filterJointResult(result, vo);


        PageUtils.setPageOrderByParams(page, vo.getParams());
        page.setRecords(result);
        //防止越界问题
        if (page.getCurrent() <= 0) {
            page.setCurrent(1);
        }
        int total = result.size();
        long startIndex = (page.getCurrent() - 1) * page.getSize();
        if (startIndex >= total) {
            return Result.success(new JointPageVo<>(Collections.emptyList(), total, page.getSize(), page.getCurrent(), page.getPages()));
        }
        result = result.stream().skip(startIndex).limit(page.getSize()).collect(Collectors.toList());
        JointPageVo<TransactionJointVO> pageVo = new JointPageVo<>(result, total, page.getSize(), page.getCurrent(), page.getPages());

        return Result.success(pageVo);

    }


    /**
     * 共同交易-分页查询
     */
    @Operation(summary = "共同交易-分页查询")
    @GetMapping("/list/jointTransaction")
    public Result<?> listQueryJointTransactionSummary(TransactionJointVO vo) {
        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
        return Result.success(transactionInfoService.listQueryJointTransactionSummary(vo, null, jointWrapper, null));
    }

    /**
     * 共同交易-关系图谱（没有账号信息）
     */
    @Operation(summary = "共同交易-关系图谱（没有账号信息）")
    @GetMapping("/graph/jointTransaction")
    public Result<?> listQueryJointTransactionGraph(TransactionJointVO vo) {
        List<TransactionJointVO> result = transactionInfoService.getJointResult(vo);
        if (ObjectUtil.isNotEmpty(result)) {
            result = result.stream().filter(item -> !StrUtil.equals(item.getName(), item.getTradingCounterpartyName())).toList();
        }
        //对result进行过滤
        result = transactionInfoService.filterJointResult(result, vo);
        if (result.isEmpty()) return Result.success();
        List<TransactionJointVO> jointResultGraph = transactionInfoService.getJointResultGraph(result, vo);

        return Result.success(jointResultGraph);
    }

    /**
     * 共同交易----更多信息
     */
    @Operation(summary = "共同交易----更多信息")
    @GetMapping("/page/jointTransaction/more")
    public Result<?> pageQueryJointTransactionSummaryMore(Page<TreasureTransactionEntity> page, TransactionJointVO vo) {
        PageUtils.setPageOrderByParams(page, vo.getParams());
        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
        return Result.success(transactionInfoService.pageQueryJointTransactionMore(page, vo, null, jointWrapper, null));
    }

    /**
     * 重点消费（大额消费）-分页查询
     */
    @Operation(summary = "重点消费（大额消费）-分页查询")
    @GetMapping("/page/largeScaleConsumption")
    public Result<?> pageQueryLargeScaleConsumptionSummary(Page<TransactionLargeScaleConsumptionVO> page, TransactionLargeScaleConsumptionVO vo) {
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
                return Result.failed("现金规则为空！请在“现金规则管理”页面添加规则！");
            }
            return Result.success(transactionInfoService.pageQueryLargeScaleConsumptionSummary(page, vo, null, largeScaleConsumptionWrapper, resourceWrapper));
        } else {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.OTHER_TRANSFER, false);
            Page<TransactionLargeScaleConsumptionVO> transactionLargeScaleConsumptionVOPage = transactionInfoService.pageQueryLargeScaleConsumptionSummary(page, vo, null, largeScaleConsumptionWrapper, resourceWrapper);
            List<TransactionLargeScaleConsumptionVO> transactionLargeScaleConsumptionVOS = transactionLargeScaleConsumptionVOPage.getRecords();
            //对List集合按照指定的规则进行过滤
            List<String> noPeopleName = new ArrayList<>();
            noPeopleName.add("微信");
            noPeopleName.add("支付宝");
            noPeopleName.add("支付");
            noPeopleName.add("银行");
            List<TransactionLargeScaleConsumptionVO> res = transactionLargeScaleConsumptionVOS.stream().filter(i -> i.getTradingCounterpartyName().length() < 5).filter(i -> !noPeopleName.contains(i.getTradingCounterpartyName())).collect(Collectors.toList());
            transactionLargeScaleConsumptionVOPage.setRecords(res);
            transactionLargeScaleConsumptionVOPage.setTotal(transactionLargeScaleConsumptionVOPage.getTotal());
            return Result.success(transactionLargeScaleConsumptionVOPage);

        }


    }

    /**
     * 重点消费（大额消费）--关系图谱
     */
    @Operation(summary = "重点消费（大额消费）-资金来源为他人转账-关系图谱")
    @GetMapping("/select/largeScaleConsumption/relation")
    public Result<?> selectQueryLargeScaleConsumptionGraphRelation(TransactionLargeScaleConsumptionVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        String largeScaleConsumptionWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LARGE_SCALE_CONSUMPTION, true);
        String resourceWrapper;
        if (ObjectUtil.equals(vo.getResourceType(), TreasureFilterTypeEnum.CASH.getCode())) {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
            if (StrUtil.isBlank(resourceWrapper)) {
                return Result.failed("现金规则为空！请在“现金规则管理”页面添加规则！");
            }
            return Result.success(transactionInfoService.selectQueryLargeScaleConsumptionGraphRelation(vo, null, largeScaleConsumptionWrapper, resourceWrapper));
        } else {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.OTHER_TRANSFER, false);
            List<TransactionLargeScaleConsumptionVO> transactionLargeScaleConsumptionVOS = transactionInfoService.selectQueryLargeScaleConsumptionGraphRelation(vo, null, largeScaleConsumptionWrapper, resourceWrapper);
            List<String> noPeopleName = new ArrayList<>();
            noPeopleName.add("微信");
            noPeopleName.add("支付宝");
            noPeopleName.add("支付");
            noPeopleName.add("银行");
            List<TransactionLargeScaleConsumptionVO> res = transactionLargeScaleConsumptionVOS.stream().filter(i -> i.getTradingCounterpartyName().length() < 5).filter(i -> !noPeopleName.contains(i.getTradingCounterpartyName())).collect(Collectors.toList());
            return Result.success(res);
        }

    }

    /**
     * 导出银行流水交易信息列表
     */
    @Operation(summary = "导出银行流水交易信息列表")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(TreasureTransactionEntity transactionInfo) {
        List<TreasureTransactionEntity> list = transactionInfoService.list(QueryWrapperUtils.toSimpleQuery(transactionInfo));
        ExcelUtils.exportExcel(list, "银行流水交易信息数据", TreasureTransactionEntity.class);
    }

    /**
     * 导出银行流水交易信息列表-符合查询条件的全部
     */
    @Operation(summary = "导出银行流水交易信息列表-符合查询条件的全部")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/all")
    public void exportAll(@RequestBody QueryRequestVO request) {
        String wrapper = getQueryWrapper(request);
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TreasureTransactionEntity> list = transactionInfoService.listQueryCustom(wrapper, shieldWrapper, null, request);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据", TreasureTransactionEntity.class);
    }

    /**
     * 导出银行流水交易信息列表-已选中
     */
    @Operation(summary = "导出银行流水交易信息列表-已选中")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/selected/{ids}")
    public void exportSelected(@PathVariable("ids") List<String> ids) {
        List<TreasureTransactionEntity> list = transactionInfoService.list(
                Wrappers.<TreasureTransactionEntity>lambdaQuery().in(CollUtil.isNotEmpty(ids), TreasureTransactionEntity::getId, ids));
        ExcelUtils.exportExcel(list, "银行流水交易信息数据", TreasureTransactionEntity.class);
    }

    /**
     * 导出关系图谱数据-查询银行流水交易信息列表
     */
    @Operation(summary = "导出关系图谱数据-查询银行流水交易信息列表")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/relation")
    public void exportGraphRelation(@RequestBody QueryRequestVO request) {
        String wrapper = getQueryWrapper(request);
        String shieldWrapper = "";
        if (request.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(request.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TransactionRelationGraphVO> list = transactionInfoService.selectGraphRelation(wrapper, shieldWrapper, request);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-关系图谱数据", TransactionRelationGraphVO.class);
    }

    /**
     * 导出银行流水交易信息列表-单笔大金额
     */
    @Operation(summary = "导出银行流水交易信息列表-单笔大金额")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/largeAmount/single")
    public void exportAllSingleLargeAmount(@RequestBody TreasureTransactionEntity transactionInfo) {
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TransactionLargeAmountVO> list = transactionInfoService.listQuerySingleLargeAmount(transactionInfo, shieldWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-单笔大金额", TransactionLargeAmountVO.class);
    }

    /**
     * 导出银行流水交易信息列表-时段大金额
     */
    @Operation(summary = "导出银行流水交易信息列表-时段大金额")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/largeAmount/multiple")
    public void exportAllMultipleLargeAmount(@RequestBody TreasureTransactionEntity transactionInfo) {
        if (ObjectUtil.isNull(transactionInfo.getIntervalDays())) {
            transactionInfo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TransactionLargeAmountVO> list = transactionInfoService.listQueryMultipleLargeAmount(transactionInfo, shieldWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-时段大金额", TransactionLargeAmountVO.class);
    }

    /**
     * 导出银行流水交易信息列表-时段大金额-更多详情
     */
    @Operation(summary = "导出银行流水交易信息列表-时段大金额-更多详情")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/largeAmount/more")
    public void exportAllMoreMultipleLargeAmount(@RequestBody TreasureTransactionEntity transactionInfo) {
        String shieldWrapper = "";
        if (transactionInfo.getEnableShield()) {
            shieldWrapper = treasureRuleFilterService.getFilterWrapper(transactionInfo.getCaseId(), TreasureFilterTypeEnum.SHIELD, false);
        }
        List<TransactionLargeAmountVO> list = transactionInfoService.listQuerySingleLargeAmount(transactionInfo, shieldWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-时段大金额-更多详情", TransactionLargeAmountVO.class);
    }

    /**
     * 导出银行流水交易信息列表-现金存取-列表查询
     */
    @Operation(summary = "导出银行流水交易信息列表-现金存取-列表查询")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/cashStorePay")
    public void exportCashStoreAndPaySummary(@RequestBody TransactionCashVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        String addressWrapper = null;
        if (StrUtil.isNotBlank(vo.getAddress())) {
            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
        }
        List<TransactionCashVO> list = transactionInfoService.listQueryCashStoreAndPaySummary(vo, null, cashWrapper, addressWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-现金存取", TransactionCashVO.class);
    }

    /**
     * 导出银行流水交易信息列表-现金存取-更多-列表查询
     */
    @Operation(summary = "导出银行流水交易信息列表-现金存取-更多-列表查询")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/cashStorePay/more")
    public void exportCashStoreAndPayMore(@RequestBody TransactionCashVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        String cashWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        String addressWrapper = null;
        if (StrUtil.isNotBlank(vo.getAddress())) {
            addressWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), vo.getAddress(), TreasureFilterTypeEnum.ADDRESS, true);
        }
        List<TreasureTransactionEntity> list = transactionInfoService.listQueryCashStoreAndPayMore(vo, null, cashWrapper, addressWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-现金存取-更多", TreasureTransactionEntity.class);
    }

    /**
     * 导出银行流水交易信息列表-共同交易-列表查询
     */
    @Operation(summary = "导出银行流水交易信息列表-共同交易-列表查询")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/jointTransaction")
    public void exportJointTransaction(@RequestBody TransactionJointVO vo) {
        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
        List<TransactionJointVO> list = transactionInfoService.listQueryJointTransactionSummary(vo, null, jointWrapper, null);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-共同交易", TransactionJointVO.class);
    }

    /**
     * 导出银行流水交易信息列表-共同交易-更多-列表查询
     */
    @Operation(summary = "导出银行流水交易信息列表-共同交易-更多-列表查询")
    @Log(title = "数据宝典-流水交易", businessType = BusinessType.EXPORT)
    @PostMapping("/export/jointTransaction/more")
    public void exportJointTransactionMore(@RequestBody TransactionJointVO vo) {
        String jointWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.JOINT_TRANSACTION, false);
        List<TreasureTransactionEntity> list = transactionInfoService.listQueryJointTransactionMore(vo, null, jointWrapper, null);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-共同交易-更多", TreasureTransactionEntity.class);
    }

    /**
     * 导出银行流水交易信息列表-重点消费（大额消费）-分页查询
     */
    @Operation(summary = "导出银行流水交易信息列表-重点消费（大额消费）-分页查询")
    @PostMapping("/export/largeScaleConsumption")
    public void exportLargeScaleConsumptionSummary(@RequestBody TransactionLargeScaleConsumptionVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        String largeScaleConsumptionWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LARGE_SCALE_CONSUMPTION, true);
        String resourceWrapper;
        if (ObjectUtil.equals(vo.getResourceType(), TreasureFilterTypeEnum.CASH.getCode())) {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        } else {
            resourceWrapper = TreasureConstants.TRANSFER_OTHER + treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.OTHER_TRANSFER, false);
        }
        List<TransactionLargeScaleConsumptionVO> list = transactionInfoService.listQueryLargeScaleConsumptionSummary(vo, null, largeScaleConsumptionWrapper, resourceWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-重点消费（大额消费）-资金来源为现金存入", TransactionLargeScaleConsumptionVO.class);
    }

    /**
     * 导出银行流水交易信息列表-重点消费（大额消费）-关系图谱
     */
    @Operation(summary = "导出银行流水交易信息列表-重点消费（大额消费）--关系图谱")
    @PostMapping("/export/largeScaleConsumption/relation")
    public void exportLargeScaleConsumptionGraphRelation(@RequestBody TransactionLargeScaleConsumptionVO vo) {
        if (ObjectUtil.isNull(vo.getIntervalDays())) {
            vo.setIntervalDays(TreasureConstants.DEFAULT_INTERVAL_DAYS);
        }
        String largeScaleConsumptionWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.LARGE_SCALE_CONSUMPTION, true);
        String resourceWrapper;
        if (ObjectUtil.equals(vo.getResourceType(), TreasureFilterTypeEnum.CASH.getCode())) {
            resourceWrapper = treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.CASH, true);
        } else {
            resourceWrapper = TreasureConstants.TRANSFER_OTHER + treasureRuleFilterService.getFilterWrapper(vo.getCaseId(), TreasureFilterTypeEnum.OTHER_TRANSFER, false);
        }
        List<TransactionLargeScaleConsumptionVO> list = transactionInfoService.selectQueryLargeScaleConsumptionGraphRelation(vo, null, largeScaleConsumptionWrapper, resourceWrapper);
        ExcelUtils.exportExcel(list, "银行流水交易信息数据-重点消费（大额消费）-关系图谱", TransactionLargeScaleConsumptionVO.class);
    }

    /**
     * 获取银行流水交易信息详细信息
     *
     * @param id 主键
     */
    @Operation(summary = "获取银行流水交易信息详细信息")
    @GetMapping(value = "/{id}")
    public Result<TreasureTransactionEntity> getInfo(@PathVariable("id") String id) {
        return Result.success(transactionInfoService.getById(id));
    }

    /**
     * 新增银行流水交易信息
     */
    @Operation(summary = "新增银行流水交易信息")
    @PostMapping("/add")
    public Result<Boolean> add(@Validated(AddGroup.class) @RequestBody TreasureTransactionEntity transactionInfo) {
        return Result.success(transactionInfoService.save(transactionInfo));
    }

    /**
     * 修改银行流水交易信息
     */
    @Operation(summary = "修改银行流水交易信息")
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody TreasureTransactionEntity transactionInfo) {
        return Result.success(transactionInfoService.updateById(transactionInfo));
    }

    /**
     * 删除银行流水交易信息
     *
     * @param ids 主键串
     */
    @Operation(summary = "分页查询")
    @GetMapping("/delete/{ids}")
    public Result<Boolean> delete(@PathVariable("ids") List<String> ids) {
        return Result.success(transactionInfoService.removeByIds(ids));
    }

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

    //根据文件id删除数据
    @Operation(summary = "根据文件id删除数据")
    @PostMapping("/deleteByFileId/{fileId}")
    public Result<?> deleteByFileId(@PathVariable("fileId") String fileId) {
        return Result.success(transactionInfoService.deleteByFileId(fileId));
    }

    /**
     * 根据caseId筛选出所有的名称、本方账号、本方卡号
     *
     * @param caseId
     * @return
     */
    @Operation(summary = "根据caseId筛选出所有的名称、本方账号、本方卡号")
    @GetMapping(value = "/choice/list/{caseId}")
    public Result<?> queryChoiceList(@PathVariable("caseId") String caseId) {
        ChoiceListVO choiceListVO = transactionInfoService.queryChoiceList(caseId);
        Map<String, ChoiceListVO> res = new HashMap<>();
        res.put("optionsData", choiceListVO);
        return Result.success(res);
    }


}
