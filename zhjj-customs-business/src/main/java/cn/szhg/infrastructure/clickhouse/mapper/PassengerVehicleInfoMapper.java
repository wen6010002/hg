package cn.szhg.infrastructure.clickhouse.mapper;


import cn.szhg.domain.entity.PassengerVehicleInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 旅客车辆信息Mapper接口
 */
@Mapper
public interface PassengerVehicleInfoMapper extends BaseMapper<PassengerVehicleInfo> {
} 