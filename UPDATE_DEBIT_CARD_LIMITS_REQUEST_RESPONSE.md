# Update Debit Card Limits - Request & Response

## API Endpoint

```
POST /customerservice/bankaccounts/updateDebitCardLimits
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

### Request Model: `UpdateDebitCardLimitRequest`

**Source File:** `com.icici.spring.model.UpdateDebitCardLimitRequest`

#### Mandatory Fields (6 fields - all `@NotBlank`)

| #  | Field Name        | Type   | Mandatory | Validation                                | Description                          |
|----|-------------------|--------|-----------|-------------------------------------------|--------------------------------------|
| 1  | `userId`          | String | Yes       | `@NotBlank("userId is mandatory")`        | Unique user identifier               |
| 2  | `bankId`          | String | Yes       | `@NotBlank("bankId is mandatory")`        | Bank identifier                      |
| 3  | `accountNumber`   | String | Yes       | `@NotBlank("accountNumber is mandatory")` | Customer's account number            |
| 4  | `debitCardNumber`  | String | Yes       | `@NotBlank("debitCardNumber is mandatory")` | Debit card number                |
| 5  | `limitChange`     | String | Yes       | `@NotBlank("limitChange is mandatory")`   | Type of limit change operation       |
| 6  | `typeOflimit`     | String | Yes       | `@NotBlank("typeOflimit is mandatory")`   | Category of limit being updated      |

#### Optional Fields - Domestic Limits (4 fields)

| #  | Field Name     | Type   | Mandatory | Description                                |
|----|----------------|--------|-----------|--------------------------------------------|
| 7  | `limitForCW`   | String | No        | Domestic ATM (Cash Withdrawal) limit       |
| 8  | `limitForRT`   | String | No        | Domestic POS (Retail Transaction) limit    |
| 9  | `limitForET`   | String | No        | Domestic E-Commerce (E-Transaction) limit  |
| 10 | `limitForCP`   | String | No        | Domestic Contactless Payment limit         |

#### Optional Fields - International Limits (4 fields)

| #  | Field Name      | Type   | Mandatory | Description                                  |
|----|-----------------|--------|-----------|--------------------------------------------- |
| 11 | `ilimitForCW`   | String | No        | International ATM (Cash Withdrawal) limit    |
| 12 | `ilimitForRT`   | String | No        | International POS (Retail Transaction) limit |
| 13 | `ilimitForET`   | String | No        | International E-Commerce limit               |
| 14 | `ilimitForCP`   | String | No        | International Contactless Payment limit      |

#### Optional Fields - Domestic Flags (4 fields)

| #  | Field Name           | Type   | Mandatory | Description                                |
|----|----------------------|--------|-----------|--------------------------------------------|
| 15 | `atmDomesticFlag`    | String | No        | Enable/Disable ATM domestic (`Y`/`N`)      |
| 16 | `posDomesticFlag`    | String | No        | Enable/Disable POS domestic (`Y`/`N`)      |
| 17 | `ecomDomesticFlag`   | String | No        | Enable/Disable E-Commerce domestic (`Y`/`N`) |
| 18 | `nfcDomesticFlag`    | String | No        | Enable/Disable Contactless domestic (`Y`/`N`) |

#### Optional Fields - International Flags (4 fields)

| #  | Field Name               | Type   | Mandatory | Description                                      |
|----|--------------------------|--------|-----------|--------------------------------------------------|
| 19 | `atmInternationalFlag`   | String | No        | Enable/Disable ATM international (`Y`/`N`)       |
| 20 | `posInternationalFlag`   | String | No        | Enable/Disable POS international (`Y`/`N`)       |
| 21 | `ecomInternationalFlag`  | String | No        | Enable/Disable E-Commerce international (`Y`/`N`) |
| 22 | `nfcInternationalFlag`   | String | No        | Enable/Disable Contactless international (`Y`/`N`) |

#### Optional Fields - Others (2 fields)

| #  | Field Name                        | Type   | Mandatory | Description                                  |
|----|-----------------------------------|--------|-----------|----------------------------------------------|
| 23 | `emailID`                         | String | No        | Customer's email address                     |
| 24 | `activatedForInternationalLimit`  | String | No        | Activate international limits (`Y`/`N`)      |

### Sample Request - Update Domestic Limits (UI to Application)

```json
{
  "userId": "USER001",
  "bankId": "ICICI",
  "accountNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "limitChange": "DOMESTIC",
  "typeOflimit": "DAILY",
  "limitForCW": "50000",
  "limitForRT": "100000",
  "limitForET": "75000",
  "limitForCP": "25000",
  "atmDomesticFlag": "Y",
  "posDomesticFlag": "Y",
  "ecomDomesticFlag": "Y",
  "nfcDomesticFlag": "Y"
}
```

**Note:** `spring.jackson.default-property-inclusion=non_null` — null optional fields are excluded when serializing to JSON before encryption.

### Sample Request - Update International Limits (UI to Application)

```json
{
  "userId": "USER001",
  "bankId": "ICICI",
  "accountNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "limitChange": "INTERNATIONAL",
  "typeOflimit": "DAILY",
  "ilimitForCW": "25000",
  "ilimitForRT": "50000",
  "ilimitForET": "30000",
  "ilimitForCP": "15000",
  "atmInternationalFlag": "Y",
  "posInternationalFlag": "N",
  "ecomInternationalFlag": "Y",
  "nfcInternationalFlag": "N",
  "activatedForInternationalLimit": "Y",
  "emailID": "customer@example.com"
}
```

### Sample Request - Update Both Limits & Flags (UI to Application)

```json
{
  "userId": "USER001",
  "bankId": "ICICI",
  "accountNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "limitChange": "BOTH",
  "typeOflimit": "DAILY",
  "limitForCW": "50000",
  "limitForRT": "100000",
  "limitForET": "75000",
  "limitForCP": "25000",
  "ilimitForCW": "25000",
  "ilimitForRT": "50000",
  "ilimitForET": "30000",
  "ilimitForCP": "15000",
  "atmDomesticFlag": "Y",
  "posDomesticFlag": "Y",
  "ecomDomesticFlag": "Y",
  "nfcDomesticFlag": "Y",
  "atmInternationalFlag": "Y",
  "posInternationalFlag": "Y",
  "ecomInternationalFlag": "Y",
  "nfcInternationalFlag": "Y",
  "activatedForInternationalLimit": "Y",
  "emailID": "customer@example.com"
}
```

### Encrypted Request (Application to DEH)

After encryption via `CryptoUtil.encryptPayload()`, the application sends to DEH:

```
POST https://mwpuat.icicibankltd.com/v1/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits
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

