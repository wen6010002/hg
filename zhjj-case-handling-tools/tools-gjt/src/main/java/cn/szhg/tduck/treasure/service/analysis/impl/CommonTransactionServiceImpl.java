package cn.szhg.tduck.treasure.service.analysis.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.tduck.common.constant.CacheConstants;
import cn.szhg.tduck.common.util.CaffeineUtils;
import cn.szhg.tduck.common.util.PageUtils;
import cn.szhg.tduck.framework.excel.util.ExcelUtils;
import cn.szhg.tduck.treasure.constants.enums.commonTransaction.NameType;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureTransactionEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import cn.szhg.tduck.treasure.service.TreasureTransactionService;
import cn.szhg.tduck.treasure.service.analysis.CommonTransactionService;
import cn.szhg.tduck.treasure.service.mange.TreasureRelationService;
import cn.szhg.tduck.treasure.vo.commonTrader.CommonTraderObject;
import cn.szhg.tduck.treasure.vo.commonTrader.TransactionJointVO;
import cn.szhg.tduck.util.GraphUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.graphstream.graph.Graph;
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

    private final TreasureRelationService treasureRelationService;

    private final CaffeineUtils caffeineUtils;

    private final ReentrantLock lock = new ReentrantLock();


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
            System.out.println("lock");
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
        }else{
            jointTransactionVoList.forEach(item->{
                item.buildGroupName();
                String groupName = item.getGroupName();
                if( !groupName.isEmpty()){
                    TreasureRelationEntity relationEntity = treasureRelationService.getOne(new LambdaQueryWrapper<TreasureRelationEntity>()
                            .eq(TreasureRelationEntity::getCaseId,vo.getCaseId())
                            .eq(TreasureRelationEntity::getGroupName,item.getGroupName()));
                    if(relationEntity!=null&&!StrUtil.isNotBlank(relationEntity.getRemarks())){
                        item.setRelation(relationEntity.getRelation()+"-"+relationEntity.getRemarks());
                    }
                    if(relationEntity!=null&&StrUtil.isBlank(relationEntity.getRemarks())){
                        item.setRelation(relationEntity.getRelation());
                    }
                }
            });
        }

        // 2. 开始按条件过滤
        List<TransactionJointVO> filteredList = jointTransactionVoList;

        if (CollectionUtil.isNotEmpty(vo.getNames())) {
            List<String> targetNames = vo.getNames();
            System.out.println("targetNames"+targetNames);
            filteredList = filteredList.stream()
                    .filter(item -> targetNames.contains(item.getName())
                            || targetNames.contains(item.getName2()))
                    .toList();
        }

        if (CollectionUtil.isNotEmpty(vo.getTradingCounterpartyNames())) {
            List<String> counterparties = vo.getTradingCounterpartyNames();
            filteredList = filteredList.stream()
                    .filter(item -> counterparties.contains(item.getTradingCounterpartyName()))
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
        List<TransactionJointVO> jointTransactionVoList = pageQueryJointTransactionSummary(null,vo).getRecords();
        ExcelUtils.exportExcel(jointTransactionVoList, "银行流水交易信息数据-共同交易", TransactionJointVO.class);
    }



    //todo 补充关系
    public List<TransactionJointVO> getTransactionJointVOS(TransactionJointVO vo) {
        List<TransactionJointVO> jointTransactionVoList;
        // 1. 查询交易数据
        List<TreasureTransactionEntity> treasureTransactionEntities = transactionInfoService.queryPublicGroupName(null, vo);
        // 2. 按 groupName 分组 key groupName Map<groupName, List<TreasureTransactionEntity>>
        Map<String, List<TreasureTransactionEntity>> groupMap = treasureTransactionEntities.stream()
                .collect(Collectors.groupingBy(TreasureTransactionEntity::getGroupName));

        // 3. 构建反向索引：Map<名称（对手或自己）, Set<对应的groupName>>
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
            // 对手的名称 张二
            String counterparty = entry.getKey();
            // group_name组合  张一_张二 张二_张三 张二_张四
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
                    jointTransactionVoList.add(dto);
                }
            }
        }
        return jointTransactionVoList;
    }

    @Override
    public Map<String, Object> listQueryJointTransactionGraph(TransactionJointVO vo) {
        if (Objects.isNull(vo) || Objects.isNull(vo.getNames()) || vo.getNames().size() < 2) {
            return Collections.emptyMap();
        }
        List<String> waypoints = vo.getNames();
        List<CommonTraderObject> list = getCommonTraderObjects(vo);

        // 构建图
        Graph graph = GraphUtil.generateGraph(list);
        //vo.setName(null);
        // 查找最短路径
        List<String> nShortestPaths = GraphUtil.findShortestPath(graph, waypoints);
        List<String> allNames = transactionInfoService.queryAllBenNames(vo.getCaseId());

        // 处理节点标签
        List<String> labeledPaths = nShortestPaths.stream().map(item -> {
            if (allNames.contains(item)) {
                return item + "（本）";
            } else {
                return item + "（共）";
            }
        }).toList();


        // 提取关系信息（去重）
        List<Map<String, String>> relations = list.stream()
                .filter(obj -> obj.getRelation() != null && !obj.getRelation().isEmpty())
                .map(obj -> {
                    Map<String, String> relationMap = new HashMap<>();
                    String from = obj.getName();
                    String to = obj.getName2();
                    if (from.compareTo(to) > 0) {
                        String temp = from;
                        from = to;
                        to = temp;
                    }
                    relationMap.put("from", from);
                    relationMap.put("to", to);
                    relationMap.put("relation", obj.getRelation());
                    return relationMap;
                })
                .distinct() // 如果需要去重可使用 distinct()
                .collect(Collectors.toList()); // 直接收集为 List


        Map<String, Object> result = new HashMap<>();
        result.put("paths", labeledPaths);
        result.put("relations", relations);

        return result;
    }

    private List<CommonTraderObject> getCommonTraderObjects(TransactionJointVO vo) {
        // 1.查询所有节点
        // 1.1 获取所有的本方交易集合
        List<CommonTraderObject> traderObject = transactionInfoService.getTraderObject(vo.getCaseId(),vo.getTradingTimeSlotStart(),vo.getTradingTimeSlotEnd());
        // 1.2 获取所有的共同交易对手交易集合
        vo.setNames(null);
        Page<TransactionJointVO> transactionJointVOJointPageVo = this.pageQueryJointTransactionSummary(null, vo);
        List<CommonTraderObject>  list = transactionJointVOJointPageVo.getRecords().stream().map(transactionJointVO -> {
            CommonTraderObject commonTraderObject = new CommonTraderObject();
            commonTraderObject.setName(transactionJointVO.getName());
            commonTraderObject.setName2(transactionJointVO.getName2());
            commonTraderObject.setRelation(transactionJointVO.getRelation());
            commonTraderObject.setTradingCounterpartyName(transactionJointVO.getTradingCounterpartyName());
            return commonTraderObject;
        }).collect(Collectors.toList());
        // 2.合并两个list
        list.addAll(traderObject);
        return list;
    }


    @Override
    public List<List<String>> graphMore(TransactionJointVO vo) {
        if (ObjectUtil.isNull(vo) || StrUtil.isBlank(vo.getName())) {
            return Collections.emptyList();
        }

        // 获取数据
        List<CommonTraderObject> allList = getCommonTraderObjects(vo);

        // 获取所有“本方”名称，转为 Set 提升查询效率
        Set<String> myNames = new HashSet<>(transactionInfoService.queryAllBenNames(vo.getCaseId()));

        // 筛选满足条件的数据
        return allList.parallelStream()
                .filter(obj ->
                        vo.getName().equals(obj.getName())
                        || vo.getName().equals(obj.getName2())
                        || vo.getName().equals(obj.getTradingCounterpartyName()))
                .map(obj -> buildNameList(obj, myNames))
                .filter(list -> !list.isEmpty()) // 可选：过滤掉空列表（如果允许空列表可省略）
                .collect(Collectors.toList());
    }

    // 提取为独立方法，便于复用和测试
    private List<String> buildNameList(CommonTraderObject obj, Set<String> myNames) {
        List<String> innerList = new ArrayList<>();

        innerList.add(obj.getName() + "（本）");
        String counterparty = obj.getTradingCounterpartyName();
        if (StrUtil.isNotBlank(counterparty)) {
            if (myNames.contains(counterparty)) {
                innerList.add(counterparty + "（本）");
            } else {
                innerList.add(counterparty + "（共）");
            }
        }
        innerList.add(obj.getName2() + "（本）");



        return innerList;
    }




    @Override
    public List<String> listPeople(String caseId, String keyword, NameType type) {
        List<String> allNames = new ArrayList<>();

        // 根据类型选择查询内容
        if (type == NameType.MYSELF || type == NameType.ALL) {
            // 查询本方名称
            List<String> myNames = transactionInfoService.queryAllBenNames(caseId);
            allNames.addAll(myNames);
        }

        if (type == NameType.OPPONENT || type == NameType.ALL) {
            // 查询交易对手名称
            List<TransactionJointVO> records = pageQueryJointTransactionSummary(null, new TransactionJointVO()).getRecords();
            List<String> opponentNames = records.parallelStream()
                    .map(TransactionJointVO::getTradingCounterpartyName)
                    .toList();
            allNames.addAll(opponentNames);
        }

        // 去重 + 匹配关键字 + 限制数量
        return allNames.stream()
                .distinct()
                .filter(name -> name.contains(keyword))
                .limit(20)
                .collect(Collectors.toList());
    }

}
