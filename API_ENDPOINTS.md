# API Endpoints for UI Integration

**Base URL:** `http://<server>:8081`

---

## BankAccount Module

| # | API | Method | Endpoint | Content-Type |
|---|-----|--------|----------|--------------|
| 1 | Bank Account List | POST | `/bankaccount/bankAccountList` | `application/json` |
| 2 | Bank Account Detail | POST | `/bankaccount/bankAccountDetail` | `application/json` |
| 3 | Mini Transaction Detail | POST | `/bankaccount/miniTransactionDetail` | `application/json` |
| 4 | Detailed Statement | POST | `/bankaccount/detailedStatement` | `application/json` |
| 5 | E-Statement | POST | `/bankaccount/estatement` | `application/json` |
| 6 | Fetch UEDT | POST | `/bankaccount/fetchUEDT` | `application/json` |
| 7 | Update Primary Account | POST | `/bankaccount/updatePrimaryAccount` | `application/json` |
| 8 | Fetch Primary Account | POST | `/bankaccount/fetchPrimaryAccount` | `application/json` |
| 9 | Session Validation | POST | `/bankaccount/sessionValidation` | `application/json` |

**Headers:** `Content-Type: application/json`, `Authorization: <token>`, `Cookie: session=<id>`

---

## Card Limit Module (v1 - Legacy, No Field Validation)

| # | API | Method | Endpoint |
|---|-----|--------|----------|
| 10 | Fetch Card Limits | POST | `/v1/servicerequest/banks/users/servicerequests/cardDetails/getLimits` |
| 11 | Update Card Limits | POST | `/v1/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits` |
| 12 | Upgrade Card | POST | `/v1/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest` |

**Headers:** `Content-Type: application/json`, `Authorization: <token>`, `apikey: <key>` (optional)

---

## Debit Card Module (v2 - With Encryption + Validation)

| # | API | Method | Endpoint |
|---|-----|--------|----------|
| 13 | Fetch Debit Card Limits | POST | `/v2/servicerequest/banks/users/servicerequests/cardDetails/getLimits` |
| 14 | Update Debit Card Limits | POST | `/v2/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits` |
| 15 | Upgrade ATM Debit Card | POST | `/v2/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest` |

**Headers:**
```
Content-Type: text/plain    (encrypted request body)
apikey: <api-key>
Authorization: <auth-token>
```

**Response:** `application/json` (plain JSON, decrypted by the microservice)

> **Note:** v2 endpoints accept `text/plain` because the request body is an encrypted string. The microservice decrypts it, validates, re-encrypts for DEH, then returns the DEH response as plain JSON.

---

## v2 Request/Response Flow

```
UI sends encrypted request (text/plain)
    |
    v
Microservice decrypts with RSA Private Key
    |
    v
Validates fields (@NotBlank)
    |
    v
Re-encrypts with RSA Public Key --> sends to DEH
    |
    v
DEH returns encrypted response
    |
    v
Microservice decrypts with RSA Private Key
    |
    v
UI receives plain JSON response (application/json)
```

---

## 1. Fetch Debit Card Limit (v2)

```
POST /v2/servicerequest/banks/users/servicerequests/cardDetails/getLimits
```

**Request (plain, before encryption):**
```json
{
  "userId": "string",
  "bankId": "string",
  "accountNumber": "string",
  "debitCardNumber": "string"
}
```

**All fields are mandatory** (`@NotBlank`).

---

## 2. Update Debit Card Limit (v2)

```
POST /v2/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits
```

**Request (plain, before encryption):**
```json
{
  "userId": "string",
  "bankId": "string",
  "accountNumber": "string",
  "debitCardNumber": "string",
  "limitChange": "string",
  "typeOflimit": "string"
}
```

**Mandatory fields:** `userId`, `bankId`, `accountNumber`, `debitCardNumber`, `limitChange`, `typeOflimit`

---

## 3. Upgrade ATM Debit Card (v2)

```
POST /v2/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest
```

**Request (plain, before encryption):**
```json
{
  "userId": "string",
  "bankId": "string",
  "savingsAccNumber": "string",
  "debitCardNumber": "string",
  "debitCardType": "string",
  "mobileNumber": "string",
  "emailId": "string",
  "panCardDetails": "string",
  "CardTypeRadio": "string",
  "nameOnCard": "string",
  "expDebitCardType": "string",
  "minorAct": "string",
  "edcType": "string",
  "mode": "string",
  "typeOfAddress": "string"
}
```

**All fields listed above are mandatory** (`@NotBlank`).

---

## Quick Reference - All Endpoints

| # | Module | API | Endpoint |
|---|--------|-----|----------|
| 1 | BankAccount | Bank Account List | `/bankaccount/bankAccountList` |
| 2 | BankAccount | Bank Account Detail | `/bankaccount/bankAccountDetail` |
| 3 | BankAccount | Mini Transaction | `/bankaccount/miniTransactionDetail` |
| 4 | BankAccount | Detailed Statement | `/bankaccount/detailedStatement` |
| 5 | BankAccount | E-Statement | `/bankaccount/estatement` |
| 6 | BankAccount | Fetch UEDT | `/bankaccount/fetchUEDT` |
| 7 | BankAccount | Update Primary Account | `/bankaccount/updatePrimaryAccount` |
| 8 | BankAccount | Fetch Primary Account | `/bankaccount/fetchPrimaryAccount` |
| 9 | BankAccount | Session Validation | `/bankaccount/sessionValidation` |
| 10 | Card Limit (v1) | Fetch Limits | `/v1/.../cardDetails/getLimits` |
| 11 | Card Limit (v1) | Update Limits | `/v1/.../cardUpdateDetails/updateLimits` |
| 12 | Card Limit (v1) | Upgrade Card | `/v1/.../corpcustomdebitcards/upgraderequest` |
| 13 | Debit Card (v2) | Fetch Limits | `/v2/.../cardDetails/getLimits` |
| 14 | Debit Card (v2) | Update Limits | `/v2/.../cardUpdateDetails/updateLimits` |
| 15 | Debit Card (v2) | Upgrade Card | `/v2/.../corpcustomdebitcards/upgraderequest` |
