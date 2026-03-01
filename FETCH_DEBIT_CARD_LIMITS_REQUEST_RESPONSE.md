# Fetch Debit Card Limits - Request & Response

## API Endpoint

```
POST /customerservice/bankaccounts/fetchDebitCardLimits
Content-Type: application/json
```

## Headers

| Header          | Type   | Required | Description                          |
|-----------------|--------|----------|--------------------------------------|
| `Content-Type`  | String | Yes      | `application/json`                   |
| `apikey`        | String | No       | API key for DEH authentication       |
| `Cookie`        | String | Yes*     | `VirtualUserSession=<sessionId>` or `SecondaryVTUserSession=<sessionId>` (*Required when `sessionCheck=true`) |

---

## REQUEST

### Request Model: `FetchDebitCardLimitRequest`

**Source File:** `com.icici.spring.model.FetchDebitCardLimitRequest`

| #  | Field Name        | Type   | Mandatory | Validation                          | Description                        |
|----|-------------------|--------|-----------|-------------------------------------|------------------------------------|
| 1  | `userId`          | String | Yes       | `@NotBlank("userId is mandatory")`  | Unique user identifier             |
| 2  | `bankId`          | String | Yes       | `@NotBlank("bankId is mandatory")`  | Bank identifier                    |
| 3  | `accountNumber`   | String | Yes       | `@NotBlank("accountNumber is mandatory")` | Customer's account number    |
| 4  | `debitCardNumber`  | String | Yes       | `@NotBlank("debitCardNumber is mandatory")` | Debit card number          |

### Sample Request (UI to Application - Plain JSON)

```json
{
  "userId": "USER001",
  "bankId": "ICICI",
  "accountNumber": "123456789012",
  "debitCardNumber": "4321567890123456"
}
```

### Encrypted Request (Application to DEH)

After encryption via `CryptoUtil.encryptPayload()`, the application sends to DEH:

```
POST https://mwpuat.icicibankltd.com/v1/servicerequest/banks/users/servicerequests/cardDetails/getLimits
Content-Type: text/plain
apikey: 11d9fSFdkAzxfgQTCrQGOU6Fym7gp6Cwbt08tIIHATw2wjk
Authorization: <access_token_from_redis>
```

```json
{
  "requestId": "",
  "service": "",
  "encryptedKey": "BASE64_RSA_ENCRYPTED_AES_KEY",
  "oaepHashingAlgorithm": "NONE",
  "iv": "BASE64_ENCODED_16_BYTE_IV",
  "encryptedData": "BASE64_AES_CBC_ENCRYPTED_PAYLOAD",
  "clientInfo": "",
  "optionalParam": ""
}
```

**Encryption Details:**
- AES Key: Random 16-character alphanumeric string
- AES Algorithm: `AES/CBC/PKCS5Padding`
- IV: Random 16 bytes (sent as separate `iv` field)
- RSA Algorithm: `RSA/ECB/PKCS1Padding` (2048-bit public key)
- `encryptedKey` = RSA encrypted AES key (Base64)
- `encryptedData` = AES/CBC encrypted plain JSON (Base64)

---

## RESPONSE

### Encrypted Response (DEH to Application)

DEH returns encrypted response:

```json
{
  "encryptedKey": "BASE64_RSA_ENCRYPTED_AES_KEY",
  "encryptedData": "BASE64_IV_PREPENDED_AES_ENCRYPTED_PAYLOAD"
}
```

**Decryption Details:**
- `encryptedKey` = RSA decrypt with private key → AES key bytes
- `encryptedData` = Base64 decode → first 16 bytes = IV, remaining bytes = ciphertext
- Decrypt ciphertext with AES/CBC/PKCS5Padding using extracted IV and AES key

### Response Model: `FetchDebitCardLimitResponse`

**Source File:** `com.icici.spring.model.FetchDebitCardLimitResponse`

**Note:** `spring.jackson.default-property-inclusion=non_null` — null fields are excluded from JSON output.

