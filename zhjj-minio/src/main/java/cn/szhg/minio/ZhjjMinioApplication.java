package cn.szhg.minio;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.szhg.minio.infrastructure.mysql.mapper")
public class ZhjjMinioApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhjjMinioApplication.class, args);
    }

}