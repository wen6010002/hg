package cn.szhg.clickhouse.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import javax.sql.DataSource;

/**
 * @author szdx Hollis
 */
@Configuration
@MapperScan(basePackages = "cn.szhg.*.infrastructure.clickhouse.mapper", sqlSessionTemplateRef = "clickhouseSqlSessionTemplate")
public class ClickhouseConfiguration {


    // 将这个对象放入Spring容器中
    @Bean(name = "clickhouseDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.clickhouse")
    public DataSource clickhouseDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean
    @ConfigurationProperties(prefix = "mybatis.clickhouse.configuration")
    public MybatisConfiguration clickhouseMybatisConfiguration() {
        return new MybatisConfiguration();
    }

    @Bean
    public DataSourceTransactionManager clickhouseTransactionManager() {
        return new DataSourceTransactionManager(clickhouseDataSource());
    }

    @Bean
    public SqlSessionFactory clickhouseSqlSessionFactory() throws Exception {
        MybatisSqlSessionFactoryBean bean = new MybatisSqlSessionFactoryBean();
        bean.setDataSource(clickhouseDataSource());
        bean.setConfiguration(clickhouseMybatisConfiguration());
        bean.setPlugins(mybatisPlusInterceptor());
        bean.setMapperLocations(new PathMatchingResourcePatternResolver().getResources("classpath*:mapper/clickhouse/*.xml"));
        return bean.getObject();
    }

    @Bean
    public SqlSessionTemplate clickhouseSqlSessionTemplate() throws Exception {
        return new SqlSessionTemplate(clickhouseSqlSessionFactory());
    }

    @Bean(name = "clickhouseMybatisPlusInterceptor")
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        //分页插件
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.CLICK_HOUSE));
        return interceptor;
    }
}
