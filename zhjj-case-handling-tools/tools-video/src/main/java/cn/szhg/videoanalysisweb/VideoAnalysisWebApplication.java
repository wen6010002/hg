package cn.szhg.videoanalysisweb;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableScheduling
@MapperScan("cn.szhg.**.mapper")
public class VideoAnalysisWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(VideoAnalysisWebApplication.class, args);
    }

}
