# Changelog

## [Unreleased] - 2026-02-11

### Migration: JDK 17 + Spring Boot 3.4.0

#### Upgraded
- Spring Boot: `2.2.7.RELEASE` --> `3.4.0`
- Java: `1.8` --> `17`
- Spring Cloud: `Hoxton.SR6` --> `2024.0.0`
- Spring Security: `5.x` --> `6.x` (new `SecurityFilterChain` bean pattern)
- XStream: `1.4.11.1` --> `1.4.20`
- Logstash Logback Encoder: `6.6` --> `7.4`

#### Added
- `spring-boot-starter-aop` dependency (AspectJ support)
- `spring-cloud-starter-bootstrap` dependency (config server compatibility)
- `spring.config.import=optional:configserver:` in `application.properties`
- CORS support via `CorsConfigurationSource` bean (all origins, methods, headers)
- `/v2/` path support in `CardLimitSecurityFilter.shouldNotFilter()`
- `text/plain` Content-Type acceptance in `CardLimitSecurityFilter` (alongside `application/json`)
- Default values for `@Value` properties in `BankAccountController` (`${icici.rib.apikey:}`, `${sessionCheck:true}`)
- `optional:` prefix for `bootstrap.properties` external config location

#### Changed
- Migrated `javax.servlet.*` --> `jakarta.servlet.*` (5 files)
- Migrated `javax.validation.*` --> `jakarta.validation.*` (19 files)
- Migrated `javax.annotation.*` --> `jakarta.annotation.*` (4 files)
- Rewrote `SecurityConfig.java`: removed `WebSecurityConfigurerAdapter`, using `SecurityFilterChain` bean
- Replaced `authorizeRequests()` --> `authorizeHttpRequests()`
- Replaced `spring.http.encoding.*` --> `server.servlet.encoding.*` in `application.properties`
- Updated `RestExceptionHandler.handleMethodArgumentNotValid()` signature for Spring 6 (`HttpStatusCode`, `protected`)

#### Fixed
- `BankAccountController.retrieveAccessTokenFromRedisCache()` - removed `ClassCastException` bug, now calls `proxy.loadTokenBasedOnId()`

#### Removed
- `spring-boot-starter-data-jpa` dependency (was excluded at startup anyway)
- Unused `isMocked` field and `Gson` autowire from `BankAccountController`
- Unused `IntrospectionException` from `bankAccountDetail()` method signature
- Unused imports (`java.beans.IntrospectionException`, `java.util.Base64`, `java.util.List`, `java.util.Optional`, `com.google.gson.Gson`, `com.icici.spring.response.MiniStatementFinalResponse`)

#### UAT Configuration
- IP whitelists set to empty (no restriction) for all 4 modules in `application-uat.properties`

### Files Modified (30 files)

| Category | Files |
|----------|-------|
| Build | `pom.xml` |
| Security | `SecurityConfig.java` |
| Filters | `CardLimitSecurityFilter.java`, `UniqueIdFilter.java`, `RequestLoggingFilter.java`, `CustomHttpServletRequestWrapper.java` |
| Controllers | `BankAccountController.java`, `CardLimitController.java` |
| Exception Handlers | `RestExceptionHandler.java` |
| Config Properties | `CardLimitProperties.java`, `FetchDebitCardLimitProperties.java`, `UpdateDebitCardLimitProperties.java`, `UpgradeAtmDebitCardProperties.java` |
| DTOs | `UpdateCardLimitRequest.java`, `FetchDebitCardLimitRequest.java`, `UpdateDebitCardLimitRequest.java`, `UpgradeAtmDebitCardRequest.java` |
| Models | `BankAccountDetailRequest.java`, `BankAccountListRequest.java`, `ChangePasswordRequest.java`, `DataRefundReloadRequest.java`, `DeleteacquaintancesRequest.java`, `DetailedStatementRequest.java`, `EstatementRequest.java`, `MiniTransactionRequest.java`, `SessionValidation.java`, `Transaction.java`, `UpdatePrimaryAccountRequest.java`, `UEDTFetchRequest.java`, `UpdateCsipAuthModesRequest.java` |
| Properties | `application.properties`, `application-uat.properties`, `bootstrap.properties` |
