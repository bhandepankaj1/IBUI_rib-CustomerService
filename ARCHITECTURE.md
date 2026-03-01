# Architecture - Bank Account Debit Card Microservice

## Overview

**Application Name:** `rib-bankaccount-live`
**Artifact:** `FetchUpdateUpgradeproject`
**Description:** Fetch, Update & Upgrade Debit Card Limits for ICICI Bank
**Framework:** Spring Boot 3.4.0, Java 17
**Port:** 8081
**Spring Cloud:** 2024.0.0 (Eureka, OpenFeign, Config Server)

---

## High-Level Architecture

```
                          ICICI Microservice Ecosystem
                    +-----------------------------------------+
                    |         Eureka Service Discovery         |
                    |    (service-discovery-{env}:8761)        |
                    +-------+-------------------+-------------+
                            |                   |
                            v                   v
+--------+         +------------------+    +-----------------+
|        |  JSON   |                  |    |                 |
|   UI   +-------->+  This Service    |    |  rib-redis-live |
|  App   |         |  (port 8081)     +--->+  (Session/Token)|
|        +<--------+                  |    |                 |
|        |  JSON   |  rib-bankaccount |    +-----------------+
+--------+         |     -live        |
                   +--------+---------+
                            |
                            | Encrypted (text/plain)
                            | Headers: apikey, Authorization
                            v
                   +------------------+
                   |                  |
                   |   DEH Gateway    |
                   |  (ICICI Bank)    |
                   |                  |
                   +------------------+
```

---

## Request-Response Flow

```
STEP 1          STEP 2              STEP 3            STEP 4
UI App          Controller          Service           DEH Gateway
  |                |                   |                  |
  |-- JSON POST -->|                   |                  |
  |                |-- validate req -->|                  |
  |                |-- session check ->| Redis (Feign)    |
  |                |                   |                  |
  |                |                   |-- encrypt JSON   |
  |                |                   |   (RSA + AES)    |
  |                |                   |                  |
  |                |                   |-- POST --------->|
  |                |                   |   text/plain     |
  |                |                   |   + apikey       |
  |                |                   |   + Authorization|
  |                |                   |                  |
  |                |                   |<-- encrypted ----|
  |                |                   |    response      |
  |                |                   |                  |
  |                |                   |-- decrypt resp   |
  |                |                   |   (RSA + AES)    |
  |                |                   |                  |
  |                |<-- Response obj --|                  |
  |<-- JSON resp --|                   |                  |
  |                |                   |                  |
```

---

## Project Structure

