package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.domain.entity.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 报关单表体Mapper接口
 */
@Mapper
public interface ListMapper extends BaseMapper<List> {
} 