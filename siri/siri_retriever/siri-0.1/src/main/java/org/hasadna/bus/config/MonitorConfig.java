package org.hasadna.bus.config;

import io.micrometer.core.instrument.Clock;
import io.micrometer.datadog.DatadogConfig;
import io.micrometer.datadog.DatadogMeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import java.time.Duration;

@Configuration
public class //@Profile({"production"})
MonitorConfig {

    @Autowired
    private Environment env;

    @Bean
    DatadogMeterRegistry registry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
