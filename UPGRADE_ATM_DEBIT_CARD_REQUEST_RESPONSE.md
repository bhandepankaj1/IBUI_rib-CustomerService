# Upgrade ATM/Debit Card - Request & Response

## API Endpoint

```
POST /customerservice/bankaccounts/upgradeAtmDebitCard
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

### Request Model: `UpgradeAtmDebitCardRequest`

**Source File:** `com.icici.spring.model.UpgradeAtmDebitCardRequest`

**Special Note:** `CardTypeRadio` field uses `@JsonProperty("CardTypeRadio")` for uppercase JSON key mapping.

#### Mandatory Fields (15 fields - all `@NotBlank`)

| #  | Field Name         | Type   | Mandatory | Validation                                    | JSON Key          | Description                          |
|----|--------------------|--------|-----------|-----------------------------------------------|-------------------|--------------------------------------|
| 1  | `userId`           | String | Yes       | `@NotBlank("userId is mandatory")`            | `userId`          | Unique user identifier               |
| 2  | `bankId`           | String | Yes       | `@NotBlank("bankId is mandatory")`            | `bankId`          | Bank identifier                      |
| 3  | `savingsAccNumber` | String | Yes       | `@NotBlank("savingsAccNumber is mandatory")`  | `savingsAccNumber` | Savings account number              |
| 4  | `debitCardNumber`  | String | Yes       | `@NotBlank("debitCardNumber is mandatory")`   | `debitCardNumber`  | Current debit card number           |
| 5  | `debitCardType`    | String | Yes       | `@NotBlank("debitCardType is mandatory")`     | `debitCardType`    | Current debit card type             |
| 6  | `mobileNumber`     | String | Yes       | `@NotBlank("mobileNumber is mandatory")`      | `mobileNumber`     | Customer's mobile number            |
| 7  | `emailId`          | String | Yes       | `@NotBlank("emailId is mandatory")`           | `emailId`          | Customer's email address            |
| 8  | `panCardDetails`   | String | Yes       | `@NotBlank("panCardDetails is mandatory")`    | `panCardDetails`   | PAN card details                    |
| 9  | `CardTypeRadio`    | String | Yes       | `@NotBlank("CardTypeRadio is mandatory")`     | **`CardTypeRadio`** | Card type selection (uppercase key) |
| 10 | `nameOnCard`       | String | Yes       | `@NotBlank("nameOnCard is mandatory")`        | `nameOnCard`       | Name to be printed on card          |
| 11 | `expDebitCardType`  | String | Yes       | `@NotBlank("expDebitCardType is mandatory")` | `expDebitCardType`  | Expected/requested debit card type  |
| 12 | `minorAct`         | String | Yes       | `@NotBlank("minorAct is mandatory")`          | `minorAct`         | Minor account flag (`Y`/`N`)        |
| 13 | `edcType`          | String | Yes       | `@NotBlank("edcType is mandatory")`           | `edcType`          | EDC type code                       |
| 14 | `mode`             | String | Yes       | `@NotBlank("mode is mandatory")`              | `mode`             | Request mode                        |
| 15 | `typeOfAddress`    | String | Yes       | `@NotBlank("typeOfAddress is mandatory")`     | `typeOfAddress`    | Address type: `"Communication Address"` or `"iBOX"` |

#### Conditional Fields - Communication Address (when `typeOfAddress = "Communication Address"`)

| #  | Field Name     | Type   | Mandatory    | Description                                |
|----|----------------|--------|--------------|--------------------------------------------|
| 16 | `addrType`     | String | Conditional  | Address type code                          |
| 17 | `commAddress`  | String | Conditional  | Full communication address                 |
| 18 | `city`         | String | Conditional  | City name                                  |
| 19 | `state`        | String | Conditional  | State name                                 |

#### Conditional Fields - iBOX (when `typeOfAddress = "iBOX"`)

| #  | Field Name            | Type   | Mandatory    | Description                              |
|----|-----------------------|--------|--------------|------------------------------------------|
| 16 | `addrType`            | String | Conditional  | Address type code                        |
| 20 | `iboxCity`            | String | Conditional  | iBOX city location                       |
| 21 | `iboxState`           | String | Conditional  | iBOX state location                      |
| 22 | `iboxTerminal`        | String | Conditional  | iBOX terminal identifier                 |
| 23 | `iboxTerminalAddress` | String | Conditional  | iBOX terminal full address               |

### Sample Request - Communication Address (UI to Application)

```json
{
  "userId": "USER001",
  "bankId": "ICICI",
  "savingsAccNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "debitCardType": "Classic",
  "mobileNumber": "9876543210",
  "emailId": "customer@example.com",
  "panCardDetails": "ABCDE1234F",
  "CardTypeRadio": "Platinum",
  "nameOnCard": "RAJESH KUMAR",
  "expDebitCardType": "Platinum",
  "minorAct": "N",
  "edcType": "EDC001",
  "mode": "UPGRADE",
  "typeOfAddress": "Communication Address",
  "addrType": "HOME",
  "commAddress": "123, MG Road, Andheri East",
  "city": "Mumbai",
  "state": "Maharashtra"
}
```

### Sample Request - iBOX (UI to Application)

```json
{
  "userId": "USER001",
  "bankId": "ICICI",
  "savingsAccNumber": "123456789012",
  "debitCardNumber": "4321567890123456",
  "debitCardType": "Classic",
  "mobileNumber": "9876543210",
  "emailId": "customer@example.com",
  "panCardDetails": "ABCDE1234F",
  "CardTypeRadio": "Platinum",
  "nameOnCard": "RAJESH KUMAR",
  "expDebitCardType": "Platinum",
  "minorAct": "N",
  "edcType": "EDC001",
  "mode": "UPGRADE",
  "typeOfAddress": "iBOX",
  "addrType": "IBOX",
  "iboxCity": "Mumbai",
  "iboxState": "Maharashtra",
  "iboxTerminal": "IBOX_MUM_001",
  "iboxTerminalAddress": "ICICI Bank, Fort Branch, Mumbai - 400001"
}
```

### Encrypted Request (Application to DEH)

After encryption via `CryptoUtil.encryptPayload()`, the application sends to DEH:

```
POST https://mwpuat.icicibankltd.com/v1/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest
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

