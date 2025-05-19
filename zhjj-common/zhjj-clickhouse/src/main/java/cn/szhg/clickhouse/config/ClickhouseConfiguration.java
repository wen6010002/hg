package cn.szhg.clickhouse.config;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
/**
 * @author szdx Hollis
 */
@Configuration
@MapperScan(basePackages = "cn.szhg.*.infrastructure.clickhouse.mapper")
public class ClickhouseConfiguration {


}