```
src/main/java/com/icici/spring/
|
+-- BankAccountCustomerServiceApplication.java     # Main Application
|
+-- controller/
|   +-- BankAccountCustomerServiceController.java  # REST API Endpoints
|
+-- service/
|   +-- ICardLimitService.java                     # Service Interface
|   +-- CardLimitService.java                      # Service Implementation
|   +-- RedisServiceProxy.java                     # Feign Client (Redis)
|
+-- model/
|   +-- FetchDebitCardLimitRequest.java            # Fetch - Request DTO
|   +-- FetchDebitCardLimitResponse.java           # Fetch - Response DTO
|   +-- UpdateDebitCardLimitRequest.java           # Update - Request DTO
|   +-- UpdateDebitCardLimitResponse.java          # Update - Response DTO
|   +-- UpgradeAtmDebitCardRequest.java            # Upgrade - Request DTO
|   +-- UpgradeAtmDebitCardResponse.java           # Upgrade - Response DTO
|   +-- RequestId.java                             # Nested obj (Update resp)
|   +-- RequestStatus.java                         # Nested obj (Update resp)
|   +-- OAuthSession.java                          # Redis session model
|   +-- CardLimitRequest/Response.java             # V1 (legacy)
|   +-- UpdateCardLimitRequest/Response.java       # V1 (legacy)
|   +-- UpgradeCardRequest/Response.java           # V1 (legacy)
|   +-- EncryptedRequest.java                      # Encryption envelope
|   +-- EncryptedResponse.java                     # Decryption envelope
|
+-- config/
|   +-- SecurityConfig.java                        # Spring Security (CORS, CSRF)
|   +-- CardLimitRestTemplateConfig.java           # RestTemplate beans (4)
|   +-- RestTemplateConfig.java                    # Base RestTemplate config
|   +-- FilterConfig.java                          # Servlet filter registration
|   +-- UniqueIdFilter.java                        # Request correlation ID (MDC)
|   +-- RequestLoggingFilter.java                  # Request body logging
|   +-- CardLimitSecurityFilter.java               # API security filter
|   +-- CustomHttpServletRequestWrapper.java       # Cached request body wrapper
|   +-- CardLimitProperties.java                   # V1 DEH config
|   +-- FetchDebitCardLimitProperties.java         # Fetch DEH config
|   +-- UpdateDebitCardLimitProperties.java        # Update DEH config
|   +-- UpgradeAtmDebitCardProperties.java         # Upgrade DEH config
|
+-- util/
|   +-- CryptoUtil.java                            # RSA + AES encryption/decryption
|
+-- exception/
    +-- RestExceptionHandler.java                  # Global @ControllerAdvice
    +-- CardLimitExceptionHandler.java             # V1 exception handler
    +-- FetchDebitCardLimitExceptionHandler.java    # Fetch exception handler
    +-- UpdateDebitCardLimitExceptionHandler.java   # Update exception handler
    +-- UpgradeAtmDebitCardExceptionHandler.java    # Upgrade exception handler
    +-- model/
        +-- FieldValidationModel.java              # Validation error response
        +-- ErrorResponse.java                     # Generic error model
        +-- AuthorizationModel.java                # Auth error model
        +-- ServerExceptionResponse.java           # 500 error model
        +-- StatusResponse.java                    # Status wrapper
        +-- PaginationModel.java                   # Pagination model
```

---

## API Endpoints

### Active V2 Endpoints

| # | API Name | Method | Endpoint | DEH Path |
|---|----------|--------|----------|----------|
| 1 | Fetch Debit Card Limits | POST | `/customerservice/bankaccounts/fetchDebitCardLimits` | `/v1/servicerequest/banks/users/servicerequests/cardDetails/getLimits` |
| 2 | Update Debit Card Limits | POST | `/customerservice/bankaccounts/updateDebitCardLimits` | `/v1/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits` |
| 3 | Upgrade ATM/Debit Card | POST | `/customerservice/bankaccounts/upgradeAtmDebitCard` | `/v1/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest` |

### Health Check

| Endpoint | Description |
|----------|-------------|
| `/actuator/health` | Application health status |

---

## API 1 - Fetch Debit Card Limits

### Request

```json
{
  "userId": "SRIRET",
  "bankId": "DBS",
  "accountNumber": "123456789",
  "debitCardNumber": "4018066262025300"
}
```

| Field | Type | Mandatory | Validation |
|-------|------|-----------|------------|
| userId | String | Y | @NotBlank |
| bankId | String | Y | @NotBlank |
| accountNumber | String | Y | @NotBlank |
| debitCardNumber | String | Y | @NotBlank |

### Response

```json
{
  "accountNumber": "123456789",
  "debitCardNumber": "4018066262025300",
  "emailID": "xxxxx@infy.com",
  "mobileNumber": "xxxxxxxx9898",
  "cardType": "EMV SALARY GOLD",
  "atmLimit": "75000",
  "posLimit": "500000",
  "ecomLimit": "500000",
  "contDomLimit": "0",
  "atmIntLimit": "150000",
  "posIntLimit": "200000",
  "eComIntLimit": "0",
  "contIntLimit": "0",
  "activatedForInternationalLimit": "Y",
  "atmDomFlag": "Y",
  "posDomFlag": "Y",
  "ecomDomFlag": "Y",
  "contDomFlag": "Y",
  "atmIntFlag": "Y",
  "posIntFlag": "Y",
  "ecomIntFlag": "Y",
  "contIntFlag": "Y"
}
```

