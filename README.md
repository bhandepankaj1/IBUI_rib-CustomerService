# ICICI Bank Account Microservice

A Spring Boot microservice providing Bank Account management, Debit Card Limit management, and ATM Debit Card upgrade services. Integrates with DEH (Digital Enterprise Hub) via Anthos API Gateway.

## Tech Stack

| Component | Version |
|-----------|---------|
| Java | 17 |
| Spring Boot | 3.4.0 |
| Spring Cloud | 2024.0.0 |
| Spring Security | 6.x |
| Jakarta EE | 10 (jakarta.* namespace) |
| Build Tool | Maven |

## Modules

| Module | Base Path | Description |
|--------|-----------|-------------|
| BankAccount | `/bankaccount/*` | Account list, detail, mini statement, e-statement, session validation |
| Card Limit (v1) | `/v1/servicerequest/banks/users/*` | Legacy card limit fetch/update/upgrade (no field validation) |
| Fetch Debit Card Limit (v2) | `/v2/.../cardDetails/getLimits` | Fetch debit card limits with encryption + validation |
| Update Debit Card Limit (v2) | `/v2/.../cardUpdateDetails/updateLimits` | Update debit card limits with encryption + validation |
| Upgrade ATM Debit Card (v2) | `/v2/.../corpcustomdebitcards/upgraderequest` | Upgrade debit card with encryption + validation |

## Prerequisites

- JDK 17+
- Maven 3.6+

## Build

```bash
./mvnw clean install -DskipTests
```

## Run

```bash
# Default profile (UAT)
java -jar target/bankaccountproject-0.0.1-SNAPSHOT.jar

# Specific profile
java -jar target/bankaccountproject-0.0.1-SNAPSHOT.jar --spring.profiles.active=local
```

## Profiles

| Profile | Usage | DEH | Encryption | Eureka |
|---------|-------|-----|------------|--------|
| `local` | Local development | No | No | Disabled |
| `uat` | UAT testing | Yes (`mwpuat.icicibankltd.com`) | Yes | Disabled |
| `cug` | CUG environment | Yes (`middlewares.icicibankltd.com`) | Yes | Enabled |
| `prod` | Production | Yes (`middlewares.icicibankltd.com`) | Yes | Enabled |

## Encryption Flow (v2 endpoints, UAT/CUG/PROD)

```
UI (Encrypted request) --> App decrypts --> Validates --> Re-encrypts --> DEH
                                                                          |
UI (Plain JSON)        <-- App decrypts <------------- Encrypted response |
```

- **Algorithm:** Hybrid RSA + AES (AES/CBC/PKCS5Padding for data, RSA/ECB/PKCS1Padding for key exchange)
- **Keys:** Configured per environment in `application-{profile}.properties`

## Configuration

- `application.properties` - Common settings (port 8081, API paths, encoding)
- `application-{profile}.properties` - Environment-specific (DEH URLs, API keys, encryption keys, IP whitelist)
- `bootstrap.properties` - Config server / external config location

## Documentation

- [API Endpoints (Quick Reference)](API_ENDPOINTS.md)
- [API Request/Response (Full Documentation)](src/main/java/com/icici/spring/upgradeatmdebitcard/util/API_REQUEST_RESPONSE.md)
- [Changelog](CHANGELOG.md)

## Port

Default: `8081`
