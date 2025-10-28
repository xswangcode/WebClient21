package top.babynan.code.webclient21.entity;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private Integer code;
    private String msg;
    private T data;
    private Long timestamp;
}