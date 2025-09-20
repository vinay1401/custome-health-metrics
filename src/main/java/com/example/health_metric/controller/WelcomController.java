package com.example.health_metric.controller;

import com.example.health_metric.health.metric.AppCustomMetrics;
import com.example.health_metric.health.metric.CustomMetrics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class WelcomController {

    @Autowired
    private CustomMetrics customMetrics;

    @Autowired
    private AppCustomMetrics customMetric;

    @GetMapping("/hi")
    public String sayHi(){
        customMetric.recordRequest("USSD", "123456987", "*1256", 0.75);
        customMetrics.recordRequest("USSD", "123456987", "*1256", 0.75);
        return "Hi";
    }
}
