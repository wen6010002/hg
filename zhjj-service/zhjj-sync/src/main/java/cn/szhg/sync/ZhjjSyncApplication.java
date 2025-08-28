package cn.szhg.sync;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = "cn.szhg.sync.infrastructure.mysql.mapper")
public class ZhjjSyncApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhjjSyncApplication.class, args);
    }

}
