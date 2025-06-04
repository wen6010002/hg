package cn.szhg.infrastructure.clickhouse.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface TravelFacadeMapper {


    String selectLicense(@Param("license") String license);
}
