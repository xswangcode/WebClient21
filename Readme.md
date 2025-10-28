# WebClient21

轻量化 Spring Boot WebClient 封装示例，提供 GET/POST 调用、日志统一管理及连接池支持，便于快速集成外部 REST API。

# 版本：jdk21 + springboot3.5.7

---

## 功能

- 标准化 GET/POST 接口调用
- JSON 自动序列化/反序列化
- 可复用 WebClient 连接池，高并发稳定
- 统一日志输出，便于调试
- 单元测试示例，使用springboot test 简单测试

---

## 快速使用

**配置**（`application.yml`）：

```yaml
code:
  webclient:
    xxx: xxx # 公共参数
    webClients:
      - enable: true
        name: webClient1
        url: http://localhost:3000
        appKey: TESTKEY
        secretKey: TESTSECRET
        responseTimeout: 10
        connectionTimeout: 5

```

使用方式：

1. 配置yml中WebClient 配置
2. 再项目中注入WebClient对象，变量名`必须`为${code.webclient.webClients[x].name}
3. 封装自己的接口。

主要是为了项目中对接不同的第三方接口，每次创建比较繁琐。使用的时候可以用Service对每个第三方接口再封装，比如某些项目需要key,签名等等。