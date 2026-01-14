package org.example.demospringapp.logging;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties(prefix = "dazzleduck")
public class LogForwardingProperties {

    /* ======================
       Core
       ====================== */
    private boolean enabled = true;

    private String applicationId;
    private String applicationName;
    private String applicationHost;

    /* ======================
       Buffering & Scheduling
       ====================== */
    private int maxBufferSize = 10_000;
    private Duration pollInterval = Duration.ofSeconds(5);

    /* ======================
       Batching
       ====================== */
    private int minBatchSize = 1;
    private int maxBatchSize = 16 * 1024 * 1024; // 16 MB
    private Duration maxSendInterval = Duration.ofSeconds(1);

    /* ======================
       Memory / Disk limits
       ====================== */
    private long maxInMemorySize = 10 * 1024 * 1024;   // 10 MB
    private long maxOnDiskSize = 1L * 1024 * 1024 * 1024; // 1 GB

    /* ======================
       Retry
       ====================== */
    private int retryCount = 3;
    private int retryIntervalMillis = 1000;

    /* ======================
       Transformations / Partitioning
       ====================== */
    private List<String> transformations = new ArrayList<>();
    private List<String> partitionBy = new ArrayList<>();

    /* ======================
       HTTP
       ====================== */
    private Http http = new Http();

    public static class Http {
        private String baseUrl;
        private String targetPath;
        private String username;
        private String password;
        private Duration timeout = Duration.ofSeconds(5);

        public String getBaseUrl() { return baseUrl; }
        public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

        public String getTargetPath() { return targetPath; }
        public void setTargetPath(String targetPath) { this.targetPath = targetPath; }

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }

        public Duration getTimeout() { return timeout; }
        public void setTimeout(Duration timeout) { this.timeout = timeout; }
    }

    /* ======================
       Getters / Setters
       ====================== */

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }

    public String getApplicationName() { return applicationName; }
    public void setApplicationName(String applicationName) { this.applicationName = applicationName; }

    public String getApplicationHost() { return applicationHost; }
    public void setApplicationHost(String applicationHost) { this.applicationHost = applicationHost; }

    public int getMaxBufferSize() { return maxBufferSize; }
    public void setMaxBufferSize(int maxBufferSize) { this.maxBufferSize = maxBufferSize; }

    public Duration getPollInterval() { return pollInterval; }
    public void setPollInterval(Duration pollInterval) { this.pollInterval = pollInterval; }

    public int getMinBatchSize() { return minBatchSize; }
    public void setMinBatchSize(int minBatchSize) { this.minBatchSize = minBatchSize; }

    public int getMaxBatchSize() { return maxBatchSize; }
    public void setMaxBatchSize(int maxBatchSize) { this.maxBatchSize = maxBatchSize; }

    public Duration getMaxSendInterval() { return maxSendInterval; }
    public void setMaxSendInterval(Duration maxSendInterval) { this.maxSendInterval = maxSendInterval; }

    public long getMaxInMemorySize() { return maxInMemorySize; }
    public void setMaxInMemorySize(long maxInMemorySize) { this.maxInMemorySize = maxInMemorySize; }

    public long getMaxOnDiskSize() { return maxOnDiskSize; }
    public void setMaxOnDiskSize(long maxOnDiskSize) { this.maxOnDiskSize = maxOnDiskSize; }

    public int getRetryCount() { return retryCount; }
    public void setRetryCount(int retryCount) { this.retryCount = retryCount; }

    public int getRetryIntervalMillis() { return retryIntervalMillis; }
    public void setRetryIntervalMillis(int retryIntervalMillis) {
        this.retryIntervalMillis = retryIntervalMillis;
    }

    public List<String> getTransformations() { return transformations; }
    public void setTransformations(List<String> transformations) {
        this.transformations = transformations;
    }

    public List<String> getPartitionBy() { return partitionBy; }
    public void setPartitionBy(List<String> partitionBy) {
        this.partitionBy = partitionBy;
    }

    public Http getHttp() { return http; }
    public void setHttp(Http http) { this.http = http; }
}
