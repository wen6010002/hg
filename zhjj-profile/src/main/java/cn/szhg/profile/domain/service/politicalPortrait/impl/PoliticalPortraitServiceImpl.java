package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.request.TraceRequest;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.domain.constant.politicalPortrait.PoliticalPortraitConstant;
import cn.szhg.profile.domain.enums.politicalPortrait.DocumentTypeEnums;
import cn.szhg.profile.domain.enums.politicalPortrait.FourFormEnum;
import cn.szhg.profile.domain.service.politicalPortrait.PoliticalPortraitService;
import cn.szhg.profile.infrastructure.mysql.mapper.PoliticalPortraitMapper;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormCountVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.FourFormVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CountFilesVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.AnalysisStatisticVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CustomInfoVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.ResumeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 政治生态画像 服务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class PoliticalPortraitServiceImpl implements PoliticalPortraitService {

    private final PoliticalPortraitMapper politicalPortraitMapper;

    private final SysDeptFacadeService sysDeptFacadeService;

    private final MinioFacadeService minioFacadeService;

    private final AllClueFacadeService allClueFacadeService;

    private final ExecutorService executorService = Executors.newCachedThreadPool();


    /**
     * 获取政治生态画像综述信息
     * 查询指定海关在当前年度的综合数据统计
     *
     * @param customCode 海关编码
     * @return 综述数据VO
     */
    @Override
    public ResumeVO getReview(String customCode) {
        // 修正海关编码（处理"null"字符串）
        customCode = fixedCode(customCode);
        // 获取当前年份
        Calendar instance = Calendar.getInstance();
        String years = String.valueOf(instance.get(Calendar.YEAR));
        // 查询综述统计数据
        return politicalPortraitMapper.selectZjscCount(customCode, years);
    }

    /**
     * 获取大数据分析统计信息
     * 包含线索总数、已处理数、未处理数以及分析可疑线索数量
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件（开始时间、结束时间）
     * @return 分析统计数据VO
     */
    @Override
    public AnalysisStatisticVO getAnalysisStatistic(String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        // 调整时间格式（统一格式化为yyyy-MM-dd）
        timeCondition.formatTime();

        // 获取异常线索汇总数据（包括线索总数、已处理、未处理）
        AbnormalCluesVo data = allClueFacadeService.getAbnormalClueSumByCustoms(customCode).getData();

        // 查询指定时间范围内的线索列表，用于统计分析可疑线索数量
        TraceRequest request = new TraceRequest();
        request.setCustom(customCode);
        request.setBeginTime(timeCondition.getBeginTime());
        request.setEndTime(timeCondition.getEndTime());
        List<AllClueInfo> list = allClueFacadeService.getCustomClueList(request).getDatas();
        // 计算分析可疑线索总数
        int analysisSuspectedSum = CollUtil.isEmpty(list) ? 0 : list.size();

        // 组装返回结果
        AnalysisStatisticVO vo = new AnalysisStatisticVO();
        vo.setCustomsCode(data.getCustomsCode());
        vo.setAllCluesCount(data.getAllCluesCount());
        vo.setProcessedCount(data.getProcessedCount());
        vo.setUnprocessedCount(data.getUnprocessedCount());
        vo.setAnalysisSuspectedSum(analysisSuspectedSum);
        return vo;
    }


    /**
     * 获取所有海关信息列表
     * 从映射表获取海关基础信息，并关联部门信息获取排序字段，最终按sort排序返回
     *
     * @return 海关信息列表（按sort字段升序排列）
     */
    @Override
    public List<CustomInfoVO> getAllCustom() {
        // 1. 从映射表查询海关与组织的映射关系
        List<CustomInfoVO> customs = politicalPortraitMapper.getAllCustomToGroup();
        if (CollUtil.isEmpty(customs)) {
            return Collections.emptyList();
        }

        // 2. 提取所有海关对应的部门ID列表
        List<String> deptIds = customs.stream()
                .map(CustomInfoVO::getCustomId)
                .collect(Collectors.toList());

        // 3. 批量查询部门信息（包含 sort 排序字段）
        List<DeptInfo> depts = sysDeptFacadeService.getSortByIds(deptIds).getDatas();

        if (CollUtil.isEmpty(depts)) {
            return customs;
        }

        // 4. 建立 deptId -> DeptInfo 的映射关系，便于快速查找
        Map<String, DeptInfo> deptMap = depts.stream()
                .collect(Collectors.toMap(DeptInfo::getId, Function.identity()));

        // 5. 合并海关信息和部门信息，构建完整的CustomInfoVO对象
        return customs.stream()
                .map(custom -> {
                    DeptInfo dept = deptMap.get(custom.getCustomId());
                    if (ObjectUtil.isNull(dept)) {
                        // 未找到对应部门信息时，保留原有字段，sort 设为 null
                        return custom;
                    }

                    // 成功匹配到部门信息，合并所有字段（包括sort）
                    return CustomInfoVO.builder()
                            .customId(custom.getCustomId())
                            .groupId(custom.getGroupId())
                            .customCode(custom.getCustomCode())
                            .simpleGroupName(custom.getSimpleGroupName())
                            .customName(custom.getCustomName())
                            .groupName(custom.getGroupName())
                            .sort(dept.getSort())
                            .build();
                })
                // 按sort字段升序排序（null值排在最后）
                .sorted(Comparator.comparing(CustomInfoVO::getSort, Comparator.nullsLast(Integer::compareTo)))
                .collect(Collectors.toList());
    }

    /**
     * 获取指定海关的线索列表
     * 根据时间范围查询线索信息，并将部门名称转换为海关编码
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 线索信息列表
     */
    @Override
    public List<AllClueInfo> getCustomClueList(String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);
        // 调整时间格式（统一格式化为yyyy-MM-dd）
        timeCondition.formatTime();

        // 构建查询请求参数
        TraceRequest request = new TraceRequest();
        request.setCustom(customCode);
        request.setBeginTime(timeCondition.getBeginTime());
        request.setEndTime(timeCondition.getEndTime());

        // 查询线索列表并转换部门名称为海关编码
        return allClueFacadeService.getCustomClueList(request)
                .getDatas()
                .stream()
                .peek(info -> info.setDept(CustomsEnum.getCustomCodeByName(info.getDept())))
                .collect(Collectors.toList());
    }

    /**
     * 统计不同类型文件的数量
     * 包括民主生活会、会商会、全面从严治党三类文件
     *
     * @param customCode 海关编码
     * @param timeCondition 时间条件
     * @return 文件数量统计VO
     */
    @Override
    public CountFilesVO countFiles(String customCode, TimeCondition timeCondition) {
        customCode = fixedCode(customCode);

        // 根据时间条件构建年份列表
        List<String> yearList = new ArrayList<>();
        if (timeCondition.isNotEmpty()) {
            // 解析开始和结束年份
            int startYear = Integer.parseInt(timeCondition.getBeginTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            int endYear = Integer.parseInt(timeCondition.getEndTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            // 生成年份范围列表
            for (int y = startYear; y <= endYear; y++) {
                yearList.add(String.valueOf(y));
            }
        }

        // 构建查询请求参数
        CollectionFileVO request = new CollectionFileVO();
        request.setCustomCode(customCode);
        request.setFileYears(yearList);

        // 统计民主生活会文件数量
        request.setFileType(DocumentTypeEnums.DEMOCRASTIC_MEETING.getDisplayName());
        int democraticNum = politicalPortraitMapper.listFiles(request).size();

        // 统计会商会文件数量
        request.setFileType(DocumentTypeEnums.CONSULTATIVE_MEETING.getDisplayName());
        int consultativeNum = politicalPortraitMapper.listFiles(request).size();

        // 统计全面从严治党文件数量
        request.setFileType(DocumentTypeEnums.COMPREHENSIVELY_PARTY.getDisplayName());
        int partyNum = politicalPortraitMapper.listFiles(request).size();

        return new CountFilesVO(democraticNum, consultativeNum, partyNum);
    }

    /**
     * 查询文件列表并生成预览和下载URL
     * 从数据库查询文件信息后，调用Minio服务生成文件的预览和下载链接
     *
     * @param request 文件查询请求（包含海关编码、文件类型、年份等条件）
     * @return 包含预览和下载链接的文件列表
     */
    @Override
    public List<CollectionFileVO> listFiles(CollectionFileVO request) {
        request.setCustomCode(fixedCode(request.getCustomCode()));

        // TODO: 后续优化 - common_file表应该放在minio模块，通过RPC调用
        List<CollectionFileVO> collectionFiles = politicalPortraitMapper.listFiles(request);

        // 为每个文件生成预览和下载URL
        collectionFiles.forEach(file -> {
            String nickname = file.getNickname();
            // 查找最后一个斜杠位置，用于分离文件名和路径
            int ind = nickname == null ? -1 : nickname.lastIndexOf("/");
            if(ind != -1){
                // 提取文件名（斜杠后的部分）
                String name = nickname.substring(ind + 1);
                // 提取文件路径（斜杠前的部分）
                nickname = nickname.substring(0, ind);
                // 生成预览URL
                file.setPreviewUrl(minioFacadeService.getPreviewUrl(name, file.getBucketName(), nickname).getData());
                // 生成下载URL
                file.setDownloadUrl(minioFacadeService.getDownloadUrl(name, file.getBucketName(), nickname).getData());
            }
            // 清空敏感信息（bucketName和nickname已用于生成URL，无需返回）
            file.setBucketName("");
            file.setNickname("");
        });
        return collectionFiles;
    }

    /**
     * 获取监督执纪"四种形态"统计数量
     * 通过异步并行查询提升性能，分别统计第一、第二、第三、第四种形态的数量
     * 四种形态说明：
     * 第一种形态：批评教育、谈话函询
     * 第二种形态：纪律轻处分、组织调整
     * 第三种形态：纪律重处分、重大职务调整
     * 第四种形态：严重违纪涉嫌违法立案审查
     *
     * @param customCode 海关编码
     * @return 四种形态的统计数量
     */
    @Override
    public FourFormCountVO getCount(String customCode) {
        customCode = fixedCode(customCode);

        // 使用异步并行方式查询四种形态数据，提升查询性能
        String finalCustomCode = customCode;
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() ->
            politicalPortraitMapper.getFourFormInfo(finalCustomCode, null, FourFormEnum.FIRST.getCode()).size(), executorService);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() ->
            politicalPortraitMapper.getFourFormInfo(finalCustomCode, null, FourFormEnum.SECOND.getCode()).size(), executorService);
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(() ->
            politicalPortraitMapper.getFourFormInfo(finalCustomCode, null, FourFormEnum.THIRD.getCode()).size(), executorService);
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(() ->
            politicalPortraitMapper.getFourFormInfo(finalCustomCode, null, FourFormEnum.FOURTH.getCode()).size(), executorService);

        // 等待所有异步任务完成
        CompletableFuture.allOf(f1, f2, f3, f4).join();

        // 提取并返回四种形态的统计结果
        return new FourFormCountVO(f1.getNow(0), f2.getNow(1), f3.getNow(2), f4.getNow(3));
    }

    /**
     * 获取指定形态的详细信息列表
     * 根据海关编码和形态类型查询具体的案件信息
     *
     * @param customCode 海关编码
     * @param status 形态类型（1-第一种形态，2-第二种形态，3-第三种形态，4-第四种形态）
     * @return 该形态下的详细信息列表
     */
    @Override
    public List<FourFormVO> getFourFormInfo(String customCode, String status) {
        customCode = fixedCode(customCode);
        return politicalPortraitMapper.getFourFormInfo(customCode, null, status);
    }

    /**
     * 修正关区代码（特判深圳海关
     * @param customCode 关区代码
     * @return 修正后的关区代码
     */
    private String fixedCode(String customCode) {
        return "null".equals(customCode) ? null : customCode;
    }
}
