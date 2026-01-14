package org.example.demospringapp.metrics;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.List;

@ConfigurationProperties(prefix = "metrics.forwarding")
public record MetricsForwardingProperties(

        boolean enabled,

        String baseUrl,
        String username,
        String password,
        String targetPath,
        Duration httpClientTimeout,

        Duration stepInterval,

        long minBatchSize,
        long maxBatchSize,
        Duration maxSendInterval,
        long maxInMemorySize,
        long maxOnDiskSize,

        int retryCount,
        long retryIntervalMillis,

        List<String> transformations,
        List<String> partitionBy,

        String applicationId,
        String applicationName,
        String applicationHost
) {
    public MetricsForwardingProperties {
        if (baseUrl == null) baseUrl = "http://localhost:8081";
        if (username == null) username = "admin";
        if (password == null) password = "admin";
        if (targetPath == null) targetPath = "metric";

        if (httpClientTimeout == null) httpClientTimeout = Duration.ofSeconds(30);
        if (stepInterval == null) stepInterval = Duration.ofSeconds(10);
        if (maxSendInterval == null) maxSendInterval = Duration.ofSeconds(2);

        if (transformations == null) transformations = List.of();
        if (partitionBy == null) partitionBy = List.of();

        if (applicationId == null) applicationId = "demo-app";
        if (applicationName == null) applicationName = "demo-spring-app";
        if (applicationHost == null) applicationHost = "localhost";

        if (minBatchSize == 0) minBatchSize = 1024 * 1024;
        if (maxBatchSize == 0) maxBatchSize = 8 * 1024 * 1024;
        if (maxInMemorySize == 0) maxInMemorySize = 10 * 1024 * 1024;
        if (maxOnDiskSize == 0) maxOnDiskSize = 1024 * 1024 * 1024L;

        if (retryCount == 0) retryCount = 10;
        if (retryIntervalMillis == 0) retryIntervalMillis = 10;
    }
}
