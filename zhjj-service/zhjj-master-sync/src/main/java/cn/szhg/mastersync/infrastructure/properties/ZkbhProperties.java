package cn.szhg.mastersync.infrastructure.properties;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-28 14:01
 */
@Component
@ConfigurationProperties(prefix = "zkbh.properties")
@Slf4j
@Data
public class ZkbhProperties {

    private Integer systemFlag = 1;

    private Boolean flagAllHistory = false;

    private String aprovalUsername;


}
