package cn.szhg.mastersync.infrastructure.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-22 14:36
 */
@Data
@RefreshScope
@Configuration
@ConfigurationProperties(prefix = "notice")
public class NoticeProperties {
    /**
     * 需要发送通知的部门名称
     */
    private List<String> filterDeptName = List.of("监察室", "纪检组", "综合科", "人事政工", "巡察科", "领导");
    /**
     * 需要发送通知的用户名
     */
    private List<String> usernames = List.of();
}
