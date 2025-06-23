package cn.szhg.tduck.config;

//import cn.szhg.tduck.framework.datapermission.interceptor.PlusDataPermissionInterceptor;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.BlockAttackInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;

import org.apache.ibatis.mapping.DatabaseIdProvider;
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Properties;

/**
 * mybaits-plus 配置文件
 *
 * @author smalljop
 * @description mybaits plus 配置文件
 * @create 2019-12-10 16:28
 **/
@EnableTransactionManagement
@Configuration
public class MybatisPlusConfig {

    /**
     * 新的分页插件,一缓和二缓遵循mybatis的规则,需要设置
     * MybatisConfiguration#useDeprecatedExecutor = false 避免缓存出现问题(该属性会在旧插件移除后一同移除)
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
//        添加数据权限插件
//        interceptor.addInnerInterceptor(dataPermissionInterceptor());
        //        添加分页插件
        interceptor.addInnerInterceptor(paginationInnerInterceptor());
        // 添加防止全表更新与删除插件
        interceptor.addInnerInterceptor(new BlockAttackInnerInterceptor());
//        添加乐观锁插件 （mybatis3.4.0以上时使用）
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());
        return interceptor;
    }

//    /**
//     * 数据权限拦截器
//     */
//    public PlusDataPermissionInterceptor dataPermissionInterceptor() {
//        return new PlusDataPermissionInterceptor();
//    }

    /**
     * 分页插件，自动识别数据库类型
     */
    public PaginationInnerInterceptor paginationInnerInterceptor() {
        PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor();
        // 设置最大单页限制数量，默认 500 条，-1 不受限制
        paginationInnerInterceptor.setMaxLimit(-1L);
        // 分页合理化
        paginationInnerInterceptor.setOverflow(true);
        return paginationInnerInterceptor;
    }

   /* *//**
     * mybatis多数据支持配置
     *
     * @return DatabaseIdProvider
     *//*
    @Bean
    public DatabaseIdProvider databaseIdProvider() {
        DatabaseIdProvider databaseIdProvider = new VendorDatabaseIdProvider();
        Properties p = new Properties();
        p.setProperty("Oracle", "oracle");
        p.setProperty("MySQL", "mysql");
        p.setProperty("PostgreSQL", "pgsql");
        p.setProperty("DB2", "db2");
        p.setProperty("SQL Server", "sqlserver");
        p.setProperty("DM DBMS", "dm");
        databaseIdProvider.setProperties(p);
        return databaseIdProvider;
    }*/

}