### Response Model: `UpgradeAtmDebitCardResponse`

**Source File:** `com.icici.spring.model.UpgradeAtmDebitCardResponse`

**Note:** `spring.jackson.default-property-inclusion=non_null` — null fields are excluded from JSON output. iBOX fields appear only when `typeOfAddress = "iBOX"`.

#### Response Fields

| #  | Field Name            | Type   | Category              | Description                                  |
|----|-----------------------|--------|-----------------------|----------------------------------------------|
| 1  | `requestRefNo`        | String | Reference             | Unique request reference number              |
| 2  | `resCode`             | String | Status                | Response code (`0` = success)                |
| 3  | `respMessage`         | String | Status                | Response message (e.g., "SUCCESS")           |
| 4  | `userField37`         | String | User Fields           | Custom user field 37                         |
| 5  | `userField38`         | String | User Fields           | Custom user field 38                         |
| 6  | `dummyField3`         | String | User Fields           | Dummy field 3                                |
| 7  | `minorAct`            | String | Account Info          | Minor account flag                           |
| 8  | `typeOfAddress`       | String | Address Info          | Address type used in the request             |
| 9  | `classification1`     | String | Classification        | Classification code 1                        |
| 10 | `classification2`     | String | Classification        | Classification code 2                        |
| 11 | `mandUserField3`      | String | Classification        | Mandatory user field 3                       |
| 12 | `iboxCity`            | String | iBOX (Conditional)    | iBOX city (only if `typeOfAddress = "iBOX"`) |
| 13 | `iboxState`           | String | iBOX (Conditional)    | iBOX state (only if `typeOfAddress = "iBOX"`) |
| 14 | `iboxTerminal`        | String | iBOX (Conditional)    | iBOX terminal ID (only if `typeOfAddress = "iBOX"`) |
| 15 | `iboxTerminalAddress` | String | iBOX (Conditional)    | iBOX terminal address (only if `typeOfAddress = "iBOX"`) |

### Sample Success Response - Communication Address (Application to UI)

