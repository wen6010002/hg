package cn.szhg.neo4j.config;

import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * Neo4j配置类
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Configuration
public class Neo4jConfig {
    
    @Value("${neo4j.uri:bolt://localhost:7687}")
    private String uri;
    
    @Value("${neo4j.username:neo4j}")
    private String username;
    
    @Value("${neo4j.password:neo4j}")
    private String password;
    
    @Bean
    public Driver neo4jDriver() {
        Config config = Config.builder()
                .withMaxConnectionLifetime(30, TimeUnit.MINUTES)
                .withMaxConnectionPoolSize(50)
                .withConnectionAcquisitionTimeout(2, TimeUnit.MINUTES)
                .withConnectionTimeout(10, TimeUnit.SECONDS)
                .withMaxTransactionRetryTime(15, TimeUnit.SECONDS)
                .build();
        
        return GraphDatabase.driver(uri, AuthTokens.basic(username, password), config);
    }
}