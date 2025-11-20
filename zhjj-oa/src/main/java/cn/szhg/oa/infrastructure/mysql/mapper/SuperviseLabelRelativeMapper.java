package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.jdgz.SuperviseLabelRelative;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 专项监督监督标签
 */
@Mapper
public interface SuperviseLabelRelativeMapper extends BaseMapper<SuperviseLabelRelative> {

    List<String> selectLabelIdsBySupId(@Param("id") String id);
    List<String> selectLabelNamesBySupId(@Param("id") String id);
    List<String> selectLabelDescriptionsBySupId(@Param("id") String id);
}
