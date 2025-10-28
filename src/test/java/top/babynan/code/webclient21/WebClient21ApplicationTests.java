package top.babynan.code.webclient21;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import top.babynan.code.webclient21.service.WebClient1Service;

@SpringBootTest
class WebClient21ApplicationTests {

    @Autowired
    WebClient1Service service;

    @Test
    void contextLoads() {
    }

    @Test
    void testGet() {
        service.apiUserGet();
    }

    @Test
    void testPost() {
        service.apiUserPost();
    }

    @Test
    void testnull() {
        service.testNull();
    }

}
