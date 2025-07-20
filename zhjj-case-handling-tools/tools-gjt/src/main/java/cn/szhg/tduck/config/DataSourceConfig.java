//package cn.szhg.tduck.config;
//
//import com.zaxxer.hikari.HikariDataSource;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.sql.DataSource;
//
//@Configuration
//public class DataSourceConfig {
//
//
//    @Bean
//    @ConfigurationProperties(prefix = "spring.datasource.hikari")
//    public DataSource dataSource() {
//        int cpuCores = Runtime.getRuntime().availableProcessors();
//
//        // 动态配置连接池大小
//        int minimumIdle = cpuCores * 2;   // 例如：每个核心2个空闲连接
//        int maximumPoolSize = cpuCores * 10; // 例如：每个核心最多10个连接
//
//        HikariDataSource dataSource = DataSourceBuilder
//                .create()
//                .type(HikariDataSource.class)
//                .build();
//
//        dataSource.setMinimumIdle(minimumIdle);
//        dataSource.setMaximumPoolSize(maximumPoolSize);
//
//        return dataSource;
//    }
//
//}
