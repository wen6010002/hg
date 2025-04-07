package cn.szhg.schedule.dttnotice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DttNoticeApplication {



    public static void main(String[] args) {
        SpringApplication.run(DttNoticeApplication.class, args);
    }
}
