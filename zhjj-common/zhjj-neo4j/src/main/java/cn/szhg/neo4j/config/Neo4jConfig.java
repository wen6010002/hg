package cn.szhg.neo4j.config;

import org.neo4j.driver.*;
import org.neo4j.driver.exceptions.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.neo4j.repository.config.EnableNeo4jRepositories;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-15 22:42
 */
@Configuration
@EnableNeo4jRepositories("cn.szhg.**.infrastructure.neo4j")
@EnableConfigurationProperties(Neo4jProperties.class)
public class Neo4jConfig {
    @Autowired
    private Neo4jProperties neo4jProperties;

    @Bean
    public Driver openDriver() {
        System.out.println("<------neo4j ------>");
        try {
            Config config = Config.builder()
                    .withoutEncryption()
                    .build();
            Driver driver = GraphDatabase.driver(neo4jProperties.getUri(), AuthTokens.basic(neo4jProperties.getUsername(), neo4jProperties.getPassword()), config);

            System.out.println("driver");
            System.out.println("<-----driver------->");
            return driver;
        } catch (ServiceUnavailableException e) {
            e.printStackTrace();
            System.out.println("Unable to create routing driver for URI: " + neo4jProperties.getUri() + "; e:" + e);
        }
        return null;
    }

    @Bean
    public Session openSession() {
        return openDriver().session();
    }
}
