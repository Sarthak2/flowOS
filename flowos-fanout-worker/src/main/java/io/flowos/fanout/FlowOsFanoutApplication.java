package io.flowos.fanout;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.flowos")
public class FlowOsFanoutApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowOsFanoutApplication.class, args);
    }
}
