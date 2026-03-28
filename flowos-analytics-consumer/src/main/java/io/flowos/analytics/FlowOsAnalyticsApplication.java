package io.flowos.analytics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.flowos")
public class FlowOsAnalyticsApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowOsAnalyticsApplication.class, args);
    }
}
