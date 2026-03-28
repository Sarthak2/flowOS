package io.flowos.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.flowos")
public class FlowOsApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowOsApiApplication.class, args);
    }
}
