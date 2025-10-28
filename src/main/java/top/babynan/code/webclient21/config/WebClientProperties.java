package top.babynan.code.webclient21.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;


@Data
@Configuration
@ConfigurationProperties(prefix = "code.webclient")
public class WebClientProperties {

    private List<WebClientConfigItem> webClients;

    private Integer maxConnection;
    private Integer pendingAcquireMaxCount;
    private Integer pendingAcquireTimeout;

    @Data
    public static class WebClientConfigItem {
        private Boolean enable;
        private String name;
        private String url;
        private String appKey;
        private String secretKey;
        private Integer responseTimeout;
        private Integer connectionTimeout;
    }
}