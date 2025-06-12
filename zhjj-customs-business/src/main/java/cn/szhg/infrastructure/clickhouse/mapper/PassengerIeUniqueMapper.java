package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.domain.entity.PassengerIeUnique;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 旅客出入境唯一性Mapper接口
 */
@Mapper
public interface PassengerIeUniqueMapper extends BaseMapper<PassengerIeUnique> {
} 