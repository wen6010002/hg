package cn.szhg.tduck;

import cn.hutool.core.lang.generator.SnowflakeGenerator;
import org.apache.ibatis.annotations.Mapper;
import org.jetbrains.annotations.NotNull;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanNameGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Objects;

@SpringBootApplication
@MapperScan(basePackages ={"cn.szhg.tduck.framework.accout_auth.mapper","cn.szhg.tduck.framework.envconfig.mapper","cn.szhg.tduck.framework.webhook.mapper","cn.szhg.tduck.system.mapper","cn.szhg.tduck.treasure.mapper","cn.szhg.tduck.police.mapper"})
@EnableAsync
@EnableTransactionManagement
public class SzhgTduckApplication {
    public static void main(String[] args) {
        SpringApplication.run(SzhgTduckApplication.class, args);
    }


    /*public static class CustomGenerator implements BeanNameGenerator {
        @NotNull
        @Override
        public String generateBeanName(BeanDefinition definition, @NotNull BeanDefinitionRegistry registry) {
            return Objects.requireNonNull(definition.getBeanClassName());
        }
    }*/

    /**
     * 雪花生成器
     * @return
     */
    /*@Bean
    public SnowflakeGenerator snowflakeGenerator() {
        return new SnowflakeGenerator(1, 1);
    }*/

}
