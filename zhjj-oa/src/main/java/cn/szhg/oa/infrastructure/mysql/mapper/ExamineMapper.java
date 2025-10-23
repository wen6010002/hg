package cn.szhg.oa.infrastructure.mysql.mapper;

import cn.szhg.oa.domain.entity.xczg.Examine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 整改方案-检查表 Mapper接口
 */
@Mapper
public interface ExamineMapper extends BaseMapper<Examine> {
}
