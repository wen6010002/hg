package cn.szhg.profile.politicalPortrait.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.ModelInfoFacadeService;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.politicalPortrait.domain.constant.politicalportrait.FileConstant;
import cn.szhg.profile.politicalPortrait.domain.constant.politicalportrait.PoliticalPortraitConstant;
import cn.szhg.profile.politicalPortrait.domain.entity.politicalportrait.CollectionFile;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.profile.politicalPortrait.domain.enums.politicalportrait.StatusEnum;
import cn.szhg.profile.politicalPortrait.infrastructure.mysql.mapper.PoliticalPortraitMapper;
import cn.szhg.profile.politicalPortrait.service.PoliticalPortraitService;
import cn.szhg.profile.politicalPortrait.vo.politicalportrait.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 政治生态画像 服务实现
 */
@RequiredArgsConstructor
@Service
public class PoliticalPortraitServiceImpl implements PoliticalPortraitService {

    private final PoliticalPortraitMapper politicalPortraitMapper;

    private final RedisTemplate<String, Object> redisTemplate;

    private static final ReentrantLock lock = new ReentrantLock();

    private final SysDeptFacadeService sysDeptFacadeService;

    private final MinioFacadeService minioFacadeService;

    private final ModelInfoFacadeService modelInfoFacadeService;

    private final AllClueFacadeService allClueFacadeService;


    @Override
    public ResumeVO getReview(String unitName) {
        unitName = filterUnitName(unitName, PoliticalPortraitConstant.ALL);
        // 5月19日李翀修改  统计不再查询 zjsc
        Calendar instance = Calendar.getInstance();
        String years = String.valueOf(instance.get(Calendar.YEAR));
        return politicalPortraitMapper.selectZjscCount(unitName, years);
    }

    @Override
    public List<CollectionFile> countFiles(String customName, TimeCondition timeCondition) {
        List<String> yearList = new ArrayList<>();
        if (timeCondition.isNotEmpty()) {
            int startYear = Integer.parseInt(timeCondition.getBeginTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            int endYear = Integer.parseInt(timeCondition.getEndTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            for (int y = startYear; y <= endYear; y++) {
                yearList.add(String.valueOf(y));
            }
        }
        return politicalPortraitMapper.countFiles(customName, yearList);
    }

    @Override
    public AnalysisStatisticVO getAnalysisStatistic(String unitName, TimeCondition timeCondition) {

        //调整时间格式
        timeCondition.formatTime();

        String customCode = CustomsEnum.getCustomCodeByName(filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING));

        AtomicInteger suspectedProblemSum = new AtomicInteger(0);
        List<String> tableNameList = modelInfoFacadeService.getModelTableNameList().getDatas();

        // 统计异常数据（多表）
        int abnormalSum = tableNameList.stream()
                .mapToInt(tableName -> {
                    if (StrUtil.isBlank(tableName)) return 0;
                    return allClueFacadeService.getAbnormalClueSumByTableName(tableName, customCode, timeCondition).getData();
                }).sum();
        suspectedProblemSum.addAndGet(abnormalSum);

        // 疑似线索数
        int toClueSum = allClueFacadeService.getCountClueByStatus(customCode, StatusEnum.TRANSFERRED_FOR_VERIFICATION.getCode(), timeCondition).getData()
                + allClueFacadeService.getCountClueByStatus(customCode, StatusEnum.TEMPORARILY_SAVED.getCode(), timeCondition).getData();
        // 已核实
        int verifiedSum = allClueFacadeService.getCountClueByStatus(customCode, StatusEnum.CLOSED.getCode(), timeCondition).getData();

        //大数据分析异常数据
        List<AllClueInfo> list = allClueFacadeService.getCustomClueList(CustomsEnum.getCustomCodeByName(unitName), timeCondition).getDatas();
        int analysisSuspectedSum = CollUtil.isEmpty(list) ? 0 : list.size();

        return AnalysisStatisticVO.builder()
                .verifiedSum(verifiedSum)
                .suspectedProblemSum(suspectedProblemSum.get())
                .toClueSum(toClueSum)
                .analysisSuspectedSum(analysisSuspectedSum)
                .build();
    }


    @SuppressWarnings("uncheck")
    @Override
    public List<CustomInfoVO> getAllCustom() {
        String cacheKey = PoliticalPortraitConstant.CUSTOM_CACHE_KEY;

        List<CustomInfoVO> allCustomInfo = (List<CustomInfoVO>) redisTemplate.opsForValue().get(cacheKey);
        // 缓存命中，直接返回
        if (CollUtil.isNotEmpty(allCustomInfo)) {
            return allCustomInfo;
        }

        // 缓存未命中，加锁重建缓存
        lock.lock();  // 获取锁
        try {
            // 双重检查：再次确认缓存是否已重建
            allCustomInfo = (List<CustomInfoVO>) redisTemplate.opsForValue().get(cacheKey);
            if (CollUtil.isNotEmpty(allCustomInfo)) {
                return allCustomInfo;
            }

            // 从数据库加载数据

            // 1. 查映射表
            List<CustomInfoVO> customs = politicalPortraitMapper.getAllCustomToGroup();
            if (CollUtil.isEmpty(customs)) return Collections.emptyList();

            // 2. 提取 customId 列表
            List<String> deptIds = customs.stream()
                    .map(CustomInfoVO::getCustomId)
                    .collect(Collectors.toList());

            // 3. 调用服务接口查询部门信息（包含 sort）
            List<DeptInfo> depts = sysDeptFacadeService.getSortByIds(deptIds).getDatas();

            if (CollUtil.isEmpty(depts)) {
                // 写入缓存
                redisTemplate.opsForValue().set(cacheKey, customs);
                return customs;
            }

            // 4. 建立 deptId -> DeptInfo 映射
            Map<String, DeptInfo> deptMap = depts.stream()
                    .collect(Collectors.toMap(DeptInfo::getId, Function.identity()));

            // 5. 合并字段，并构建完整 CustomInfo
            allCustomInfo = customs.stream()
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

            // 写入缓存
            redisTemplate.opsForValue().set(cacheKey, allCustomInfo);

            // 返回处理后的结果
            return allCustomInfo;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public String downloadDocFile(String id) {
        String filePath = politicalPortraitMapper.getFilePathById(id);
        if (StrUtil.isBlank(filePath)) return null;
        return minioFacadeService.getDownloadUrl(filePath, FileConstant.PROFILE_MINIO_BUCKET, FileConstant.PROFILE_MINIO_FILE_URI).getData();
    }

    @Override
    public List<AllClueInfo> getCustomClueList(String unitName, TimeCondition timeCondition) {
        //调整时间格式
        timeCondition.formatTime();
        unitName = filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);
        List<AllClueInfo> list = allClueFacadeService.getCustomClueList(CustomsEnum.getCustomCodeByName(unitName), timeCondition).getDatas();
        for(AllClueInfo info : list){
            info.setDept(CustomsEnum.getCustomCodeByName(info.getDept()));
        }
        return list;
    }

    @Override
    public List<CollectionFile> listFiles(CollectionFile request) {
        return politicalPortraitMapper.listFiles(request);
    }

    @Override
    public String filterUnitName(String unitName, String noHaven) {
        if (StrUtil.equals(unitName, PoliticalPortraitConstant.CHAIR_MAN_SHIP)
                || StrUtil.equals(unitName, PoliticalPortraitConstant.SZ_CUSTOM)) {
            unitName = noHaven;
        }
        return unitName;
    }

}
