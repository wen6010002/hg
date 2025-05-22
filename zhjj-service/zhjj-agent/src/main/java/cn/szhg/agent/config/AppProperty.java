package cn.szhg.agent.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperty {
    private final ApiTest apiTest = new ApiTest();
    private final ApiSecurity apiSecurity = new ApiSecurity();


    @Data
    public static class ApiTest {
        private boolean enabled = true;
    }
    @Data
    public static class ApiSecurity {
        private boolean enabled = true;
    }


}
