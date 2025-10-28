package top.babynan.code.webclient21.config;

import io.netty.channel.ChannelOption;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

import java.time.Duration;

@Slf4j
@Configuration
public class WebClientAutoConfig {

    private final WebClientProperties properties;
    private final ConfigurableListableBeanFactory beanFactory;

    public WebClientAutoConfig(WebClientProperties properties, ConfigurableListableBeanFactory beanFactory) {
        this.properties = properties;
        this.beanFactory = beanFactory;
    }

    @PostConstruct
    public void initWebClients() {
        if (properties.getWebClients() == null || properties.getWebClients().isEmpty()) {
            log.warn("未找到 webClient 配置！");
            return;
        }

        // 公共连接池
        ConnectionProvider provider = ConnectionProvider.builder("shared-http-pool")
                .maxConnections(properties.getMaxConnection() != null ? properties.getMaxConnection() : 200)
                .pendingAcquireMaxCount(properties.getPendingAcquireMaxCount() != null ? properties.getPendingAcquireMaxCount() : 50)
                .pendingAcquireTimeout(Duration.ofSeconds(properties.getPendingAcquireTimeout() != null ? properties.getPendingAcquireTimeout() : 5))
                .build();

        for (WebClientProperties.WebClientConfigItem item : properties.getWebClients()) {
            if (item.getEnable() == null || !item.getEnable()) {
                continue;
            }

            HttpClient httpClient = HttpClient.create(provider)
                    .responseTimeout(Duration.ofSeconds(item.getResponseTimeout() != null ? item.getResponseTimeout() : 10))
                    .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, (item.getConnectionTimeout() != null ? item.getConnectionTimeout() : 5) * 1000);

            WebClient webClient = WebClient.builder()
                    .clientConnector(new ReactorClientHttpConnector(httpClient))
                    .baseUrl(item.getUrl())
                    .build();

            beanFactory.registerSingleton(item.getName(), webClient);
            log.info("注册 WebClient Bean: {} 成功！", item.getName());
        }
    }
}