### Response Model: `UpdateDebitCardLimitResponse`

**Source File:** `com.icici.spring.model.UpdateDebitCardLimitResponse`

**Note:** `spring.jackson.default-property-inclusion=non_null` — null fields are excluded from JSON output.

#### Nested Object: `RequestId`

| #  | Field Name       | Type   | Description                        |
|----|------------------|--------|------------------------------------|
| 1  | `codeType`       | String | Type code of the request           |
| 2  | `cmCode`         | String | CM code identifier                 |
| 3  | `codeDescription`| String | Description of the request code    |

#### Nested Object: `RequestStatus`

| #  | Field Name       | Type   | Description                        |
|----|------------------|--------|------------------------------------|
| 1  | `codeType`       | String | Status code type                   |
| 2  | `cmCode`         | String | CM code identifier                 |
| 3  | `codeDescription`| String | Description of the status          |

#### Response Fields

| #  | Field Name                        | Type          | Category                  | Description                                  |
|----|-----------------------------------|---------------|---------------------------|----------------------------------------------|
| 1  | `requestId`                       | `RequestId`   | Status Objects            | Nested request identifier object             |
| 2  | `requestStatus`                   | `RequestStatus` | Status Objects          | Nested request status object                 |
| 3  | `accountNumber`                   | String        | Account Info              | Customer's account number                    |
| 4  | `debitCardNumber`                 | String        | Account Info              | Debit card number                            |
| 5  | `emailID`                         | String        | Account Info              | Customer's registered email                  |
| 6  | `mobileNumber`                    | String        | Account Info              | Customer's registered mobile                 |
| 7  | `atmlimit`                        | String        | Domestic Limits           | Updated ATM withdrawal limit (domestic)      |
| 8  | `poslimit`                        | String        | Domestic Limits           | Updated POS transaction limit (domestic)     |
| 9  | `ecomlimit`                       | String        | Domestic Limits           | Updated E-Commerce limit (domestic)          |
| 10 | `contDomLimit`                    | String        | Domestic Limits           | Updated Contactless limit (domestic)         |
| 11 | `atmIntLimit`                     | String        | International Limits      | Updated ATM withdrawal limit (international) |
| 12 | `posIntLimit`                     | String        | International Limits      | Updated POS transaction limit (international)|
| 13 | `ecomIntLimit`                    | String        | International Limits      | Updated E-Commerce limit (international)     |
| 14 | `contIntLimit`                    | String        | International Limits      | Updated Contactless limit (international)    |
| 15 | `activatedForInternationalLimit`  | String        | International Flag        | Whether international limits are activated   |

