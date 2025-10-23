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


    @Override
    public ResumeVO getReview(String customCode) {
        Calendar instance = Calendar.getInstance();
        String years = String.valueOf(instance.get(Calendar.YEAR));
        return politicalPortraitMapper.selectZjscCount(customCode, years);
    }

    @Override
    public AnalysisStatisticVO getAnalysisStatistic(String customCode, TimeCondition timeCondition) {

        //调整时间格式
        timeCondition.formatTime();
        //获取异常数据
        AbnormalCluesVo data = allClueFacadeService.getAbnormalClueSumByCustoms(customCode).getData();
        //大数据分析异常数据
        TraceRequest request = new TraceRequest();
        request.setCustom(customCode);
        request.setBeginTime(timeCondition.getBeginTime());
        request.setEndTime(timeCondition.getEndTime());
        List<AllClueInfo> list = allClueFacadeService.getCustomClueList(request).getDatas();
        int analysisSuspectedSum = CollUtil.isEmpty(list) ? 0 : list.size();

        AnalysisStatisticVO vo = new AnalysisStatisticVO();
        vo.setCustomsCode(data.getCustomsCode());
        vo.setAllCluesCount(data.getAllCluesCount());
        vo.setProcessedCount(data.getProcessedCount());
        vo.setUnprocessedCount(data.getUnprocessedCount());
        vo.setAnalysisSuspectedSum(analysisSuspectedSum);
        return vo;
    }


    @Override
    public List<CustomInfoVO> getAllCustom() {
        // 1. 查映射表
        List<CustomInfoVO> customs = politicalPortraitMapper.getAllCustomToGroup();
        if (CollUtil.isEmpty(customs)) {
            return Collections.emptyList();
        }

        // 2. 提取 customId 列表
        List<String> deptIds = customs.stream()
                .map(CustomInfoVO::getCustomId)
                .collect(Collectors.toList());

        // 3. 调用服务接口查询部门信息（包含 sort）
        List<DeptInfo> depts = sysDeptFacadeService.getSortByIds(deptIds).getDatas();

        if (CollUtil.isEmpty(depts)) {
            return customs;
        }

        // 4. 建立 deptId -> DeptInfo 映射
        Map<String, DeptInfo> deptMap = depts.stream()
                .collect(Collectors.toMap(DeptInfo::getId, Function.identity()));

        // 5. 合并字段，并构建完整 CustomInfo
        return customs.stream()
                .map(custom -> {
                    DeptInfo dept = deptMap.get(custom.getCustomId());
                    if (ObjectUtil.isNull(dept)) {
                        // 未找到部门信息，保留已有字段，sort 设为 null
                        return custom;
                    }

                    // 成功匹配，合并所有字段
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
                .sorted(Comparator.comparing(CustomInfoVO::getSort, Comparator.nullsLast(Integer::compareTo)))
                .collect(Collectors.toList());
    }

    @Override
    public List<AllClueInfo> getCustomClueList(String customCode, TimeCondition timeCondition) {
        //调整时间格式
        timeCondition.formatTime();
        TraceRequest request = new TraceRequest();
        request.setCustom(customCode);
        request.setBeginTime(timeCondition.getBeginTime());
        request.setEndTime(timeCondition.getEndTime());
        return allClueFacadeService.getCustomClueList(request)
                .getDatas()
                .stream()
                .peek(info -> info.setDept(CustomsEnum.getCustomCodeByName(info.getDept())))
                .collect(Collectors.toList());
    }

    @Override
    public CountFilesVO countFiles(String customCode, TimeCondition timeCondition) {
        List<String> yearList = new ArrayList<>();
        if (timeCondition.isNotEmpty()) {
            int startYear = Integer.parseInt(timeCondition.getBeginTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            int endYear = Integer.parseInt(timeCondition.getEndTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            for (int y = startYear; y <= endYear; y++) {
                yearList.add(String.valueOf(y));
            }
        }
        CollectionFileVO request = new CollectionFileVO();
        request.setCustomCode(customCode);
        request.setFileYears(yearList);
        // 民主生活会
        request.setFileType(DocumentTypeEnums.DEMOCRASTIC_MEETING.getDisplayName());
        int democraticNum = politicalPortraitMapper.listFiles(request).size();
        //会商会
        request.setFileType(DocumentTypeEnums.CONSULTATIVE_MEETING.getDisplayName());
        int consultativeNum = politicalPortraitMapper.listFiles(request).size();
        //全面从严治党
        request.setFileType(DocumentTypeEnums.COMPREHENSIVELY_PARTY.getDisplayName());
        int partyNum = politicalPortraitMapper.listFiles(request).size();
        return new CountFilesVO(democraticNum, consultativeNum, partyNum);
    }

    @Override
    public List<CollectionFileVO> listFiles(CollectionFileVO request) {
        //todo rpc到minio，common_file表应该放在minio
        List<CollectionFileVO> collectionFiles = politicalPortraitMapper.listFiles(request);
        collectionFiles.forEach(file -> {
            String nickname = file.getNickname();
            int ind = nickname == null ? -1 : nickname.lastIndexOf("/");
            if(ind != -1){
                String name = nickname.substring(ind + 1);
                nickname = nickname.substring(0, ind);
                file.setPreviewUrl(minioFacadeService.getPreviewUrl(name, file.getBucketName(), nickname).getData());
                file.setDownloadUrl(minioFacadeService.getDownloadUrl(name, file.getBucketName(), nickname).getData());
            }
            file.setBucketName("");
            file.setNickname("");
        });
        return collectionFiles;
    }

    @Override
    public FourFormCountVO getCount(String customCode) {
        // 异步获取四种形态数据
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(customCode, null, FourFormEnum.FIRST.getCode()).size(), executorService);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(customCode, null, FourFormEnum.SECOND.getCode()).size(), executorService);
        CompletableFuture<Integer> f3 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(customCode, null, FourFormEnum.THIRD.getCode()).size(), executorService);
        CompletableFuture<Integer> f4 = CompletableFuture.supplyAsync(() -> politicalPortraitMapper.getFourFormInfo(customCode, null, FourFormEnum.FOURTH.getCode()).size(), executorService);
        // 合并所有异步任务结果
        CompletableFuture.allOf(f1, f2, f3, f4).join();
        // 提取结果
        return new FourFormCountVO(f1.getNow(0), f2.getNow(1), f3.getNow(2), f4.getNow(3));
    }

    @Override
    public List<FourFormVO> getFourFormInfo(String customCode, String status) {
        return politicalPortraitMapper.getFourFormInfo(customCode, null, status);
    }
}
