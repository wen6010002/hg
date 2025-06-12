package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.domain.entity.PassengerVehicle;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 旅客车辆Mapper接口
 */
@Mapper
public interface PassengerVehicleMapper extends BaseMapper<PassengerVehicle> {
} 