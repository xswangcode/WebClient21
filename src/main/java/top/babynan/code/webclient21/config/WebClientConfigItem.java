package top.babynan.code.webclient21.config;

import lombok.Data;

@Data
public class WebClientConfigItem {
    private Boolean enable;
    private String name;            // Bean 名称
    private String url;             // 基础 URL
    private String appKey;
    private String secretKey;
    private Integer responseTimeout;  // 秒
    private Integer connectionTimeout; // 秒
}