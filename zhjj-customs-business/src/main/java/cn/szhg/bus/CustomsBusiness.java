package cn.szhg.bus;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.szhg.bus.domain.mapper")
public class CustomsBusiness {
    public static void main(String[] args) {
        SpringApplication.run(CustomsBusiness.class, args);
    }
}
