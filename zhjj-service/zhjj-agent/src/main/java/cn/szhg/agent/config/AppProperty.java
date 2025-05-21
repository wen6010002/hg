package cn.szhg.agent.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperty {
    private final ApiTest apiTest = new ApiTest();

    @Data
    public static class ApiTest {
        private boolean enabled = true;
    }


}
