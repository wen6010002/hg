package cn.szhg.agent.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperty {
    private final Security security = new Security();
    private final ApiLog apiLog = new ApiLog();
    private final ApiTest apiTest = new ApiTest();

    @Data
    public static class Security {
        private boolean enabled = true;
    }

    @Data
    public static class ApiTest {
        private boolean enabled = true;
    }

    /**
     * 接口日志配置
     */
    @Data
    public static class ApiLog {

        private boolean enabled = true;

    }

}
