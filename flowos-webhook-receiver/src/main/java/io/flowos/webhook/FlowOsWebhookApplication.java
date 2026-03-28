package io.flowos.webhook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.flowos")
public class FlowOsWebhookApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowOsWebhookApplication.class, args);
    }
}
