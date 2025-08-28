package cn.szhg.tduck.config;

import jakarta.annotation.Resource;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurerSupport;
import org.springframework.security.concurrent.DelegatingSecurityContextExecutor;

import java.util.concurrent.Executor;

/**
 * SecurityAsyncConfig 异步任务配置
 *
 * @author WuChaoRun
 * &#064;createTime  2024/1/5 16:13:01
 */
@Configuration
public class SecurityAsyncConfig extends AsyncConfigurerSupport {

    @Resource
    private Executor asyncExecutor;

    @NotNull
    @Override
    public Executor getAsyncExecutor() {
        return new DelegatingSecurityContextExecutor(asyncExecutor);
    }

}
