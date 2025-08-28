//package cn.szhg.tduck.config;
//
//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.PreDestroy;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.stereotype.Component;
////import redis.embedded.RedisServer;
//
///**
// * RedisServerMock
// *
// * @author WuChaoRun
// * @createTime 2024/3/7 10:41:31
// */
//@Slf4j
//@Component
//@ConditionalOnProperty(value = "spring.redis.embedded", havingValue = "true")
//public class RedisServerMock {
//
////    private RedisServer redisServer;
////    @Value("${spring.redis.port:36379}")
////    private int embeddedRedisPort;
////    @Value("${spring.redis.host:localhost}")
////    private String embeddedRedisHost;
////    @Value("${spring.redis.password:123456}")
////    private String embeddedRedisPassword;
////
////    /**
////     * 构造方法之后执行.
////     */
////    @PostConstruct
////    public void startRedis() {
////        //redisServer = new RedisServer(6379);
//////         绑定端口、ip、密码
////        redisServer = RedisServer.builder()
////                .port(embeddedRedisPort)
////                .setting("bind " + embeddedRedisHost)
////                .setting("requirepass " + embeddedRedisPassword)
////                .build();
////        redisServer.start();
////        System.out.println("================================================ >>>  内嵌embeddedRedis启动成功 >>>  ");
////        log.info("内嵌embeddedRedis的配置如下:bindHost={},port={},password={}", embeddedRedisHost, embeddedRedisPort, embeddedRedisPassword);
////    }
////
////    /**
////     * 析构方法之后执行.
////     */
////    @PreDestroy
////    public void stopRedis() {
////        redisServer.stop();
////    }
//
//}