---

## API 2 - Update Debit Card Limits

### Request

```json
{
  "userId": "SRIRET",
  "bankId": "DBS",
  "accountNumber": "123456789",
  "debitCardNumber": "4143676255007137",
  "limitChange": "Temporary",
  "typeOflimit": "Both",
  "limitForCW": "75000",
  "limitForRT": "50000",
  "limitForET": "50000",
  "limitForCP": "15000",
  "ilimitForCW": "20000",
  "ilimitForRT": "3000",
  "ilimitForET": "50000",
  "ilimitForCP": "40000",
  "atmDomesticFlag": "Y",
  "posDomesticFlag": "Y",
  "ecomDomesticFlag": "Y",
  "nfcDomesticFlag": "Y",
  "atmInternationalFlag": "Y",
  "posInternationalFlag": "Y",
  "ecomInternationalFlag": "Y",
  "nfcInternationalFlag": "Y",
  "emailID": "shree@infosys.com",
  "activatedForInternationalLimit": "Y"
}
```

| Field | Type | Mandatory | Description |
|-------|------|-----------|-------------|
| userId | String | Y | User ID |
| bankId | String | Y | Bank ID |
| accountNumber | String | Y | Account Number |
| debitCardNumber | String | Y | Debit Card Number |
| limitChange | String | Y | "Temporary" or "Permanent" |
| typeOflimit | String | Y | "Domestic", "International", or "Both" |
| limitForCW | String | N | Domestic cash withdrawal limit |
| limitForRT | String | N | Domestic retail transaction limit |
| limitForET | String | N | Domestic e-commerce transaction limit |
| limitForCP | String | N | Domestic contactless payment limit |
| ilimitForCW | String | N | International cash withdrawal limit |
| ilimitForRT | String | N | International retail transaction limit |
| ilimitForET | String | N | International e-commerce transaction limit |
| ilimitForCP | String | N | International contactless payment limit |
| atmDomesticFlag | String | N | Domestic ATM enabled (Y/N) |
| posDomesticFlag | String | N | Domestic POS enabled (Y/N) |
| ecomDomesticFlag | String | N | Domestic e-commerce enabled (Y/N) |
| nfcDomesticFlag | String | N | Domestic contactless enabled (Y/N) |
| atmInternationalFlag | String | N | International ATM enabled (Y/N) |
| posInternationalFlag | String | N | International POS enabled (Y/N) |
| ecomInternationalFlag | String | N | International e-commerce enabled (Y/N) |
| nfcInternationalFlag | String | N | International contactless enabled (Y/N) |
| emailID | String | N | Email ID |
| activatedForInternationalLimit | String | N | International limit activated (Y/N) |

### Response

```json
{
  "requestId": {
    "codeType": "AID",
    "cmCode": "IDD",
    "codeDescription": "Debit Card limits"
  },
  "requestStatus": {
    "codeType": "SQU",
    "cmCode": "SUB",
    "codeDescription": "Submitted to Host"
  },
  "accountNumber": "123456789",
  "debitCardNumber": "4018066262025300",
  "emailID": "XXXXX@infy.com",
  "mobileNumber": "XXXXXXXX9898",
  "atmlimit": "60000",
  "poslimit": "51000",
  "ecomlimit": "35000",
  "contDomLimit": "15000",
  "atmIntLimit": "155000",
  "posIntLimit": "205000",
  "ecomIntLimit": "5000",
  "contIntLimit": "5000",
  "activatedForInternationalLimit": "Y"
}
```

---

## API 3 - Upgrade ATM/Debit Card

### Request (Communication Address)

