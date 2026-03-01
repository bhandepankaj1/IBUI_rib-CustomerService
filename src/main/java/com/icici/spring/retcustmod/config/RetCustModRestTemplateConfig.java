package com.icici.spring.retcustmod.config;

import java.time.Duration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RetCustModRestTemplateConfig {

    private static final Logger log = LoggerFactory.getLogger(RetCustModRestTemplateConfig.class);

    @Bean("retCustModRestTemplate")
    public RestTemplate retCustModRestTemplate() {
        log.info("Initializing retCustModRestTemplate bean");
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(10));
        factory.setReadTimeout(Duration.ofSeconds(30));
        return new RestTemplate(factory);
    }
}
