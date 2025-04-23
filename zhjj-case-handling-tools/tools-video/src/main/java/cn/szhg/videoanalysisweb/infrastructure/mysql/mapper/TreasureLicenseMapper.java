package cn.szhg.videoanalysisweb.infrastructure.mysql.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.szhg.videoanalysisweb.domain.entity.TreasureLicenseEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 视频浓缩系统-车牌Mapper接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
public interface TreasureLicenseMapper extends BaseMapper<TreasureLicenseEntity> {

    /**
     * 根据车牌列表补全中文车牌和港牌的数据
     *
     * @param licenseList 列表
     * @return 全部数据
     */
    List<String> selectLicenseByList(@Param("licenseList") List<String> licenseList);
}
