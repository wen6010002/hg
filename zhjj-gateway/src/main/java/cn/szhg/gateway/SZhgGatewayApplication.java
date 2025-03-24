package cn.szhg.gateway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author szdx Hollis
 */
@SpringBootApplication(scanBasePackages = "cn.szhg.gateway")
public class SZhgGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(SZhgGatewayApplication.class, args);
    }

}
