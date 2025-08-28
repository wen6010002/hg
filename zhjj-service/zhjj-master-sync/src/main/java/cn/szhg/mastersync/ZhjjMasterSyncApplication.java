package cn.szhg.mastersync;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = "cn.szhg.mastersync.infrastructure.mysql.mapper")
public class ZhjjMasterSyncApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhjjMasterSyncApplication.class, args);
    }

}