```json
{
  "requestRefNo": "REF20260215001234",
  "resCode": "0",
  "respMessage": "SUCCESS",
  "userField37": "PLATINUM_UPGRADE",
  "userField38": "APPROVED",
  "dummyField3": "",
  "minorAct": "N",
  "typeOfAddress": "Communication Address",
  "classification1": "DEBIT_CARD",
  "classification2": "UPGRADE",
  "mandUserField3": "PROCESSED"
}
```

**Note:** iBOX fields (`iboxCity`, `iboxState`, `iboxTerminal`, `iboxTerminalAddress`) are `null` and excluded from output due to `non_null` configuration.

### Sample Success Response - iBOX (Application to UI)

```json
{
  "requestRefNo": "REF20260215005678",
  "resCode": "0",
  "respMessage": "SUCCESS",
  "userField37": "PLATINUM_UPGRADE",
  "userField38": "APPROVED",
  "dummyField3": "",
  "minorAct": "N",
  "typeOfAddress": "iBOX",
  "classification1": "DEBIT_CARD",
  "classification2": "UPGRADE",
  "mandUserField3": "PROCESSED",
  "iboxCity": "Mumbai",
  "iboxState": "Maharashtra",
  "iboxTerminal": "IBOX_MUM_001",
  "iboxTerminalAddress": "ICICI Bank, Fort Branch, Mumbai - 400001"
}
```

### Sample Failure Response (Application to UI)

```json
{
  "requestRefNo": "REF20260215009999",
  "resCode": "-1",
  "respMessage": "FAILURE - Card upgrade not eligible for this account type"
}
```

---

## ERROR RESPONSES

### Validation Error (400 Bad Request)

When `@NotBlank` validation fails on any of the 15 mandatory fields:

**Missing userId:**
```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "userId is mandatory"
}
```

**Missing CardTypeRadio:**
```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "CardTypeRadio is mandatory"
}
```

**Missing typeOfAddress:**
```json
{
  "timestamp": "2026-02-15T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "typeOfAddress is mandatory"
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
     │  POST /upgradeAtmDebitCard                             │
     │  Content-Type: application/json                        │
     │  Cookie: VirtualUserSession=abc123                     │
     │  {                        │                            │
     │    "userId": "USER001",   │                            │
     │    "bankId": "ICICI",     │                            │
     │    "savingsAccNumber":"...",                            │
     │    "debitCardNumber":"...",│                            │
     │    "debitCardType":"Classic",                          │
     │    "mobileNumber":"...",  │                            │
     │    "emailId":"...",       │                            │
     │    "panCardDetails":"...",│                            │
     │    "CardTypeRadio":"Platinum",                         │
     │    "nameOnCard":"...",    │                            │
     │    "expDebitCardType":"...",                            │
     │    "minorAct":"N",        │                            │
     │    "edcType":"EDC001",    │                            │
     │    "mode":"UPGRADE",      │                            │
     │    "typeOfAddress":"iBOX",│                            │
     │    "iboxCity":"Mumbai",   │                            │
     │    ...                    │                            │
     │  }                        │                            │
     │ ─────────────────────────>│                            │
     │                           │                            │
     │                    1. Validate @NotBlank (15 fields)   │
     │                    2. Validate Session (Redis)         │
     │                    3. Serialize to JSON (non_null)     │
     │                       - CardTypeRadio → "CardTypeRadio"│
     │                    4. Generate AES Key (16 chars)      │
     │                    5. AES/CBC Encrypt JSON             │
     │                    6. RSA Encrypt AES Key              │
     │                    7. Build encrypted envelope         │
     │                           │                            │
     │                           │  POST /v1/.../upgraderequest│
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
     │                       (iBOX fields if typeOfAddress=iBOX)│
     │                           │                            │
     │  HTTP 200 OK              │                            │
     │  Content-Type: application/json                        │
     │  {                        │                            │
     │    "requestRefNo":"...",  │                            │
     │    "resCode": "0",        │                            │
     │    "respMessage":"SUCCESS",                            │
     │    "typeOfAddress":"iBOX",│                            │
     │    "iboxCity":"Mumbai",   │                            │
     │    ...                    │                            │
     │  }                        │                            │
     │ <─────────────────────────│                            │
     │                           │                            │
```
