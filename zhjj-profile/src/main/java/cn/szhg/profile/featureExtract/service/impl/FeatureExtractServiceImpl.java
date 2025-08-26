package cn.szhg.profile.featureExtract.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.szhg.profile.featureExtract.domain.dto.*;
import cn.szhg.profile.featureExtract.domain.entity.ConsistencyFilterType;
import cn.szhg.profile.featureExtract.domain.entity.FieldMapping;
import cn.szhg.profile.featureExtract.domain.entity.InspectionRequest;
import cn.szhg.profile.featureExtract.domain.entity.RiskRequest;
import cn.szhg.profile.featureExtract.infrastructure.mysql.mapper.FeatureExtractMapper;
import cn.szhg.profile.featureExtract.service.FeatureExtractService;
import cn.szhg.profile.featureExtract.utils.rowToStringListUtil;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import cn.szhg.profile.featureExtract.domain.constant.FeatureExtractConstant;


/**
 * 特征分析-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class FeatureExtractServiceImpl implements FeatureExtractService {

    private final FeatureExtractMapper featureExtractMapper;

    @Override
    public InspectionResultDTO getInspectionData(InspectionRequest request) {
        //根据xParam属性设置参数
        xParamSetter(request);

        //根据personType属性设置参数1
        personTypeSetter1(request);

        // 查询
        List<InspectionDataDTO> data = featureExtractMapper.selectInspectionData(request);

        // 设置时间，生成 time 字符串
        enrichTimeFields(data, InspectionDataDTO::getPTime, InspectionDataDTO::setTime, request.getAgg_time_size());

        // 处理商品前缀 G_NO
        extractGNoPrefix(data, InspectionDataDTO::getCodeTs, InspectionDataDTO::setGNo, request.getGoods_prefix());

        // 去重 ENTRY_ID + G_NO
        List<InspectionDataDTO> deduped = distinctBy(data, row -> row.getEntryId() + "_" + row.getGNo());

        // 聚合计数：time, xCode, G_NO
        groupCountAndSet(deduped, r -> r.getTime() + "_" + r.getXCode() + "_" + r.getGNo(), InspectionDataDTO::setResTotal);

        // 构造结果
        InspectionResultDTO result = new InspectionResultDTO();
        List<List<String>> dataSet = new ArrayList<>();
        dataSet.add(new ArrayList<>(FeatureExtractConstant.INSPECTION_COLUMN_HEADERS));
        //添加表头对应的数据
        deduped.forEach(row -> dataSet.add(rowToStringListUtil.rowToStringList(row)));
        result.setDataSet(dataSet);
        // 设置坐标轴（去重、排序）
        result.setXAxis(deduped.stream().map(InspectionDataDTO::getXName).distinct().toList());
        result.setYAxis(deduped.stream().map(InspectionDataDTO::getGName).distinct().toList());
        result.setZAxis(deduped.stream().map(InspectionDataDTO::getTime).sorted().distinct().toList());
        result.setMaxNum(deduped.stream().mapToLong(InspectionDataDTO::getResTotal).max().orElse(0));
        return result;
    }

    @Override
    public InspectionResultDTO getExaminationData(InspectionRequest request) {
        //根据xParam属性设置参数
        xParamSetter(request);

        // 2. 查询数据
        List<ExaminationDataDTO> data = featureExtractMapper.getReviewData(request);

        // 过滤离散值：按 xCode + ENTRY_ID 分组，保留条目数 > filterDiscrete 的
        filterByGroupCount(data, ExaminationDataDTO::getXCode, ExaminationDataDTO::getEntryId, request.getFilter_discrete());

        // 设置时间，生成 time 字符串
        enrichTimeFields(data, ExaminationDataDTO::getPTime, ExaminationDataDTO::setTime, request.getAgg_time_size());

        // 每个 ENTRY_ID 只保留一条（去重）
        List<ExaminationDataDTO> deduped = distinctBy(data, ExaminationDataDTO::getEntryId);

        // 统计审单次数：按 time + xCode 分组计数
        groupCountAndSet(deduped, r -> r.getTime() + "_" + r.getXCode(), ExaminationDataDTO::setResTotal);

        //构造结果
        InspectionResultDTO result = new InspectionResultDTO();
        List<List<String>> dataSet = new ArrayList<>();
        // 添加表头
        dataSet.add(FeatureExtractConstant.EXAMINATION_COLUMN_HEADERS);
        //添加表头对应的数据
        deduped.forEach(row -> dataSet.add(rowToStringListUtil.rowToStringList(row)));
        result.setDataSet(dataSet);
        result.setMaxNum(deduped.stream().mapToLong(ExaminationDataDTO::getResTotal).max().orElse(0));
        result.setXAxis(deduped.stream().map(ExaminationDataDTO::getXName).distinct().toList());
        result.setYAxis(deduped.stream().map(ExaminationDataDTO::getTime).distinct().sorted().toList());
        result.setZAxis(deduped.stream().map(ExaminationDataDTO::getResTotal).distinct().sorted(Collections.reverseOrder()).map(String::valueOf).toList());
        return result;
    }

    @Override
    public InspectionResultDTO getAuditionData(InspectionRequest request) {
        //根据personType属性设置参数2
        personTypeSetter2(request);

        // 查询数据
        List<CheckDataDTO> data = featureExtractMapper.getCheckData(request);

        // 审批结果一致性过滤
        String resultType = request.getResult_type();
        Optional<Predicate<CheckDataDTO>> predicateOpt = ConsistencyFilterType
                .fromDescription(resultType)
                .map(ConsistencyFilterType::predicate);

        if (predicateOpt.isPresent()) {
            data = data.stream().filter(predicateOpt.get()).toList();
        }

        // 设置时间，生成 time 字符串
        enrichTimeFields(data, CheckDataDTO::getPTime, CheckDataDTO::setTime, request.getAgg_time_size());

        // 处理商品前缀 G_NO
        extractGNoPrefix(data, CheckDataDTO::getCodeTs, CheckDataDTO::setGNo, request.getGoods_prefix());

        // 后处理：去重 ENTRY_ID + G_NO, 只保留一条（取第一条）
        List<CheckDataDTO> uniqueDf = distinctBy(data, row -> row.getEntryId() + "_" + row.getGNo());

        // 分组统计：time + G_NO → ENTRY_ID 数量
        groupCountAndSet(uniqueDf, r -> r.getTime() + "_" + r.getGNo(), CheckDataDTO::setResTotal);

        //构造结果
        InspectionResultDTO result = new InspectionResultDTO();
        List<List<String>> dataSet = new ArrayList<>();
        // 添加表头
        dataSet.add(FeatureExtractConstant.AUDITION_COLUMN_HEADERS);
        uniqueDf.forEach(row -> dataSet.add(rowToStringListUtil.rowToStringList(row)));
        result.setDataSet(dataSet);
        result.setXAxis(uniqueDf.stream().map(CheckDataDTO::getGName).distinct().collect(Collectors.toList()));
        result.setYAxis(uniqueDf.stream().map(CheckDataDTO::getTime).distinct().sorted().toList());
        result.setZAxis(uniqueDf.stream().map(CheckDataDTO::getResTotal).distinct().sorted().map(String::valueOf).collect(Collectors.toList()));
        result.setMaxNum(uniqueDf.stream().map(CheckDataDTO::getResTotal).max(Long::compareTo).orElse(0L));
        return result;
    }

    @Override
    public InspectionResultDTO getInspectionRank(InspectionRequest request) {
        //根据xParam属性设置参数
        xParamSetter(request);

        //根据personType属性设置参数
        personTypeSetter1(request);

        //设置下一年nextYear
        request.setNextYear(getAddYear(request.getBeginTime()));

        // Step 1: 先查出符合条件的 ENTRY_ID
        List<String> entryIds = featureExtractMapper.getEntryIds(request);

        // Step 2: 查询主数据 + JOIN head_list WHERE ENTRY_ID IN (:entryIds)
        request.setEntryIds(entryIds);
        List<MainAndGoodsDTO> data = featureExtractMapper.getMainAndGoods(request);

        // 过滤离散值：按 xCode + ENTRY_ID 分组，保留组内数量 > filter_discrete 的
        filterByGroupCount(data, MainAndGoodsDTO::getXCode, MainAndGoodsDTO::getEntryId, request.getFilter_discrete());

        // 设置时间，生成 time 字符串
        enrichTimeFields(data, MainAndGoodsDTO::getPTime, MainAndGoodsDTO::setTime, request.getAgg_time_size());

        // 处理商品前缀 G_NO
        extractGNoPrefix(data, MainAndGoodsDTO::getCodeTs, MainAndGoodsDTO::setGNo, request.getGoods_prefix());

        // 后处理：去重 ENTRY_ID + G_NO, 只保留一条（取第一条）
        List<MainAndGoodsDTO> uniqueDf = distinctBy(data, row -> row.getEntryId() + "_" + row.getGNo());

        // 统计查验次数：pCode + time + xCode + G_NO → inspecNum
        groupCountAndSet(uniqueDf, row -> row.getPCode() + "_" + row.getTime() + "_" + row.getXCode() + "_" + row.getGNo(), MainAndGoodsDTO::setInspecNum);

        // 统计查获次数：MAN_RESULT_TOTAL == 1
        List<MainAndGoodsDTO> veriList = uniqueDf.stream()
                .filter(row -> "1".equals(String.valueOf(row.getManResultTotal())))
                .toList();

        Map<String, Long> veriCount = veriList.stream()
                .collect(Collectors.groupingBy(
                        row -> row.getPCode() + "_" +
                                row.getTime() + "_" +
                                row.getXCode() + "_" +
                                row.getGNo(),
                        Collectors.counting()
                ));

        // 合并统计结果
        uniqueDf.forEach(row -> {
            String inspecKey = row.getPCode() + "_" +
                    row.getTime() + "_" +
                    row.getXCode() + "_" +
                    row.getGNo();

            Long inspecNum = row.getInspecNum();
            Long veriNum = veriCount.getOrDefault(inspecKey, 0L);
            double veriRate = inspecNum > 0 ? (double) veriNum / inspecNum : 0.0;
            row.setVeriNum(veriNum);
            row.setVeriRate(veriRate);
        });

        // 去重（最终数据）
        List<MainAndGoodsDTO> finalDf = uniqueDf.stream().distinct().toList();

        //构造结果
        InspectionResultDTO result = new InspectionResultDTO();
        // 添加表头
        List<List<String>> dataSet = new ArrayList<>();
        dataSet.add(FeatureExtractConstant.INSPECTION_RANK_COLUMN_HEADERS);
        finalDf.forEach(row -> dataSet.add(rowToStringListUtil.rowToStringList(row)));
        result.setDataSet(dataSet);
        result.setXAxis(finalDf.stream().map(MainAndGoodsDTO::getXName).distinct().toList());
        result.setYAxis(finalDf.stream().map(MainAndGoodsDTO::getGName).distinct().toList());
        result.setZAxis(finalDf.stream().map(MainAndGoodsDTO::getTime).distinct().sorted().toList());
        result.setMaxNum(finalDf.stream().map(MainAndGoodsDTO::getInspecNum).max(Long::compareTo).orElse(0L));
        return result;
    }

    @Override
    public InspectionResultDTO getExaminationRank(InspectionRequest request) {
        //根据xParam属性设置参数
        xParamSetter(request);

        //设置下一年nextYear
        request.setNextYear(getAddYear(request.getBeginTime()));

        // 执行 JOIN 查询
        List<AuditCapabilityDataDTO> df = featureExtractMapper.getAuditCapabilityData(request);

        // 过滤离散值：按 xCode + ENTRY_ID 分组，保留数量 > threshold 的
        filterByGroupCount(df, AuditCapabilityDataDTO::getXCode, AuditCapabilityDataDTO::getEntryId, request.getFilter_discrete());

        // 设置时间，生成 time 字符串
        enrichTimeFields(df, AuditCapabilityDataDTO::getPTime, AuditCapabilityDataDTO::setTime, request.getAgg_time_size());

        // 处理商品前缀 G_NO
        extractGNoPrefix(df, AuditCapabilityDataDTO::getCodeTs, AuditCapabilityDataDTO::setGNo, request.getGoods_prefix());

        // 后处理：去重 ENTRY_ID + G_NO, 只保留一条（取第一条）
        List<AuditCapabilityDataDTO> uniqueDf = distinctBy(df, row -> row.getEntryId() + "_" + row.getGNo());

        // 统计审单次数：PROC_ER + time + xCode + G_NO
        groupCountAndSet(uniqueDf, row -> row.getProcEr() + "_" + row.getTime() + "_" + row.getXCode() + "_" + row.getGNo(), AuditCapabilityDataDTO::setExamNum);


        // 构造结果
        InspectionResultDTO result = new InspectionResultDTO();
        List<List<String>> dataSet = new ArrayList<>();
        dataSet.add(FeatureExtractConstant.EXAMINATION_RANK_COLUMN_HEADERS);
        uniqueDf.forEach(row -> dataSet.add(rowToStringListUtil.rowToStringList(row)));
        result.setDataSet(dataSet);
        result.setXAxis(uniqueDf.stream().map(AuditCapabilityDataDTO::getXName).filter(Objects::nonNull).distinct().toList());
        result.setYAxis(uniqueDf.stream().map(AuditCapabilityDataDTO::getGName).filter(Objects::nonNull).distinct().toList());
        result.setZAxis(uniqueDf.stream().map(AuditCapabilityDataDTO::getTime).distinct().sorted().toList());
        result.setMaxNum(uniqueDf.stream().mapToLong(AuditCapabilityDataDTO::getExamNum).max().orElse(0));
        return result;
    }

    @Override
    public InspectionResultDTO getAuditionRank(InspectionRequest request) {
        //根据xParam属性设置参数
        xParamSetter(request);
        //根据personType属性设置参数2
        personTypeSetter2(request);

        //设置下一年nextYear
        request.setNextYear(getAddYear(request.getBeginTime()));

        List<ImageAuditDataDTO> df = featureExtractMapper.getImageAuditData(request);

        // 过滤离散值：按 xCode + ENTRY_ID 分组，保留数量 > threshold
        filterByGroupCount(df, ImageAuditDataDTO::getXCode, ImageAuditDataDTO::getEntryId, request.getFilter_discrete());

        // 设置时间，生成 time 字符串
        enrichTimeFields(df, ImageAuditDataDTO::getPTime, ImageAuditDataDTO::setTime, request.getAgg_time_size());

        // 处理商品前缀 G_NO
        extractGNoPrefix(df, ImageAuditDataDTO::getCodeTs, ImageAuditDataDTO::setGNo, request.getGoods_prefix());

        // 去重：每个 ENTRY_ID + G_NO 保留第一条
        List<ImageAuditDataDTO> uniqueDf = distinctBy(df, raw -> raw.getEntryId() + "_" + raw.getGNo());

        // 统计审像次数：pCode + time + xCode + G_NO
        groupCountAndSet(uniqueDf, row -> row.getPCode() + "_" + row.getTime() + "_" + row.getXCode() + "_" + row.getGNo(), ImageAuditDataDTO::setAudiNum);

        // 统计异常次数
        Map<String, Long> audiErrorNumMap = uniqueDf.stream()
                .filter(row -> {
                    String r1 = row.getCheckFirstResult();
                    String r2 = row.getCheckSecondResult();
                    String r3 = row.getCheckChiefResult();
                    return "发现异常".equals(r1) || "发现异常".equals(r2) || "发现异常".equals(r3);
                })
                .collect(Collectors.groupingBy(
                        row -> row.getPCode() + "_" +
                                row.getTime() + "_" +
                                row.getXCode() + "_" +
                                row.getGNo(),
                        Collectors.counting()
                ));

        // 8. 合并统计结果
        uniqueDf.forEach(row -> {
            String key = row.getPCode() + "_" +
                    row.getTime() + "_" +
                    row.getXCode() + "_" +
                    row.getGNo();

            long audiNum = row.getAudiNum();
            long audiErrorNum = audiErrorNumMap.getOrDefault(key, 0L);
            double audiRate = audiNum > 0 ? (double) audiErrorNum / audiNum : 0.0;
            row.setAudiErrorNum(audiErrorNum);
            row.setAudiRate(audiRate);
        });

        // 构造结果
        InspectionResultDTO result = new InspectionResultDTO();
        List<List<String>> dataSet = new ArrayList<>();
        dataSet.add(FeatureExtractConstant.AUDITION_RANK_COLUMN_HEADERS);
        uniqueDf.forEach(row -> dataSet.add(rowToStringListUtil.rowToStringList(row)));
        result.setDataSet(dataSet);
        result.setXAxis(uniqueDf.stream().map(ImageAuditDataDTO::getXName).distinct().toList());
        result.setYAxis(uniqueDf.stream().map(ImageAuditDataDTO::getGName).distinct().toList());
        result.setZAxis(uniqueDf.stream().map(ImageAuditDataDTO::getTime).distinct().sorted().toList());
        result.setMaxNum(uniqueDf.stream().mapToLong(ImageAuditDataDTO::getAudiNum).max().orElse(0));
        return result;
    }

    /**
     * 设置下一年nextYear
     */
    private String getAddYear(LocalDate beginTime) {
        return beginTime == null ? "" : String.valueOf(beginTime.getYear() + 1);
    }

    /**
     * 聚合计数：time, xCode, G_NO
     */
    public static <T> void groupCountAndSet(
            List<T> list,
            Function<T, String> keyExtractor,
            java.util.function.BiConsumer<T, Long> countSetter) {

        if (list == null || list.isEmpty()) return;

        // 分组计数
        Map<String, Long> countMap = list.stream()
                .collect(Collectors.groupingBy(keyExtractor, Collectors.counting()));

        // 回填计数
        list.forEach(item -> {
            String key = keyExtractor.apply(item);
            Long count = countMap.get(key);
            countSetter.accept(item, count);
        });
    }


    /**
     * 从 codeTs 提取 gNo 前缀，长度由 goodsPrefix 决定，默认 4
     */
    public static <T> void extractGNoPrefix(
            List<T> dataList,
            Function<T, String> codeTsGetter,
            BiConsumer<T, String> gNoSetter,
            Integer goodsPrefix) {

        int prefixLen = goodsPrefix != null ? goodsPrefix : 4;

        for (T row : dataList) {
            String codeTs = codeTsGetter.apply(row);

            if (codeTs == null || codeTs.length() < prefixLen) {
                codeTs = String.format("%-" + prefixLen + "s", codeTs == null ? "" : codeTs)
                        .replace(' ', '0');
            }

            String gNo = codeTs.substring(0, Math.min(prefixLen, codeTs.length()));
            gNoSetter.accept(row, gNo);
        }
    }

    /**
     * 去重 ENTRY_ID + G_NO
     */
    private  <T> List<T> distinctBy(List<T> list, Function<T, String> keyExtractor) {
        Map<String, T> seen = new LinkedHashMap<>();
        for (T item : list) {
            String key = keyExtractor.apply(item);
            if (!seen.containsKey(key)) {
                seen.put(key, item);
            }
        }
        return new ArrayList<>(seen.values());
    }

    /**
     * 根据personType属性设置参数1
     */
    private void personTypeSetter1(InspectionRequest request) {
        String personType = request.getPerson_type();
        if (StrUtil.isNotBlank(personType)) {
            FieldMapping mapping = FeatureExtractConstant.P_FIELD_MAPPING.get(personType);
            if (mapping != null) {
                request.setPCode(mapping.getCodeField());
                request.setPName(mapping.getNameField());
                request.setPTime(mapping.getTimeField());
                request.setPDeptCode(mapping.getDeptCodeField());
                request.setPDeptName(mapping.getDeptNameField());
            }
        }
    }

    /**
     * 根据xParam属性设置参数
     */
    private void xParamSetter(InspectionRequest request) {
        String xParam = request.getXParam();
        if (StrUtil.isNotBlank(xParam)) {
            FieldMapping mapping = FeatureExtractConstant.X_FIELD_MAPPING.get(xParam);
            if (mapping != null) {
                request.setXCode(mapping.getCodeField());
                request.setXName(mapping.getNameField());
            }
        }
    }

    /**
     * 设置时间，生成 time 字符串
     */
    public static <T> void enrichTimeFields(
            List<T> dataList,
            Function<T, LocalDate> pTimeGetter,
            BiConsumer<T, String> timeSetter,
            String aggTimeSize) {

        for (T row : dataList) {
            LocalDate pTime = pTimeGetter.apply(row);
            if (pTime != null) {
                String year = String.valueOf(pTime.getYear());
                String month = String.format("%02d", pTime.getMonthValue());
                String day = String.format("%02d", pTime.getDayOfMonth());

                String time = "month".equals(aggTimeSize) ?
                        year + "-" + month :
                        year + "-" + month + "-" + day;
                timeSetter.accept(row, time);
            }
        }
    }

    /**
     * 根据personType属性设置参数2
     */
    private void personTypeSetter2(InspectionRequest request) {
        String personType = request.getPerson_type();
        if (StrUtil.isNotBlank(personType)) {
            FieldMapping mapping = FeatureExtractConstant.PERSON_TYPE_MAP.get(personType);
            if (mapping != null) {
                request.setPCode(mapping.getCodeField());
                request.setPTime(mapping.getTimeField());
                request.setPResult(mapping.getResult());
            }
        }
    }

    /**
     * 过滤离散值：按 xCode + ENTRY_ID 分组，保留条目数 > filterDiscrete 的
     */
    public <T> void filterByGroupCount(
            List<T> list,
            Function<T, String> xCodeGetter,
            Function<T, String> entryIdGetter,
            Integer threshold) {

        if (list == null || list.isEmpty()) return;

        int actualThreshold = threshold != null ? threshold : 1;

        // 1. 按 xCode + entryId 分组
        Map<String, List<T>> grouped = list.stream()
                .collect(Collectors.groupingBy(
                        item -> xCodeGetter.apply(item) + "_" + entryIdGetter.apply(item)
                ));

        // 2. 提取满足数量 > threshold 的 entryId
        Set<String> validEntryIds = grouped.values().stream()
                .filter(group -> group.size() > actualThreshold)
                .flatMap(group -> group.stream().map(entryIdGetter))
                .collect(Collectors.toSet());

        // 3. 移除不在 validEntryIds 中的记录
        list.removeIf(item -> !validEntryIds.contains(entryIdGetter.apply(item)));
    }

    @Override
    public List<Map<String, String>> getTensorParams(String modelType) {
        String CONFIG_DIR = "tensor-config/";
        // todo 要文件
        Properties modelMapping = new Properties();
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream("model_mapping.properties")) {
            modelMapping.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load model_mapping.properties", e);
        }
        String xmlPath = modelMapping.getProperty(modelType);
        if (xmlPath == null || xmlPath.isEmpty()) {
            System.out.println("张量检测页面获取参数失败，参数为: " + modelType);
            return Collections.emptyList();
        }

        try (InputStream is = getClass().getClassLoader().getResourceAsStream(xmlPath)) {
            if (is == null) {
                System.out.println("找不到文件: " + xmlPath);
                return Collections.emptyList();
            }

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(is);
            doc.getDocumentElement().normalize();

            List<Map<String, String>> params = new ArrayList<>();
            NodeList items = doc.getElementsByTagName("item");

            for (int i = 0; i < items.getLength(); i++) {
                Node node = items.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;
                    String value = getElementText(element, "value");
                    String key = getElementText(element, "key");

                    if (value != null && !value.equals("ENTRY_ID")) {
                        Map<String, String> param = new HashMap<>();
                        param.put("key", key);
                        param.put("value", value);
                        params.add(param);
                    }
                }
            }
            return params;
        } catch (Exception e) {
            System.out.println("解析 " + xmlPath + " 失败！");
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public InspectionResultDTO getTensorData(RiskRequest req) {
        // 2. 构建 CSV 路径
        String basePath;
        // todo 要文件
        if ("dcube".equals(req.getAlgorithm_type())) {
            basePath = "/home/hugo/zhangzhaofen/dcube/dcube_output_" + req.getModel_type();
        } else if ("mbiz".equals(req.getAlgorithm_type())) {
            basePath = "/home/hugo/zhangzhaofen/mbiz/mbiz_output_" + req.getModel_type();
        } else if ("mzoom".equals(req.getAlgorithm_type())) {
            basePath = "/home/hugo/zhangzhaofen/mzoom/mzoom_output_" + req.getModel_type();
        } else {
            System.out.println("algorithm_type 无法解析: " + req.getAlgorithm_type());
            return emptyResult();
        }

        String csvFile = basePath + "/result_" + req.getTopk() + ".csv";

        // 3. 读取 CSV
        List<String> requiredCols = Arrays.asList(req.getXParam(), req.getYParam(), req.getZParam(), "ENTRY_ID");
        List<Map<String, String>> df = readCsv(csvFile, requiredCols);

        if (df.isEmpty()) {
            System.out.println("CSV 读取为空: " + csvFile);
            return emptyResult();
        }
        LocalDate beginTime = req.getBeginTime();
        LocalDate endTime = req.getEndTime();
        // 4. 时间过滤
        if (beginTime != null && endTime != null) {
            try {
                int modelType = req.getModel_type();
                String timeCol;
                if (modelType >= 1 && modelType <= 7) {
                    timeCol = modelType == 6 ? "PROC_TIME" : "APE_TIME";
                } else {
                    timeCol = "";
                }
                String bMonth = beginTime.format(DateTimeFormatter.ofPattern("yyyyMM"));
                String eMonth = endTime.format(DateTimeFormatter.ofPattern("yyyyMM"));

                // 去除月份前导零（如 202401 -> 20241）
                bMonth = bMonth.startsWith("0") ? bMonth.substring(1) : bMonth;
                eMonth = eMonth.startsWith("0") ? eMonth.substring(1) : eMonth;

                String finalBMonth = bMonth;
                String finalEMonth = eMonth;
                df = df.stream().filter(row -> {
                    if (timeCol.isEmpty()) {
                        return false;
                    } else {
                        String val = row.get(timeCol);
                        return val != null && !val.isEmpty() && val.compareTo(finalBMonth) >= 0 && val.compareTo(finalEMonth) <= 0;
                    }
                }).collect(Collectors.toList());

            } catch (Exception ex) {
                ex.printStackTrace();
                System.out.println("时间解析失败");
                return emptyResult();
            }
        }

        if (df.isEmpty()) {
            System.out.println("时间筛选后结果为空");
            return emptyResult();
        }

        // 5. 获取字段映射
        Map<String, String> xMap = getMapping(req.getXParam());
        Map<String, String> yMap = getMapping(req.getYParam());
        Map<String, String> zMap = getMapping(req.getZParam());

        String xName = xMap.get("xname");
        String yName = yMap.get("xname");
        String zName = zMap.get("xname");

        List<String> pNameList = Arrays.asList(xMap.get("pname"), yMap.get("pname"), zMap.get("pname"));

        if (xName == null && yName == null && zName == null) {
            System.out.println("xParam/yParam/zParam 映射为空");
            return emptyResult();
        }

        // 6. 查询数据库补充字段
        List<String> entryIds = df.stream().map(r -> r.get("ENTRY_ID")).collect(Collectors.toList());
        List<Map<String, Object>> dbData = new ArrayList<>();

        dbData = featureExtractMapper.getExtraFields(entryIds, xName, yName, zName);

        // 7. 合并数据（模拟 df.merge）
        Map<String, Map<String, String>> dbMap = dbData.stream().collect(Collectors.toMap(
                d -> d.get("entry_id").toString(),
                d -> {
                    Map<String, String> m = new HashMap<>();
                    if (xName != null) m.put(xName, d.get("xField") != null ? d.get("xField").toString() : "未知");
                    if (yName != null) m.put(yName, d.get("yField") != null ? d.get("yField").toString() : "未知");
                    if (zName != null) m.put(zName, d.get("zField") != null ? d.get("zField").toString() : "未知");
                    return m;
                }
        ));

        for (Map<String, String> row : df) {
            Map<String, String> extra = dbMap.get(row.get("ENTRY_ID"));
            if (extra != null) {
                row.putAll(extra);
            }
        }

        // 8. 最终字段选择与去重
        df = df.stream()
                .map(row -> {
                    Map<String, String> r = new HashMap<>();
                    r.put("xParam", row.getOrDefault(xName != null ? xName : req.getXParam(), "未知"));
                    r.put("yParam", row.getOrDefault(yName != null ? yName : req.getYParam(), "未知"));
                    r.put("zParam", row.getOrDefault(zName != null ? zName : req.getZParam(), "未知"));
                    r.put("ENTRY_ID", row.get("ENTRY_ID"));
                    return r;
                })
                .distinct()
                .collect(Collectors.toList());

        if (df.isEmpty()) {
            return emptyResult();
        }

        List<List<String>> dataSet = new ArrayList<>();
        dataSet.add(Arrays.asList("xParam", "yParam", "zParam", "ENTRY_ID"));
        df.forEach(r -> dataSet.add(Arrays.asList(r.get("xParam"), r.get("yParam"), r.get("zParam"), r.get("ENTRY_ID"))));

        List<String> zAxis = df.stream().map(r -> r.get("zParam")).toList();
        List<String> xAxis = df.stream().map(r -> r.get("xParam")).toList();
        List<String> yAxis = df.stream().map(r -> r.get("yParam")).toList();


        InspectionResultDTO result = new InspectionResultDTO();
        result.setDataSet(dataSet);
        result.setXAxis(new ArrayList<>(xAxis));
        result.setYAxis(new ArrayList<>(yAxis));
        result.setZAxis(new ArrayList<>(zAxis));
        result.setPName(pNameList);
        return result;
    }

    private Map<String, String> getMapping(String xParam) {
        Map<String, Map<String, String>> paramMap = new HashMap<>();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("param-map.properties")) {
            Properties props = new Properties();
            props.load(is);

            for (String key : props.stringPropertyNames()) {
                String value = props.getProperty(key);
                String[] arr = value.split(",", 2);
                Map<String, String> m = new HashMap<>();
                m.put("xname", arr[0].trim());
                m.put("pname", arr.length > 1 ? arr[1].trim() : key);
                paramMap.put(key, m);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load param-map.properties", e);
        }
        return paramMap.get(xParam);
    }

    private List<Map<String, String>> readCsv(String filePath, List<String> columns) {
        List<Map<String, String>> result = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("文件不存在: " + filePath);
            return result;
        }

        try (FileReader reader = new FileReader(file);
             CSVReader csvReader = new CSVReader(reader)) {

            String[] header = csvReader.readNext();
            if (header == null) return result;

            Map<String, Integer> colIndex = new HashMap<>();
            for (int i = 0; i < header.length; i++) {
                colIndex.put(header[i].trim(), i);
            }

            String[] line;
            while ((line = csvReader.readNext()) != null) {
                Map<String, String> row = new HashMap<>();
                for (String col : columns) {
                    Integer idx = colIndex.get(col);
                    row.put(col, idx != null && idx < line.length ? line[idx].trim() : "未知");
                }
                result.add(row);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("读取 CSV 失败: " + filePath);
        } catch (CsvValidationException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    private String getElementText(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() > 0 && nodes.item(0).hasChildNodes()) {
            return nodes.item(0).getFirstChild().getNodeValue().trim();
        }
        return null;
    }

    private InspectionResultDTO emptyResult() {
        InspectionResultDTO result = new InspectionResultDTO();
        result.setDataSet(new ArrayList<>());
        result.setXAxis(new ArrayList<>());
        result.setYAxis(new ArrayList<>());
        result.setZAxis(new ArrayList<>());
        result.setMaxNum(0L);
        return result;
    }
}