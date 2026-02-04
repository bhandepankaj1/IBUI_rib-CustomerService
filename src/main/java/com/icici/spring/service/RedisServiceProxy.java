package com.icici.spring.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.icici.spring.model.OAuthSession;

@FeignClient(name = "rib-redis-live")
public interface RedisServiceProxy {

    @GetMapping("/bankaccount/fetchData")
    public void fetchData();

    @PostMapping("/upi/loadTokenBasedOnId")
    public OAuthSession loadTokenBasedOnId(@RequestBody String userId);
}
