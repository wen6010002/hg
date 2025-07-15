package cn.szhg.tduck.treasure.service.analysis.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.service.analysis.CommonTransactionService;
import cn.szhg.tduck.treasure.vo.commonTrader.CommonTraderObject;
import cn.szhg.tduck.treasure.vo.commonTrader.TransactionJointVO;
import cn.szhg.tduck.util.GraphUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommonTransactionServiceImpl implements CommonTransactionService {

    private final TreasureTransactionService transactionInfoService;

    private final CaffeineUtils caffeineUtils;


    @Override
    @SuppressWarnings("unchecked")
    public Page<TransactionJointVO> pageQueryJointTransactionSummary(Page<TransactionJointVO> page, TransactionJointVO vo) {
        if (ObjectUtil.isEmpty(vo)) {
            return new Page<>();
        }
        String cacheKey = CacheConstants.JOINT_TRANSACTION_CACHE_KEY + vo.getCaseId();
        // 1. 先尝试从缓存获取数据
        List<TransactionJointVO> jointTransactionVoList = (List<TransactionJointVO>) caffeineUtils.get(cacheKey);

        if (CollectionUtil.isEmpty(jointTransactionVoList)) {
            ReentrantLock lock = new ReentrantLock();
            lock.lock();
            try {
                // 再次检查缓存是否被其他线程加载
                jointTransactionVoList = (List<TransactionJointVO>) caffeineUtils.get(cacheKey);
                if (CollectionUtil.isEmpty(jointTransactionVoList)) {
                    jointTransactionVoList = this.getTransactionJointVOS(vo);
                    if (CollectionUtil.isNotEmpty(jointTransactionVoList)) {
                        caffeineUtils.put(cacheKey, jointTransactionVoList);
                    }
                }
            } finally {
                lock.unlock();
            }
        }

        if (CollectionUtil.isEmpty(jointTransactionVoList)) {
            return new Page<>();
        }

        // 2. 开始按条件过滤
        List<TransactionJointVO> filteredList = jointTransactionVoList;

        if (StrUtil.isNotBlank(vo.getName())) {
            String targetName = vo.getName();
            filteredList = filteredList.stream()
                    .filter(item -> !StrUtil.equals(item.getName(), targetName)
                            && !StrUtil.equals(item.getName2(), targetName))
                    .toList();
        }

        if (StrUtil.isNotBlank(vo.getTradingCounterpartyName())) {
            String counterparty = vo.getTradingCounterpartyName();
            filteredList = filteredList.stream()
                    .filter(item -> !StrUtil.equals(item.getTradingCounterpartyName(), counterparty))
                    .toList();
        }

        if (ObjectUtil.isNotNull(vo.getTradeCount())) {
            Long tradeCount = vo.getTradeCount();
            filteredList = filteredList.stream()
                    .filter(item -> item.getTradeCount().compareTo(tradeCount) >= 0)
                    .toList();
        }

        if (ObjectUtil.isNotNull(vo.getTradeSumAmount())) {
            BigDecimal tradeSumAmount = vo.getTradeSumAmount();
            filteredList = filteredList.stream()
                    .filter(item -> item.getTradeSumAmount().compareTo(tradeSumAmount) >= 0)
                    .toList();
        }

        if (ObjectUtil.isNotNull(vo.getTradingTimeSlotStart()) || ObjectUtil.isNotNull(vo.getTradingTimeSlotEnd())) {
            LocalDateTime start = vo.getTradingTimeSlotStart();
            LocalDateTime end = vo.getTradingTimeSlotEnd();

            final LocalDateTime finalStart = start;
            final LocalDateTime finalEnd = end;

            filteredList = filteredList.stream()
                    .filter(item -> {
                        LocalDateTime tradeTime = item.getTradingTimeSlotStart(); // 修正字段名
                        if (tradeTime == null) return false;

                        boolean afterStart = true;
                        boolean beforeEnd = true;

                        if (finalStart != null) {
                            afterStart = !tradeTime.isBefore(finalStart);
                        }
                        if (finalEnd != null) {
                            beforeEnd = !tradeTime.isAfter(finalEnd);
                        }

                        return afterStart && beforeEnd;
                    })
                    .toList();
        }

        // 3. 分页处理
        return buildPagedResult(filteredList, page);
    }

    @Override
    public Page<TreasureTransactionEntity> pageQueryJointTransactionMore(Page<TreasureTransactionEntity> page, TransactionJointVO vo) {
        if (vo.getParams() == null && ObjectUtil.isNotNull(page)){
            PageUtils.setPageOrderByParams(page, vo.getParams());
        }
        List<TreasureTransactionEntity> treasureTransactionEntities = transactionInfoService.queryPublicGroupName(page,vo);
        page.setRecords(treasureTransactionEntities);
        return page;
    }

    private Page<TransactionJointVO> buildPagedResult(List<TransactionJointVO> list, Page<TransactionJointVO> page) {
        if (page == null) {
            //list, list.size(), 0L, 0L, 0L
            return new Page<TransactionJointVO>().setTotal(list.size()).setRecords(list);
        }

        PageUtils.setPageOrderByParams(page, null); // 或传入具体参数

        int total = list.size();
        long startIndex = (page.getCurrent() - 1) * page.getSize();
        if (startIndex >= total) {
            //Collections.emptyList(), total, page.getSize(), page.getCurrent(), page.getPages()
            page.setRecords(Collections.emptyList()).setSize(page.getSize()).setPages(page.getPages()).setTotal( total).setCurrent(page.getCurrent());
            return page;
        }

        List<TransactionJointVO> pagedList = list.stream()
                .skip(startIndex)
                .limit(page.getSize())
                .toList();

        page.setRecords(pagedList).setTotal(total).setSize(page.getSize()).setPages(page.getPages()).setCurrent(page.getCurrent());
        return page;
    }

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
    public List<TransactionJointVO> getTransactionJointVOS(TransactionJointVO vo) {
        List<TransactionJointVO> jointTransactionVoList;
        // 1. 获取屏蔽规则 & 查询交易数据
        List<TreasureTransactionEntity> treasureTransactionEntities = transactionInfoService.queryPublicGroupName(null, vo);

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
            // 对手
            String counterparty = entry.getKey();
            // group_name组合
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
                    //dto.setTradingCounterpartyName(counterparty+"(共)");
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

    @Override
    public List<CommonTraderObject> listQueryJointTransactionGraph(TransactionJointVO vo) {
        if (Objects.isNull(vo ) || Objects.isNull(vo.getNames()) || vo.getNames().size() <2){
            return null;
        }
        List<CommonTraderObject> list = getCommonTraderObjects(vo);
        // 3.构建图
        Graph graph = GraphUtil.generateGraph(list);
        // 赛选路线
        List<String> nShortestPaths = GraphUtil.findShortestPath(graph, vo.getNames());
        // 过滤剩下的节点
        list =
                list.stream().filter(
                        commonTraderObject ->
                                nShortestPaths.contains(commonTraderObject.getName())
                                        || nShortestPaths.contains(commonTraderObject.getName2())
                                        || nShortestPaths.contains(commonTraderObject.getTradingCounterpartyName())
                ).toList();

        return list;
    }
    private List<CommonTraderObject> getCommonTraderObjects(TransactionJointVO vo) {
        // 1.查询所有节点
        // 1.1 获取所有的本方交易集合
        List<CommonTraderObject> traderObject = transactionInfoService.getTraderObject(vo.getCaseId());
        // 1.2 获取所有的共同交易对手交易集合
        Page<TransactionJointVO> transactionJointVOJointPageVo = this.pageQueryJointTransactionSummary(null, vo);
        List<CommonTraderObject>  list = transactionJointVOJointPageVo.getRecords().stream().map(transactionJointVO -> {
            CommonTraderObject commonTraderObject = new CommonTraderObject();
            commonTraderObject.setName(transactionJointVO.getName());
            commonTraderObject.setName2(transactionJointVO.getName2());
            commonTraderObject.setTradingCounterpartyName(transactionJointVO.getTradingCounterpartyName());
            return commonTraderObject;
        }).collect(Collectors.toList());
        // 2.合并两个list
        list.addAll(traderObject);
        return list;
    }


    @Override
    public List<CommonTraderObject> graphMore(TransactionJointVO vo) {
        if (ObjectUtil.isNull(vo)||StrUtil.isBlank(vo.getName())) {
            return Collections.emptyList(); // 建议返回空列表而不是 null
        }
        //1.获取缓存中的数据
        List<CommonTraderObject> allList = getCommonTraderObjects(vo);
        //2.赛选数据name或name2为传进来的name（找一层相关的节点，直到找到一个本方为止）
        return allList.parallelStream().filter(
                commonTraderObject -> vo.getName().equals(commonTraderObject.getName()) || vo.getName().equals(commonTraderObject.getName2())
        ).toList();
    }




    @Override
    public List<String> listPeople(String caseId, String keyword) {
        // 1. 获取本方名称
        LambdaQueryWrapper<TreasureTransactionEntity> queryWrapper = Wrappers.lambdaQuery(TreasureTransactionEntity.class)
                .eq(TreasureTransactionEntity::getCaseId, caseId)
                .eq(TreasureTransactionEntity::getDelFlag, 0)
                .select(TreasureTransactionEntity::getName);

        List<String> allNames = transactionInfoService.list(queryWrapper).stream()
                .map(TreasureTransactionEntity::getName)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toList());

        // 2. 获取交易对手名称
        List<TransactionJointVO> records = pageQueryJointTransactionSummary(null, new TransactionJointVO()).getRecords();

        Optional.ofNullable(records).ifPresent(list -> list.forEach(r -> {
            String counterPartyName = r.getTradingCounterpartyName();
            if (StrUtil.isNotBlank(counterPartyName)) {
                allNames.add(counterPartyName);
            }
        }));

        // 3. 去重 + 匹配关键字 + 限制数量
        List<String> matchedNames = allNames.stream()
                .distinct()
                .filter(name -> name.contains(keyword))
                .limit(20)
                .collect(Collectors.toList());

        return matchedNames;
    }


}
