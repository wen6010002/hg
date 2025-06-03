package cn.szhg;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan
public class ZhjjCustomsBusinessApplication {



    public static void main(String[] args) {
        SpringApplication.run(ZhjjCustomsBusinessApplication.class, args);
    }
}
