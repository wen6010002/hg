package cn.szhg.videoanalysisweb.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.szhg.videoanalysisweb.domain.entity.TreasureLicenseEntity;

import java.util.List;

/**
 * 视频浓缩系统-专案Service接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
public interface TreasureLicenseService extends IService<TreasureLicenseEntity> {
    /**
     * 根据车牌列表补全中文车牌和港牌的数据
     *
     * @param licenseList 列表
     * @return 全部数据
     */
    List<String> selectLicenseByList(List<String> licenseList);

//    LicenseInfoEntity selectMostOccurredLicense(String caseId);
}
