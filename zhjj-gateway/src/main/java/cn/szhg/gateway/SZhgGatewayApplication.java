package cn.szhg.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * @author szdx Hollis
 */
@SpringBootApplication(scanBasePackages = "cn.szhg.gateway", exclude = {DataSourceAutoConfiguration.class})
public class SZhgGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(SZhgGatewayApplication.class, args);
    }

}
