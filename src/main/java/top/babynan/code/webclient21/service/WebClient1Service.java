package top.babynan.code.webclient21.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import top.babynan.code.webclient21.entity.ApiResponse;
import top.babynan.code.webclient21.utils.JsonUtil;

import java.util.Map;

@Service
@Slf4j
public class WebClient1Service {
    @Autowired
    WebClient webClient1;
    ParameterizedTypeReference<ApiResponse<Map<String, Object>>> typeReference = new ParameterizedTypeReference<>() {
    };

    /**
     * GET 请求 /api/user
     */
    public String apiUserGet() {
        ApiResponse<Map<String, Object>> response = executeGet("/api/user");
        logResponse(response);
        return JsonUtil.toJson(response);
    }

    /**
     * POST 请求 /api/user
     */
    public String apiUserPost() {
        Map<String, String> body = Map.of(
                "name", "tom",
                "time", String.valueOf(System.currentTimeMillis())
        );
        ApiResponse<Map<String, Object>> response = executePost("/api/user", body);
        logResponse(response);
        return JsonUtil.toJson(response);
    }

    /**
     * 测试 WebClient 是否注入成功
     */
    public void testNull() {
        log.info("webClient1 instance: {}", webClient1);
        log.info("webClient1 as JSON: {}", JsonUtil.toJson(webClient1));
    }

    // ================== 私有工具方法 ==================

    private ApiResponse<Map<String, Object>> executeGet(String uri) {
        return webClient1.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(typeReference)
                .block();
    }

    private ApiResponse<Map<String, Object>> executePost(String uri, Object body) {
        return webClient1.post()
                .uri(uri)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(typeReference)
                .block();
    }

    private void logResponse(ApiResponse<Map<String, Object>> response) {
        log.info("Response: {}", JsonUtil.toJson(response));
    }
}