package cn.szhg.grantScheludeOld;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("cn.szhg.grantScheludeOld.infrastructure.mysql.mapper")
@Slf4j
public class ZhjjGrantRoleScheludeOldApplication {

    public static void main(String[] args) {
       SpringApplication.run(ZhjjGrantRoleScheludeOldApplication.class, args);
    }
}
