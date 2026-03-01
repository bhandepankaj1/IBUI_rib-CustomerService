package com.icici.spring.config;

import java.time.Duration;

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
        log.info("Initializing cardLimitRestTemplate bean");
        return createRestTemplate();
    }

    @Bean("fetchDebitCardLimitRestTemplate")
    public RestTemplate fetchDebitCardLimitRestTemplate() {
        log.info("Initializing fetchDebitCardLimitRestTemplate bean");
        return createRestTemplate();
    }

    @Bean("updateDebitCardLimitRestTemplate")
    public RestTemplate updateDebitCardLimitRestTemplate() {
        log.info("Initializing updateDebitCardLimitRestTemplate bean");
        return createRestTemplate();
    }

    @Bean("upgradeAtmDebitCardRestTemplate")
    public RestTemplate upgradeAtmDebitCardRestTemplate() {
        log.info("Initializing upgradeAtmDebitCardRestTemplate bean");
        return createRestTemplate();
    }

    private RestTemplate createRestTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(10));
        factory.setReadTimeout(Duration.ofSeconds(30));
        return new RestTemplate(factory);
    }
}
