package cn.szhg.neo4j;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * Neo4j启动类
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@SpringBootApplication(exclude = {
    DataSourceAutoConfiguration.class
}, scanBasePackages = "cn.szhg.neo4j")
public class Neo4jApplication {
    public static void main(String[] args) {
        SpringApplication.run(Neo4jApplication.class, args);
    }
}