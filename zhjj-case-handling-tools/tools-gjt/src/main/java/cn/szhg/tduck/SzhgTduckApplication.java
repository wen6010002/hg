package cn.szhg.tduck;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan(basePackages ={"cn.szhg.tduck.framework.accout_auth.mapper","cn.szhg.tduck.framework.envconfig.mapper","cn.szhg.tduck.framework.webhook.mapper","cn.szhg.tduck.system.mapper","cn.szhg.tduck.treasure.mapper"})
public class SzhgTduckApplication {
    public static void main(String[] args) {
        SpringApplication.run(SzhgTduckApplication.class,args);
    }
}
