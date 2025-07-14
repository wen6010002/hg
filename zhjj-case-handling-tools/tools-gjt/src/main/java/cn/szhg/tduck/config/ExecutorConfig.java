package cn.szhg.tduck.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.security.core.context.SecurityContextHolder;


import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * ExecutorConfig 自定义异步任务线程池配置
 * ‘@EnableAsync(proxyTargetClass=true)’ 用于开启对异步任务的支持
 *
 * @author WuChaoRun
 * @createTime 2024/1/5 16:15:37
 */
@Configuration
@EnableAsync(proxyTargetClass = true)
@Slf4j
public class ExecutorConfig {

    /**
     * 核心线程数目
     */
    private final Integer CORE_POOL_SIZE = 20;
    /**
     * 指定最大线程数,只有在缓冲队列满了之后才会申请超过核心线程数的线程
     */
    private final Integer MAX_POOL_SIZE = 300;
    /**
     * 队列中最大的数目*
     */
    private final Integer QUEUE_CAPACITY = 20;
    /**
     * 线程名称前缀*
     */
    private final String THREAD_NAME_PREFIX = "data-treasure-sys-async-";

    @Bean
    public InitializingBean initializingBean() {
        return () -> SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
    }


    @Bean(name = "asyncExecutor")
    public Executor asyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        //配置核心线程数
        executor.setCorePoolSize(CORE_POOL_SIZE);
        //配置最大线程数
        executor.setMaxPoolSize(MAX_POOL_SIZE);
        //配置队列大小
        executor.setQueueCapacity(QUEUE_CAPACITY);
        //配置线程池中的线程的名称前缀
        executor.setThreadNamePrefix(THREAD_NAME_PREFIX);
        // rejection-policy：当pool已经达到max size的时候，如何处理新任务
        // CALLER_RUNS：不在新线程中执行任务，而是有调用者所在的线程来执行
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.setThreadFactory(Thread.ofVirtual().name("current-zzh",0).factory());
        //执行初始化
        executor.initialize();
        return executor;
    }


//    @Bean(name = "fileExecutor")
//    public Executor fileExecutor() {
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//        //配置核心线程数
//        executor.setCorePoolSize(CORE_POOL_SIZE);
//        //配置最大线程数
//        executor.setMaxPoolSize(MAX_POOL_SIZE);
//        //配置队列大小
//        executor.setQueueCapacity(QUEUE_CAPACITY);
//        //配置线程池中的线程的名称前缀
//        executor.setThreadNamePrefix(THREAD_NAME_PREFIX);
//        // rejection-policy：当pool已经达到max size的时候，如何处理新任务
//        // CALLER_RUNS：不在新线程中执行任务，而是有调用者所在的线程来执行
//        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
//        executor.setThreadFactory(Thread.ofVirtual().name("current-zzh",0).factory());
//        //执行初始化
//        executor.initialize();
//        return executor;
//    }


//    @Bean(name = "saveExecutor")
//    public Executor saveExecutor() {
//        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
//        //配置核心线程数
//        executor.setCorePoolSize(CORE_POOL_SIZE);
//        //配置最大线程数
//        executor.setMaxPoolSize(MAX_POOL_SIZE);
//        //配置队列大小
//        executor.setQueueCapacity(QUEUE_CAPACITY);
//        //配置线程池中的线程的名称前缀
//        executor.setThreadNamePrefix(THREAD_NAME_PREFIX);
//        // rejection-policy：当pool已经达到max size的时候，如何处理新任务
//        // CALLER_RUNS：不在新线程中执行任务，而是有调用者所在的线程来执行
//        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
//        executor.setThreadFactory(Thread.ofVirtual().name("current-zzh",0).factory());
//        //执行初始化
//        executor.initialize();
//        return executor;
//    }

}