| #  | Field Name                        | Type   | JSON Property       | Category                  | Description                                        |
|----|-----------------------------------|--------|---------------------|---------------------------|----------------------------------------------------|
| 1  | `accountNumber`                   | String | `accountNumber`     | Account Info              | Customer's account number                          |
| 2  | `debitCardNumber`                 | String | `debitCardNumber`   | Account Info              | Debit card number                                  |
| 3  | `emailID`                         | String | `emailID`           | Account Info              | Customer's registered email                        |
| 4  | `mobileNumber`                    | String | `mobileNumber`      | Account Info              | Customer's registered mobile                       |
| 5  | `cardType`                        | String | `cardType`          | Account Info              | Type of debit card                                 |
| 6  | `atmLimit`                        | String | `atmLimit`          | Domestic Limits           | ATM withdrawal limit (domestic)                    |
| 7  | `posLimit`                        | String | `posLimit`          | Domestic Limits           | POS transaction limit (domestic)                   |
| 8  | `ecomLimit`                       | String | `ecomLimit`         | Domestic Limits           | E-commerce limit (domestic)                        |
| 9  | `contDomLimit`                    | String | `contDomLimit`      | Domestic Limits           | Contactless limit (domestic)                       |
| 10 | `atmIntLimit`                     | String | `atmIntLimit`       | International Limits      | ATM withdrawal limit (international)               |
| 11 | `posIntLimit`                     | String | `posIntLimit`       | International Limits      | POS transaction limit (international)              |
| 12 | `eComIntLimit`                    | String | `eComIntLimit`      | International Limits      | E-commerce limit (international) - **`@JsonProperty("eComIntLimit")`** |
| 13 | `contIntLimit`                    | String | `contIntLimit`      | International Limits      | Contactless limit (international)                  |
| 14 | `activatedForInternationalLimit`  | String | `activatedForInternationalLimit` | International Flag | Whether international limits are activated |
| 15 | `atmDomFlag`                      | String | `atmDomFlag`        | Domestic Flags            | ATM domestic enabled/disabled flag                 |
| 16 | `posDomFlag`                      | String | `posDomFlag`        | Domestic Flags            | POS domestic enabled/disabled flag                 |
| 17 | `ecomDomFlag`                     | String | `ecomDomFlag`       | Domestic Flags            | E-commerce domestic enabled/disabled flag          |
| 18 | `contDomFlag`                     | String | `contDomFlag`       | Domestic Flags            | Contactless domestic enabled/disabled flag         |
| 19 | `atmIntFlag`                      | String | `atmIntFlag`        | International Flags       | ATM international enabled/disabled flag            |
| 20 | `posIntFlag`                      | String | `posIntFlag`        | International Flags       | POS international enabled/disabled flag            |
| 21 | `ecomIntFlag`                     | String | `ecomIntFlag`       | International Flags       | E-commerce international enabled/disabled flag     |
| 22 | `contIntFlag`                     | String | `contIntFlag`       | International Flags       | Contactless international enabled/disabled flag    |

### Sample Success Response (Application to UI - Plain JSON)

```json
{
  "accountNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "emailID": "customer@example.com",
  "mobileNumber": "9876543210",
  "cardType": "Platinum",
  "atmLimit": "50000",
  "posLimit": "100000",
  "ecomLimit": "75000",
  "contDomLimit": "25000",
  "atmIntLimit": "25000",
  "posIntLimit": "50000",
  "eComIntLimit": "30000",
  "contIntLimit": "15000",
  "activatedForInternationalLimit": "Y",
  "atmDomFlag": "Y",
  "posDomFlag": "Y",
  "ecomDomFlag": "Y",
  "contDomFlag": "Y",
  "atmIntFlag": "Y",
  "posIntFlag": "N",
  "ecomIntFlag": "Y",
  "contIntFlag": "N"
}
```

---

## ERROR RESPONSES

### Validation Error (400 Bad Request)

When `@NotBlank` validation fails:

```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "userId is mandatory"
}
```

### Invalid Session (403 Forbidden)

When session validation fails (`sessionCheck=true`):

```
HTTP/1.1 403 Forbidden

"Invalid Session"
```

### DEH Empty Response (500 Internal Server Error)

When DEH returns empty body:

```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Empty response from DEH"
}
```

### DEH Timeout (500 Internal Server Error)

When DEH does not respond within timeout (connect: 5000ms, read: 5000ms):

```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "I/O error on POST request"
}
```

---

## COMPLETE FLOW DIAGRAM

```
┌──────────┐         ┌──────────────────────┐         ┌──────────────┐
│  UI App  │         │   My Application     │         │  DEH (ICICI) │
│          │         │   (Spring Boot)      │         │              │
└────┬─────┘         └──────────┬───────────┘         └──────┬───────┘
     │                          │                             │
     │  POST /fetchDebitCardLimits                            │
     │  Content-Type: application/json                        │
     │  Cookie: VirtualUserSession=abc123                     │
     │  {                        │                            │
     │    "userId": "USER001",   │                            │
     │    "bankId": "ICICI",     │                            │
     │    "accountNumber": "...",│                            │
     │    "debitCardNumber":"..."│                            │
     │  }                        │                            │
     │ ─────────────────────────>│                            │
     │                           │                            │
     │                    1. Validate @NotBlank               │
     │                    2. Validate Session (Redis)         │
     │                    3. Serialize to JSON                │
     │                    4. Generate AES Key (16 chars)      │
     │                    5. AES/CBC Encrypt JSON             │
     │                    6. RSA Encrypt AES Key              │
     │                    7. Build encrypted envelope         │
     │                           │                            │
     │                           │  POST /v1/.../getLimits    │
     │                           │  Content-Type: text/plain  │
     │                           │  apikey: ...               │
     │                           │  Authorization: <token>    │
     │                           │  {encrypted envelope}      │
     │                           │ ──────────────────────────>│
     │                           │                            │
     │                           │  {encrypted response}      │
     │                           │ <──────────────────────────│
     │                           │                            │
     │                    8. RSA Decrypt AES Key              │
     │                    9. Extract IV (first 16 bytes)      │
     │                   10. AES/CBC Decrypt payload          │
     │                   11. Deserialize to Response POJO     │
     │                           │                            │
     │  HTTP 200 OK              │                            │
     │  Content-Type: application/json                        │
     │  {                        │                            │
     │    "accountNumber": "...",│                            │
     │    "debitCardNumber":"...",                             │
     │    "atmLimit": "50000",   │                            │
     │    ...                    │                            │
     │  }                        │                            │
     │ <─────────────────────────│                            │
     │                           │                            │
```
