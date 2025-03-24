package cn.szhg.schedule.grant;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("cn.szhg.schedule.grant.infrastructure.mysql.mapper")
public class XxlJobGrantApplication {

    public static void main(String[] args) {
        SpringApplication.run(XxlJobGrantApplication.class, args);
    }
}