```json
{
  "userId": "SRIRET",
  "bankId": "DBS",
  "savingsAccNumber": "624225014838",
  "debitCardNumber": "5166400558168317",
  "debitCardType": "Gemstone Debit Cards",
  "mobileNumber": "8054908448",
  "emailId": "juhi@gmail.com",
  "panCardDetails": "BBAPJ8519F",
  "typeOfAddress": "Communication Address",
  "commAddress": "h no 333",
  "city": "chd",
  "state": "chd",
  "CardTypeRadio": "COR",
  "nameOnCard": "JUHI",
  "expDebitCardType": "Sapphiro Debit Card",
  "minorAct": "abcc",
  "edcType": "Expressions Coral Debit Card",
  "mode": "C"
}
```

### Request (iBOX)

```json
{
  "userId": "SRIRET",
  "bankId": "DBS",
  "savingsAccNumber": "624225014838",
  "debitCardNumber": "5166400558168317",
  "debitCardType": "Gemstone Debit Cards",
  "mobileNumber": "8054908448",
  "emailId": "juhi@gmail.com",
  "panCardDetails": "BBAPJ8519F",
  "typeOfAddress": "iBOX",
  "iboxCity": "HYDERABAD",
  "iboxState": "TELANGANA",
  "iboxTerminal": "TELANGANA",
  "iboxTerminalAddress": "ICICI Bank Ltd, G-10 & 11, Amrutha Sai Residency...",
  "CardTypeRadio": "COR",
  "nameOnCard": "JUHI",
  "expDebitCardType": "Sapphiro Debit Card",
  "minorAct": "abcc",
  "edcType": "Expressions Coral Debit Card",
  "mode": "C"
}
```

| Field | Type | Mandatory | Condition |
|-------|------|-----------|-----------|
| userId | String | Y | Always |
| bankId | String | Y | Always |
| savingsAccNumber | String | Y | Always |
| debitCardNumber | String | Y | Always |
| debitCardType | String | Y | Always |
| mobileNumber | String | Y | Always |
| emailId | String | Y | Always |
| panCardDetails | String | Y | Always |
| CardTypeRadio | String | Y | Always |
| nameOnCard | String | Y | Always |
| expDebitCardType | String | Y | Always |
| minorAct | String | Y | Always |
| edcType | String | Y | Always |
| mode | String | Y | Always (C=Confirmation, V=Validation) |
| typeOfAddress | String | Y | Always |
| commAddress | String | Y | typeOfAddress = "Communication Address" |
| city | String | Y | typeOfAddress = "Communication Address" |
| state | String | Y | typeOfAddress = "Communication Address" |
| iboxCity | String | Y | typeOfAddress = "iBOX" |
| iboxState | String | Y | typeOfAddress = "iBOX" |
| iboxTerminal | String | Y | typeOfAddress = "iBOX" |
| iboxTerminalAddress | String | Y | typeOfAddress = "iBOX" |

### Response

```json
{
  "requestRefNo": "SR507215",
  "resCode": "000",
  "respMessage": "",
  "userField37": "8054908448",
  "userField38": "juhi@gmail.com",
  "dummyField3": "BBAPJ8519F",
  "minorAct": "abcc",
  "typeOfAddress": "Communication Address",
  "classification1": "iBOX",
  "classification2": "iBOX",
  "mandUserField3": "iBOX",
  "iboxCity": "",
  "iboxState": "",
  "iboxTerminal": "",
  "iboxTerminalAddress": ""
}
```

---

## Encryption / Decryption

### Algorithm

**Hybrid Encryption:** RSA (2048-bit) + AES (128-bit CBC)

### Encrypt Request (App -> DEH)

```
Plain JSON
    |
    +---> Generate random 16-char AES session key
    +---> Generate random 16-byte IV
    +---> AES/CBC/PKCS5Padding encrypt payload using session key + IV
    +---> RSA/ECB/PKCS1Padding encrypt session key using ICICI Public Key
    |
    +---> Encrypted Envelope:
          {
            "requestId": "",
            "service": "",
            "encryptedKey": "Base64(RSA encrypted AES key)",
            "oaepHashingAlgorithm": "NONE",
            "iv": "Base64(IV)",
            "encryptedData": "Base64(AES encrypted payload)",
            "clientInfo": "",
            "optionalParam": ""
          }
```

