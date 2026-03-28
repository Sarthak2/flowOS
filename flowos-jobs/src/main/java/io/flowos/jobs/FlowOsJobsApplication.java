package io.flowos.jobs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = "io.flowos")
@EnableScheduling
public class FlowOsJobsApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowOsJobsApplication.class, args);
    }
}
