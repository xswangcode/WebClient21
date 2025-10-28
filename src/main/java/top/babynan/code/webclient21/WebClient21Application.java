package top.babynan.code.webclient21;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import top.babynan.code.webclient21.config.WebClientProperties;

import java.util.Map;

@SpringBootApplication
public class WebClient21Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(WebClient21Application.class, args);
        Map<String, WebClientProperties> beansOfType = run.getBeansOfType(WebClientProperties.class);
        System.out.println(beansOfType.toString());
    }

}
