//package cn.szhg.tduck.police.configuration;
//
//
//import com.baomidou.mybatisplus.annotation.DbType;
//import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
//import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
//import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
//import org.apache.ibatis.reflection.MetaObject;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.Date;
//
//@Configuration
//public class DataBaseConfiguration {
//    /**
//     * Mybatis-Plus H2分页插件
//     */
//    public MybatisPlusInterceptor mybatisPlusInterceptor(){
//        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
//        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.H2));
//        return interceptor;
//    }
//
//    /**
//     * Mybatis-Plus 源数据自动填充类
//     */
//    public MyMetaObjectHandler myMetaObjectHandler(){
//        return new MyMetaObjectHandler();
//    }
//
//    static class MyMetaObjectHandler implements MetaObjectHandler {
//        @Override
//        public void insertFill(MetaObject metaObject) {
//            strictInsertFill(metaObject,"createTime", Date::new,Date.class);
//            strictInsertFill(metaObject,"updateTime",Date::new,Date.class);
//        }
//
//        @Override
//        public void updateFill(MetaObject metaObject) {
//            strictInsertFill(metaObject,"updateTime",Date::new,Date.class);
//        }
//    }
//
//}
