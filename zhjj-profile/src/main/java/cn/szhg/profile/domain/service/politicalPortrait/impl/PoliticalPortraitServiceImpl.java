package cn.szhg.profile.domain.service.politicalPortrait.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.oa.request.TimeCondition;
import cn.szhg.api.smartbrain.response.data.AllClueInfo;
import cn.szhg.api.smartbrain.service.AllClueFacadeService;
import cn.szhg.api.smartbrain.vo.AbnormalCluesVo;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.domain.constant.politicalPortrait.FileConstant;
import cn.szhg.profile.domain.constant.politicalPortrait.PoliticalPortraitConstant;
import cn.szhg.profile.domain.service.politicalPortrait.PoliticalPortraitService;
import cn.szhg.profile.infrastructure.mysql.mapper.PoliticalPortraitMapper;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.AnalysisStatisticVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CollectionFileVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.CustomInfoVO;
import cn.szhg.profile.vo.politicalPortrait.politicalportrait.ResumeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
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

    private final AllClueFacadeService allClueFacadeService;


    @Override
    public ResumeVO getReview(String customCode) {
        // 5月19日李翀修改  统计不再查询 zjsc
        Calendar instance = Calendar.getInstance();
        String years = String.valueOf(instance.get(Calendar.YEAR));
        return politicalPortraitMapper.selectZjscCount(customCode, years);
    }

    @Override
    public List<CollectionFileVO> countFiles(String customCode, TimeCondition timeCondition) {
        List<String> yearList = new ArrayList<>();
        if (timeCondition.isNotEmpty()) {
            int startYear = Integer.parseInt(timeCondition.getBeginTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            int endYear = Integer.parseInt(timeCondition.getEndTime().split(PoliticalPortraitConstant.SPLIT)[0]);
            for (int y = startYear; y <= endYear; y++) {
                yearList.add(String.valueOf(y));
            }
        }
        return politicalPortraitMapper.countFiles(customCode, yearList);
    }

    @Override
    public AnalysisStatisticVO getAnalysisStatistic(String customCode, TimeCondition timeCondition) {

        //调整时间格式
        timeCondition.formatTime();
        //获取异常数据
        AbnormalCluesVo data = allClueFacadeService.getAbnormalClueSumByCustoms(customCode).getData();
        //大数据分析异常数据
        List<AllClueInfo> list = allClueFacadeService.getCustomClueList(customCode, timeCondition).getDatas();
        int analysisSuspectedSum = CollUtil.isEmpty(list) ? 0 : list.size();

        AnalysisStatisticVO vo = new AnalysisStatisticVO();
        vo.setCustomsCode(data.getCustomsCode());
        vo.setAllCluesCount(data.getAllCluesCount());
        vo.setProcessedCount(data.getProcessedCount());
        vo.setUnprocessedCount(data.getUnprocessedCount());
        vo.setAnalysisSuspectedSum(analysisSuspectedSum);
        return vo;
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
    public List<AllClueInfo> getCustomClueList(String customCode, TimeCondition timeCondition) {
        //调整时间格式
        timeCondition.formatTime();
        List<AllClueInfo> list = allClueFacadeService.getCustomClueList(customCode, timeCondition).getDatas();
        for(AllClueInfo info : list){
            info.setDept(CustomsEnum.getCustomCodeByName(info.getDept()));
        }
        return list;
    }

    @Override
    public List<CollectionFileVO> listFiles(CollectionFileVO request) {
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
