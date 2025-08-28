//package cn.szhg.tduck.config;
//
//import cn.hutool.core.util.NumberUtil;
//import cn.hutool.core.util.StrUtil;
////import com.wix.mysql.EmbeddedMysql;
////import com.wix.mysql.ScriptResolver;
////import com.wix.mysql.config.MysqldConfig;
//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.PreDestroy;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.context.annotation.Configuration;
//
//
//
////import static com.wix.mysql.EmbeddedMysql.anEmbeddedMysql;
////import static com.wix.mysql.config.Charset.UTF8;
////import static com.wix.mysql.config.MysqldConfig.aMysqldConfig;
////import static com.wix.mysql.distribution.Version.v8_0_11;
//
///**
// * MysqlEmbeddedConfig
// *
// * @author WuChaoRun
// * @createTime 2024/3/7 17:15:25
// */
//@Slf4j
//@Configuration
//@ConditionalOnProperty(value = "spring.datasource.embedded", havingValue = "true")
//public class MysqlEmbeddedConfig {
////    private EmbeddedMysql mysql;
//    @Value("${spring.datasource.url:jdbc:mysql://127.0.0.1:18806/treasure?useSSL=false&useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&tinyInt1isBit=false&rewriteBatchedStatements=true}")
//    private String embeddedMysqlUrl;
//    @Value("${spring.datasource.username:root}")
//    private String embeddedMysqlUsername;
//    @Value("${spring.datasource.password:123456}")
//    private String embeddedMysqlPassword;
//
////    @PostConstruct
////    public void launchDb() {
////        int embeddedMysqlPort = getPortByUrl(embeddedMysqlUrl);
////        //mysql版本
////        MysqldConfig config = aMysqldConfig(v8_0_11)
////                .withCharset(UTF8)
////                //端口号
////                .withPort(embeddedMysqlPort)
////                //用户名密码
////                .withUser(embeddedMysqlUsername, embeddedMysqlPassword)
////                //时区
////                .withTimeZone("Asia/Shanghai")
////                //超时
////                .withTimeout(1, TimeUnit.MINUTES)
////                .withServerVariable("max_connect_errors", 666)
////                .withTempDir("treasureData\\mysqlDb")
////                .build();
////        log.info("内嵌数据库MySQL的配置生成中...{}", config.toString());
////        mysql = anEmbeddedMysql(config)
//////                //初始化数据表结构，表数据存放位置为项目的 data-treasure-back\tduck-api\src\main\resources\db\tduck-embedded-treasure.sql
//////                .addSchema("treasure", ScriptResolver.classPathScript("db/tduck-embedded-treasure.sql"))
////                .addSchema("treasure", ScriptResolver.classPathScript("doc/db/tduck-embedded-treasure-only-table.sql"))
////                .start();
////        System.out.println("================================================ >>> 内嵌数据库MySQL 启动成功 >>>");
////        log.info("内嵌数据库MySQL的配置如下:{}", mysql.getConfig().toString());
////    }
////
////    @PreDestroy
////    public void stopDb() {
////        mysql.stop();
////    }
//
//    /**
//     * 根据数据库url获取其端口号*
//     *
//     * @param url 数据库url
//     * @return 端口号
//     */
//    public static int getPortByUrl(String url) {
//        String dbUrl = StrUtil.removePrefix(url, "jdbc:mysql://");
//        int port = 8806;
//        String portStr = dbUrl.split(":")[1].split("/")[0];
//        if (NumberUtil.isNumber(portStr)) {
//            port = Integer.parseInt(portStr);
//        }
//        return port;
//    }
//}
