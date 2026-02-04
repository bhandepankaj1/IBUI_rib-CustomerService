package com.icici.spring.fetchdebitcardlimit.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class FetchDebitCardLimitRestTemplateConfig {

    private static final Logger log = LoggerFactory.getLogger(FetchDebitCardLimitRestTemplateConfig.class);

    @Bean("fetchDebitCardLimitRestTemplate")
    public RestTemplate fetchDebitCardLimitRestTemplate() {
        log.info("Initializing fetchDebitCardLimitRestTemplate bean with custom timeout settings");

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10_000);
        factory.setReadTimeout(30_000);

        RestTemplate restTemplate = new RestTemplate(factory);
        log.info("fetchDebitCardLimitRestTemplate bean initialized successfully");

        return restTemplate;
    }
}
