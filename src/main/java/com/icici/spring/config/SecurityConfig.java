package com.icici.spring.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
                .antMatchers(
                    "/bankaccount/bankAccountList",
                    "/bankaccount/bankAccountDetail",
                    "/bankaccount/miniTransactionDetail",
                    "/bankaccount/detailedStatement",
                    "/bankaccount/estatement",
                    "/bankaccount/sessionValidation",
                    "/bankaccount/fetchUEDT",
                    "/bankaccount/updatePrimaryAccount",
                    "/bankaccount/fetchPrimaryAccount",
                    "/v1/servicerequest/banks/users/**",
                    "/v2/servicerequest/banks/users/**"
                )
                .permitAll()
                .anyRequest()
                .authenticated()
            .and()
            .csrf().disable();
    }
}
