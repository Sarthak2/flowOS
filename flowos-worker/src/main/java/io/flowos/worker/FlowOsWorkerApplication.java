package io.flowos.worker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.flowos")
public class FlowOsWorkerApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowOsWorkerApplication.class, args);
    }
}
