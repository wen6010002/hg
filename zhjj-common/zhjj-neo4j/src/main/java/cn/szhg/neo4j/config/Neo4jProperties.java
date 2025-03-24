package cn.szhg.neo4j.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Description
 *
 * @author 30597
 * @since 2025-02-15 23:31
 */
@ConfigurationProperties(prefix = Neo4jProperties.PREFIX)
public class Neo4jProperties {
    public static final String PREFIX = "neo4j";

    private String uri;
    private String username;
    private String password;

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
