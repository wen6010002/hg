package cn.szhg.videoanalysisweb.infrastructure.mysql.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.szhg.videoanalysisweb.domain.entity.TreasureCaseEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 视频浓缩系统-专案Mapper接口
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */

@Mapper
public interface TreasureCaseMapper extends BaseMapper<TreasureCaseEntity> {

    /**
     * 分页查询专案列表
     *
     * @param page   分页条件
     * @param entity 查询条件
     * @return 查询结果
     */
    //@Param("limit") long limit,@Param("offset") long offset
    IPage<TreasureCaseEntity> pageSelectCaseList(Page<TreasureCaseEntity> page, @Param("entity") TreasureCaseEntity entity);
}
