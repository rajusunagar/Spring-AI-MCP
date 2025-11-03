package com.springai.orchestrator.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.springai.orchestrator")
public class OpenFeignConfig {
}