package cn.szhg.videoanalysisweb.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.szhg.videoanalysisweb.domain.entity.TreasureLicenseEntity;
import cn.szhg.videoanalysisweb.infrastructure.mysql.mapper.TreasureLicenseMapper;
import cn.szhg.videoanalysisweb.service.TreasureLicenseService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 视频浓缩系统-专案Service业务层处理
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
@Service
public class TreasureLicenseServiceImpl extends ServiceImpl<TreasureLicenseMapper, TreasureLicenseEntity> implements TreasureLicenseService {

    /**
     * 根据车牌列表补全中文车牌和港牌的数据
     *
     * @param licenseList 列表
     * @return 全部数据
     */
    @Override
    public List<String> selectLicenseByList(List<String> licenseList) {
        return baseMapper.selectLicenseByList(licenseList);
    }
//    @Override
//    public LicenseInfoEntity selectMostOccurredLicense(String caseId){
//        LicenseInfoEntity licenseInfo = new LicenseInfoEntity();
//
//        QueryWrapper<TreasureLicenseEntity> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("case_id", caseId);
//        List<TreasureLicenseEntity> treasureLicenseEntityList = baseMapper.selectList(queryWrapper);
//
//        // 根据 id 分组
//        Map<String, Long> idCountMap = treasureLicenseEntityList.stream()
//                .collect(Collectors.groupingBy(TreasureLicenseEntity::getId, Collectors.counting()));
//        Long maxCount = idCountMap.values().stream().max(Long::compare).orElse(0L);
//        // 出现次数最多的车牌的 id
//        List<String> idOfMaxCount = idCountMap.entrySet().stream().filter((entry) -> entry.getValue().equals(maxCount)).map(Map.Entry::getKey)
//                .collect(Collectors.toList());
//
//        // 得到港牌和大陆牌信息
//        queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("id", idOfMaxCount.get(0));
//        TreasureLicenseEntity licensesOfMaxCount = baseMapper.selectList(queryWrapper).get(0);
//
//        // 返回车牌信息
//        licenseInfo.setDomesticLicense(licensesOfMaxCount.getDomesticLicense());
//        licenseInfo.setForeignLicense(licensesOfMaxCount.getForeignLicense());
//        return licenseInfo;
//    }
}
