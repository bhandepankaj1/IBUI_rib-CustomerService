package com.icici.spring.cardlimit.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class CardLimitRestTemplateConfig {

    private static final Logger log = LoggerFactory.getLogger(CardLimitRestTemplateConfig.class);

    @Bean("cardLimitRestTemplate")
    public RestTemplate cardLimitRestTemplate() {
        log.info("Initializing cardLimitRestTemplate bean with custom timeout settings");

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10_000);
        factory.setReadTimeout(30_000);

        RestTemplate restTemplate = new RestTemplate(factory);
        log.info("cardLimitRestTemplate bean initialized successfully");

        return restTemplate;
    }
}
