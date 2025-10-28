package top.babynan.code.webclient21.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.json.JsonMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import top.babynan.code.webclient21.entity.ApiResponse;

import java.util.Map;
import java.util.Optional;


@Slf4j
public class JsonUtil {
    public static final ParameterizedTypeReference<ApiResponse<Map<String, Object>>> typeReference = new ParameterizedTypeReference<>() {
    };

    private static final JsonMapper JSON_MAPPER = new JsonMapper();


    /**
     * JSON字符串转对象（普通方法，失败返回 null）
     */
    public static <T> T readValue(String json, Class<T> clazz) {
        if (json == null || clazz == null) return null;
        try {
            return JSON_MAPPER.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            log.error("JSON解析失败: json={}, clazz={}", json, clazz, e);
            return null;
        }
    }

    /**
     * JSON字符串转复杂类型（List、Map 等），失败返回 null
     */
    public static <T> T readValue(String json, TypeReference<T> typeReference) {
        if (json == null || typeReference == null) return null;
        try {
            return JSON_MAPPER.readValue(json, typeReference);
        } catch (JsonProcessingException e) {
            log.error("JSON解析失败: json={}, typeReference={}", json, typeReference, e);
            return null;
        }
    }

    /**
     * JSON字符串转 JavaType 对象（支持更复杂泛型），失败返回 null
     */
    public static <T> T readValue(String json, JavaType javaType) {
        if (json == null || javaType == null) return null;
        try {
            return JSON_MAPPER.readValue(json, javaType);
        } catch (JsonProcessingException e) {
            log.error("JSON解析失败: json={}, javaType={}", json, javaType, e);
            return null;
        }
    }

    /**
     * JSON -> Optional 对象
     */
    public static <T> Optional<T> readValueOptional(String json, Class<T> clazz) {
        if (json == null || clazz == null) return Optional.empty();
        try {
            return Optional.ofNullable(JSON_MAPPER.readValue(json, clazz));
        } catch (JsonProcessingException e) {
            log.error("JSON解析失败: json={}, clazz={}", json, clazz, e);
            return Optional.empty();
        }
    }

    /**
     * JSON -> Optional 对象（支持 List/Map 等复杂类型）
     */
    public static <T> Optional<T> readValueOptional(String json, TypeReference<T> typeReference) {
        if (json == null || typeReference == null) return Optional.empty();
        try {
            return Optional.ofNullable(JSON_MAPPER.readValue(json, typeReference));
        } catch (JsonProcessingException e) {
            log.error("JSON解析失败: json={}, typeReference={}", json, typeReference, e);
            return Optional.empty();
        }
    }

    /**
     * JSON -> Optional 对象（支持 JavaType 更复杂泛型）
     */
    public static <T> Optional<T> readValueOptional(String json, JavaType javaType) {
        if (json == null || javaType == null) return Optional.empty();
        try {
            return Optional.ofNullable(JSON_MAPPER.readValue(json, javaType));
        } catch (JsonProcessingException e) {
            log.error("JSON解析失败: json={}, javaType={}", json, javaType, e);
            return Optional.empty();
        }
    }

    /**
     * 对象 -> JSON 字符串，失败返回 null
     */
    public static String toJson(Object obj) {
        if (obj == null) return null;
        try {
            return JSON_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.error("对象序列化为 JSON 失败: obj={}", obj, e);
            return null;
        }
    }
}