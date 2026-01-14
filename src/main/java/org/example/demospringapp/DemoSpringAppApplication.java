package org.example.demospringapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoSpringAppApplication {

    private static final Logger log = LoggerFactory.getLogger(DemoSpringAppApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringAppApplication.class, args);
        System.out.println("DemoSpringAppApplication started");

        // logging few logs
        log.info("Hello from Demo Spring App");
        log.warn("This is a warning");
        log.error("This is an error");
    }

//
}
