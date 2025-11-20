package cn.szhg.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ZhjjAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhjjAuthApplication.class, args);
    }

}