### Sample Success Response (Application to UI - Plain JSON)

```json
{
  "requestId": {
    "codeType": "REQUEST",
    "cmCode": "REQ001",
    "codeDescription": "Update Debit Card Limits"
  },
  "requestStatus": {
    "codeType": "STATUS",
    "cmCode": "0",
    "codeDescription": "SUCCESS"
  },
  "accountNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "emailID": "customer@example.com",
  "mobileNumber": "9876543210",
  "atmlimit": "50000",
  "poslimit": "100000",
  "ecomlimit": "75000",
  "contDomLimit": "25000",
  "atmIntLimit": "25000",
  "posIntLimit": "50000",
  "ecomIntLimit": "30000",
  "contIntLimit": "15000",
  "activatedForInternationalLimit": "Y"
}
```

### Sample Failure Response (Application to UI)

```json
{
  "requestId": {
    "codeType": "REQUEST",
    "cmCode": "REQ001",
    "codeDescription": "Update Debit Card Limits"
  },
  "requestStatus": {
    "codeType": "STATUS",
    "cmCode": "-1",
    "codeDescription": "FAILURE - Invalid card number"
  }
}
```

---

## ERROR RESPONSES

### Validation Error (400 Bad Request)

When `@NotBlank` validation fails on any mandatory field:

**Missing userId:**
```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "userId is mandatory"
}
```

**Missing limitChange:**
```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "limitChange is mandatory"
}
```

**Missing typeOflimit:**
```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "typeOflimit is mandatory"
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
     │  POST /updateDebitCardLimits                           │
     │  Content-Type: application/json                        │
     │  Cookie: VirtualUserSession=abc123                     │
     │  {                        │                            │
     │    "userId": "USER001",   │                            │
     │    "bankId": "ICICI",     │                            │
     │    "accountNumber": "...",│                            │
     │    "debitCardNumber":"...",│                           │
     │    "limitChange": "DOMESTIC",                          │
     │    "typeOflimit": "DAILY",│                            │
     │    "limitForCW": "50000", │                            │
     │    ...                    │                            │
     │  }                        │                            │
     │ ─────────────────────────>│                            │
     │                           │                            │
     │                    1. Validate @NotBlank (6 fields)    │
     │                    2. Validate Session (Redis)         │
     │                    3. Serialize to JSON (non_null)     │
     │                    4. Generate AES Key (16 chars)      │
     │                    5. AES/CBC Encrypt JSON             │
     │                    6. RSA Encrypt AES Key              │
     │                    7. Build encrypted envelope         │
     │                           │                            │
     │                           │  POST /v1/.../updateLimits │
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
     │                       (with RequestId & RequestStatus) │
     │                           │                            │
     │  HTTP 200 OK              │                            │
     │  Content-Type: application/json                        │
     │  {                        │                            │
     │    "requestId": {...},    │                            │
     │    "requestStatus": {...},│                            │
     │    "accountNumber": "...",│                            │
     │    "atmlimit": "50000",   │                            │
     │    ...                    │                            │
     │  }                        │                            │
     │ <─────────────────────────│                            │
     │                           │                            │
```
