package cn.szhg.profile.politicalportrait.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.profile.politicalportrait.domain.entity.politicalportrait.TimeCondition;
import cn.szhg.base.enums.CustomsEnum;
import cn.szhg.profile.politicalportrait.domain.constant.politicalportrait.FileConstant;
import cn.szhg.profile.politicalportrait.domain.constant.politicalportrait.PoliticalPortraitConstant;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.AnalysisStatisticVO;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.CustomClueVO;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.CustomInfoVO;
import cn.szhg.profile.politicalportrait.vo.politicalportrait.ResumeVO;
import cn.szhg.profile.politicalportrait.infrastructure.mysql.mapper.PoliticalPortraitMapper;
import cn.szhg.profile.politicalportrait.service.PoliticalPortraitService;
import cn.szhg.profile.politicalportrait.domain.entity.politicalportrait.*;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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

    @Value("${cj.collectionFileLocation}")
    private String collectionFileLocation;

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
        if(timeCondition.isNotEmpty()){
            int startYear = Integer.parseInt(timeCondition.getStartTime().split(PoliticalPortraitConstant.SPLIT)[0]);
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

//            AtomicInteger suspectedProblemSum = new AtomicInteger(0);
//            List<String> tableNameList = analysisResultMapper.listAbnormalClueModelTableName();
//
//            // 统计异常数据（多表）
//            int abnormalSum = tableNameList.stream()
//                    .mapToInt(tableName -> analysisResultMapper.getAbnormalClueSumByTableName(tableName, customCode, timeCondition))
//                    .sum();
//            suspectedProblemSum.addAndGet(abnormalSum);
//
//            // 疑似线索数
//            int toClueSum = analysisResultMapper.getToClueSum(customCode, timeCondition);
//            // 已核实
//            int verifiedSum = analysisResultMapper.getVerifiedSum(customCode, timeCondition);
//
//            return AnalysisStatistic.builder()
//                    .verifiedSum(verifiedSum)
//                    .suspectedProblemSum(suspectedProblemSum.get())
//                    .toClueSum(toClueSum)
//                    .build();
        //todo rpc 智慧大脑模块获取数据
        // 1、获取表名列表
        // 2. 统计异常数据、疑似线索数、已核实
        return AnalysisStatisticVO.builder().build();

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
    public void downloadDocFile(String id, HttpServletResponse response) {
        String filePath = politicalPortraitMapper.getFilePathById(id);
        downloadDocFile(response, collectionFileLocation + filePath);
    }

    /**
     * 下载doc文件
     */
    private void downloadDocFile(HttpServletResponse response, String filePath){
        try {
            if (StringUtils.isBlank(filePath)) {
                response.sendError(500, FileConstant.FILE_NO_EXIST);
                throw new Exception(FileConstant.FILE_NO_EXIST);
            }
            File file = new File(filePath);
            if (!file.exists()) {
                response.sendError(500, FileConstant.FILE_NO_EXIST);
                throw new Exception(FileConstant.FILE_NO_EXIST);
            }
            String fileName = URLEncoder.encode(file.getName(), StandardCharsets.UTF_8);
            try {
                response.setHeader("Content-disposition", "attachment; filename=" + fileName);
                response.setContentType("application/msword;charset=utf-8");
                response.setCharacterEncoding("UTF-8");
                OutputStream out = response.getOutputStream();
                BufferedInputStream fin = new BufferedInputStream(new FileInputStream(file));
                try {
                    byte[] content = new byte[1024];
                    int length;
                    while ((length = fin.read(content, 0, content.length)) != -1) {
                        out.write(content, 0, length);
                    }
                } catch (Exception e) {
                    response.sendError(500, FileConstant.FILE_DOWNLOAD_FAIL);
                    throw new RuntimeException(e);
                } finally {
                    fin.close();
                    out.flush();
                    out.close();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public List<CustomClueVO> getCustomClueList(String unitName, TimeCondition timeCondition) {
        //调整时间格式
        timeCondition.formatTime();
        unitName = filterUnitName(unitName, PoliticalPortraitConstant.NO_STRING);

//        List<CustomClue> customClueList = analysisResultMapper.getCustomClueList(CustomsEnum.getCustomCodeByName(unitName), timeCondition);
//        customClueList.forEach(x -> {
//            // 通过线索获取路径度uri
//            String uri = analysisResultMapper.getUriById(x.getId());
//            x.setUrl(url + uri);
//            x.setVersion(2);
//        });
//
//        return customClueList;
        //todo 智慧大脑模块 获取问题线索统计信息 all_clue表，返回List<CustomClue>
        return null;
    }

    @Override
    public List<CollectionFile> listFiles(CollectionFile request) {
        return politicalPortraitMapper.listFiles(request);
    }

    @Override
    public String filterUnitName(String unitName,  String noHaven){
        if (StrUtil.equals(unitName, PoliticalPortraitConstant.CHAIR_MAN_SHIP)
                || StrUtil.equals(unitName, PoliticalPortraitConstant.SZ_CUSTOM)) {
            unitName = noHaven;
        }
        return unitName;
    }

}
