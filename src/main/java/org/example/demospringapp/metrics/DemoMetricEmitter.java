package org.example.demospringapp.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.composite.CompositeMeterRegistry;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DemoMetricEmitter {

    private final Counter demoCounter;

    public DemoMetricEmitter(CompositeMeterRegistry registry) {
        this.demoCounter = registry.counter("demo.heartbeat.counter");
    }

    @Scheduled(fixedRate = 2000)
    public void tick() {
        demoCounter.increment();
    }
}
