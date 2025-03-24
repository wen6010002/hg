package cn.szhg.schedule.grantrole;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("cn.szhg.schedule.grantrole.infrastructure.mysql.mapper")
public class XxlJobGrantRoleApplication {
    public static void main(String[] args) {
        SpringApplication.run(XxlJobGrantRoleApplication.class, args);
    }
}