### Decrypt Response (DEH -> App)

```
Encrypted DEH Response
    |
    +---> Parse JSON, extract "encryptedKey" and "encryptedData"
    +---> RSA/ECB/PKCS1Padding decrypt encryptedKey -> AES session key
    +---> Base64 decode encryptedData
    +---> Extract IV (first 16 bytes) + ciphertext (remaining bytes)
    +---> AES/CBC/PKCS5Padding decrypt ciphertext using session key + IV
    |
    +---> Plain JSON Response
```

### Key Files

| Key | Purpose | Format |
|-----|---------|--------|
| Public Key (Request) | Encrypt outgoing requests | Base64 X509 RSA 2048-bit |
| Private Key (Response) | Decrypt incoming responses | Base64 PKCS8 RSA 2048-bit |

---

## Session Validation

```
Controller
    |
    +---> sessionCheck = false (local)?
    |         +---> Skip Redis, return empty token
    |
    +---> sessionCheck = true (uat/cug/prod)?
              |
              +---> Extract cookie: VirtualUserSession or SecondaryVTUserSession
              +---> Feign call: rib-redis-live -> loadTokenBasedOnId(userId)
              +---> Compare cookie sessionId with Redis sessionId
              |
              +---> Match?
                    YES --> Return access_token (used as Authorization header for DEH)
                    NO  --> Return 403 Forbidden
```

---

## Configuration

### Properties Per Module

| Module | Prefix | Properties |
|--------|--------|------------|
| CardLimit (V1) | `cardlimit` | deh-base-url, deh-get-limits-path, deh-update-limits-path, deh-upgrade-card-path, api-key, pub-key-request, priv-key-response |
| Fetch (V2) | `fetchdebitcardlimit` | deh-base-url, deh-get-limits-path, api-key, pub-key-request, priv-key-response |
| Update (V2) | `updatedebitcardlimit` | deh-base-url, deh-update-limits-path, api-key, pub-key-request, priv-key-response |
| Upgrade (V2) | `upgradeatmdebitcard` | deh-base-url, deh-upgrade-request-path, api-key, pub-key-request, priv-key-response |

### Environment Profiles

| Profile | Eureka | Redis Session | DEH | Encryption Keys | Usage |
|---------|--------|--------------|-----|-----------------|-------|
| `local` | Disabled | Disabled | No Base URL | None | Local dev/testing |
| `dev` | Enabled | Enabled | DEV Anthos | Configured | Development |
| `uat` | Enabled | Enabled | UAT Anthos | Configured | User Acceptance Testing |
| `cug` | Enabled | Enabled | CUG Anthos | Configured | Pre-production |
| `prod` | Enabled | Enabled | PROD Anthos | Configured | Production |

### DEH Base URL (UAT)

```
https://mwpuat.icicibankltd.com
```

---

## RestTemplate Configuration

4 dedicated RestTemplate beans, each with identical timeout settings:

| Bean Name | Used By | Connect Timeout | Read Timeout |
|-----------|---------|----------------|-------------|
| `cardLimitRestTemplate` | V1 APIs | 10 sec | 30 sec |
| `fetchDebitCardLimitRestTemplate` | Fetch V2 | 10 sec | 30 sec |
| `updateDebitCardLimitRestTemplate` | Update V2 | 10 sec | 30 sec |
| `upgradeAtmDebitCardRestTemplate` | Upgrade V2 | 10 sec | 30 sec |

---

## Security

### Spring Security Config

- CORS: All origins (`*`), all methods (GET, POST, PUT, DELETE, OPTIONS, PATCH), credentials allowed
- CSRF: Disabled
- Authorization: All requests permitted (`permitAll`)

### DEH API Security

