package org.example.demospringapp.logging;

import io.dazzleduck.sql.logback.LogBuffer;
import io.dazzleduck.sql.logback.LogForwarder;
import io.dazzleduck.sql.logback.LogForwarderConfig;
import io.dazzleduck.sql.logback.LogForwardingAppender;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(LogForwardingProperties.class)
@ConditionalOnProperty(
        prefix = "dazzleduck",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = false
)
public class LogForwardingConfig {

    private static final Logger log =
            LoggerFactory.getLogger(LogForwardingConfig.class);

    private final LogForwardingProperties props;
    private LogForwarder logForwarder;

    public LogForwardingConfig(LogForwardingProperties props) {
        this.props = props;
    }

    @PostConstruct
    public void init() {

        // 1️⃣ Configure Logback appender
        LogForwardingAppender.configure(
                props.getApplicationId(),
                props.getApplicationName(),
                props.getApplicationHost(),
                props.getMaxBufferSize(),
                props.isEnabled()
        );

        // 2️⃣ Build LogForwarderConfig
        LogForwarderConfig config = LogForwarderConfig.builder()
                .applicationId(props.getApplicationId())
                .applicationName(props.getApplicationName())
                .applicationHost(props.getApplicationHost())

                .baseUrl(props.getHttp().getBaseUrl())
                .targetPath(props.getHttp().getTargetPath())
                .username(props.getHttp().getUsername())
                .password(props.getHttp().getPassword())
                .httpClientTimeout(props.getHttp().getTimeout())

                .maxBufferSize(props.getMaxBufferSize())
                .pollInterval(props.getPollInterval())

                .minBatchSize(props.getMinBatchSize())
                .maxBatchSize(props.getMaxBatchSize())
                .maxSendInterval(props.getMaxSendInterval())

                .maxInMemorySize(props.getMaxInMemorySize())
                .maxOnDiskSize(props.getMaxOnDiskSize())

                .retryCount(props.getRetryCount())
                .retryIntervalMillis(props.getRetryIntervalMillis())

                .transformations(props.getTransformations())
                .partitionBy(props.getPartitionBy())

                .enabled(props.isEnabled())
                .build();

        // 3️⃣ Use shared buffer from appender
        LogBuffer buffer = LogForwardingAppender.getBuffer();

        // 4️⃣ Start forwarder
        logForwarder = new LogForwarder(config, buffer);
        logForwarder.start();

        log.info("DazzleDuck log forwarding started: baseUrl={}, targetPath={}",
                props.getHttp().getBaseUrl(),
                props.getHttp().getTargetPath());
    }

    @PreDestroy
    public void shutdown() {
        if (logForwarder != null) {
            logForwarder.close();
        }
        log.info("DazzleDuck log forwarding stopped");
    }
}
