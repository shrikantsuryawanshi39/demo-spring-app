package org.example.demospringapp.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class DemoLogProducer {

    private static final Logger log = LoggerFactory.getLogger(DemoLogProducer.class);

    @Scheduled(fixedRate = 1000)
    public void logSomething() {
        log.info("Demo heartbeat log at {}", Instant.now());
    }
}