- **API Key:** Passed in `apikey` request header
- **Authorization:** Access token from Redis session passed in `Authorization` header
- **IP Whitelisting:** Server IP must be whitelisted at DEH gateway
- **HTTPS:** All DEH communication over HTTPS
- **Payload Encryption:** Hybrid RSA + AES encryption on request and response bodies

---

## Filters

| Filter | Order | Purpose |
|--------|-------|---------|
| `UniqueIdFilter` | Auto | Generates/extracts `logId` header for request correlation. Stores in MDC for distributed tracing |
| `RequestLoggingFilter` | Registered via FilterConfig | Caches request body, logs sanitized payload (truncated at 500 chars, special chars escaped) |
| `CardLimitSecurityFilter` | Auto | API-level security filtering |

---

## Error Handling

### Validation Errors (400)

`@ControllerAdvice` `RestExceptionHandler` catches `MethodArgumentNotValidException`:

```json
[
  {
    "message": "userId is mandatory",
    "code": "400 Bad Request",
    "field": "userId",
    "description": "userId is mandatory"
  }
]
```

### Session Errors (403)

Invalid or missing session returns:

```
HTTP 403 Forbidden
Body: "Invalid Session"
```

### DEH Communication Errors (500)

Empty DEH response throws `RuntimeException("Empty response from DEH")`.

### HTTP Error Codes

| Code | Description |
|------|-------------|
| 200 | Success |
| 400 | Validation error (missing mandatory fields) |
| 403 | Invalid session |
| 500 | DEH communication failure / encryption error |

---

## Logging

### Format

JSON structured logging via Logstash Logback Encoder.

### Correlation

Every request gets a `logId` (UUID) stored in MDC, included in all log entries and response headers.

### Log Levels

| Package | Level |
|---------|-------|
| `root` | INFO |
| `com.icici.spring` | DEBUG |
| `com.icici.spring.cardlimit` | DEBUG |
| `com.icici.spring.fetchdebitcardlimit` | DEBUG |
| `com.icici.spring.updatedebitcardlimit` | DEBUG |
| `com.icici.spring.upgradeatmdebitcard` | DEBUG |

---

## Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| Spring Boot Starter Web | 3.4.0 | REST APIs |
| Spring Boot Starter Security | 3.4.0 | CORS, security filters |
| Spring Boot Starter Validation | 3.4.0 | @NotBlank, @Valid |
| Spring Boot Starter Actuator | 3.4.0 | Health check |
| Spring Boot Starter Data JPA | 3.4.0 | JPA (H2 only) |
| Spring Cloud OpenFeign | 2024.0.0 | Redis service proxy |
| Spring Cloud Eureka Client | 2024.0.0 | Service discovery |
| Spring Cloud Config | 2024.0.0 | External config |
| H2 Database | Runtime | In-memory DB (dev) |
| XStream | 1.4.21 | XML serialization |
| Commons Codec | Managed | Encoding utilities |
| Logstash Logback Encoder | 8.0 | JSON logging |
| Logback JSON Classic | 0.1.5 | JSON log formatting |

---

## Build & Run

### Build

```bash
mvn clean package -DskipTests
```

### Run

```bash
# Local (no Redis, no Eureka, no DEH)
java -jar target/FetchUpdateUpgradeproject-0.0.1-SNAPSHOT.jar --spring.profiles.active=local

# UAT
java -jar target/FetchUpdateUpgradeproject-0.0.1-SNAPSHOT.jar --spring.profiles.active=uat
```

### Verify

```bash
curl http://localhost:8081/actuator/health
```

---

## Microservice Dependencies

```
+----------------------------+
|  rib-bankaccount-live      |  <-- This Service (port 8081)
+----------------------------+
        |            |
        v            v
+------------+  +------------------+
| rib-redis  |  | DEH Gateway      |
|   -live    |  | (ICICI Bank)     |
| (Feign)    |  | (RestTemplate)   |
+------------+  +------------------+
        |
        v
+----------------------------+
| Eureka Service Discovery   |
| (service-discovery-{env})  |
+----------------------------+
```
