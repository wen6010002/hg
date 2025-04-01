package cn.szhg.notice;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SZhgNoticeApplication {
    public static void main(String[] args) {
        SpringApplication.run(SZhgNoticeApplication.class, args);
        System.out.println();
    }
}
