package com.example.health_metric.health.metric;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.prometheusmetrics.PrometheusConfig;
import io.micrometer.prometheusmetrics.PrometheusMeterRegistry;
import org.springframework.stereotype.Component;

@Component
public class AppCustomMetrics {

    private final PrometheusMeterRegistry customRegistry;
    private Counter customCounter;

    public AppCustomMetrics() {
        this.customRegistry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);

    }

    public void recordRequest(String channel, String msisdn, String shortCode, Double duration) {
        Counter counter = Counter
                .builder("custom_requests_total")
                .description("Custom request count")
                .tag("channel", channel == null ? "" : channel)
                .tag("msisdn", msisdn == null ? "" : msisdn)
                .tag("shortCode", shortCode == null ? "" : shortCode)
                .tag("duration", duration == null ? "" : String.valueOf(duration))
                .register(customRegistry);

        counter.increment();
    }


    public void increment() {
        customCounter.increment();
    }

    public PrometheusMeterRegistry getRegistry() {
        return customRegistry;
    }
}