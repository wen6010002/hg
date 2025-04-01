package com.xxl.job.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CoreJobApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoreJobApplication.class, args);
        System.out.println();
    }
}
