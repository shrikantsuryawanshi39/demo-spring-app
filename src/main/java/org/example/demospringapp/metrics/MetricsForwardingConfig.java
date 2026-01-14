package org.example.demospringapp.metrics;

import io.dazzleduck.sql.micrometer.MicrometerForwarder;
import io.dazzleduck.sql.micrometer.config.MicrometerForwarderConfig;
import io.micrometer.core.instrument.composite.CompositeMeterRegistry;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(MetricsForwardingProperties.class)
@ConditionalOnProperty(
        prefix = "metrics.forwarding",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = false
)
public class MetricsForwardingConfig {

    private static final Logger log =
            LoggerFactory.getLogger(MetricsForwardingConfig.class);

    private final MetricsForwardingProperties properties;
    private MicrometerForwarder micrometerForwarder;

    public MetricsForwardingConfig(MetricsForwardingProperties properties) {
        this.properties = properties;
    }

    @PostConstruct
    public void init() {
        MicrometerForwarderConfig config =
                MicrometerForwarderConfig.builder()
                        .applicationId(properties.applicationId())
                        .applicationName(properties.applicationName())
                        .applicationHost(properties.applicationHost())
                        .baseUrl(properties.baseUrl())
                        .username(properties.username())
                        .password(properties.password())
                        .targetPath(properties.targetPath())
                        .httpClientTimeout(properties.httpClientTimeout())
                        .stepInterval(properties.stepInterval())
                        .minBatchSize(properties.minBatchSize())
                        .maxBatchSize(properties.maxBatchSize())
                        .maxSendInterval(properties.maxSendInterval())
                        .maxInMemorySize(properties.maxInMemorySize())
                        .maxOnDiskSize(properties.maxOnDiskSize())
                        .retryCount(properties.retryCount())
                        .retryIntervalMillis(properties.retryIntervalMillis())
                        .transformations(properties.transformations())
                        .partitionBy(properties.partitionBy())
                        .enabled(properties.enabled())
                        .build();

        micrometerForwarder = new MicrometerForwarder(config);
        micrometerForwarder.start();

        log.info("Metrics forwarding initialized: baseUrl={}, targetPath={}, stepInterval={}",
                properties.baseUrl(),
                properties.targetPath(),
                properties.stepInterval());
    }

    @Bean
    public CompositeMeterRegistry micrometerRegistry() {
        return micrometerForwarder.getRegistry();
    }

    @PreDestroy
    public void shutdown() {
        if (micrometerForwarder != null) {
            micrometerForwarder.close();
        }
        log.info("Metrics forwarding shutdown complete");
    }
}
