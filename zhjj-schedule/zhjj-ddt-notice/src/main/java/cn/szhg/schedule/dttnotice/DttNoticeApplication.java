package cn.szhg.schedule.dttnotice;

import cn.szhg.schedule.dttnotice.infrastructure.feign.clients.MsgFeignClient;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(clients = {MsgFeignClient.class})
@MapperScan("cn.szhg.scheduleDttnotice.infrastructure.mysql.mapper")
public class DttNoticeApplication {



    public static void main(String[] args) {
        SpringApplication.run(DttNoticeApplication.class, args);
        System.out.println();
    }
}
