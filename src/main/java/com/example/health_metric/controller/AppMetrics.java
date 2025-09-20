package com.example.health_metric.controller;

import com.example.health_metric.health.metric.AppCustomMetrics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppMetrics {
    @Autowired
    private AppCustomMetrics customMetrics;

    @GetMapping(path="/metrics", produces = "text/plain; version=0.0.4")
    public String customMetric() {
        return customMetrics.getRegistry().scrape();
    }
}
