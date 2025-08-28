package cn.szhg.videoanalysisweb.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import cn.szhg.videoanalysisweb.domain.entity.TreasureCaseEntity;

/**
 * 视频浓缩系统-专案Service接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
public interface TreasureCaseService extends IService<TreasureCaseEntity> {

     Boolean deleteCase(String caseId);

    /**
     * 分页查询专案列表
     *
     * @param page   分页条件
     * @param entity 查询条件
     * @return 查询结果
     */
    IPage<TreasureCaseEntity> pageSelectCaseList(Page<TreasureCaseEntity> page, TreasureCaseEntity entity);


    /**
     * 存储专案信息、视频信息、和矫正框信息
     * @param treasureCase
     */
    String saveOrUpdateCaseInfo(TreasureCaseEntity treasureCase);

    TreasureCaseEntity getCaseInfo(String caseId);
}
