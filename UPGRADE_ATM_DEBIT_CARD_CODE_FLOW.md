# Upgrade ATM/Debit Card - Line by Line Code Flow

## API Details

| Property | Value |
|----------|-------|
| **Method** | POST |
| **URL** | `/customerservice/bankaccounts/upgradeAtmDebitCard` |
| **Consumes** | application/json |
| **Produces** | application/json |
| **DEH Endpoint** | `{dehBaseUrl}/v1/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest` |

---

## Files Involved (Execution Order)

| # | File | Class | Role |
|---|------|-------|------|
| 1 | `config/UniqueIdFilter.java` | UniqueIdFilter | Assigns logId to request |
| 2 | `config/RequestLoggingFilter.java` | RequestLoggingFilter | Caches & logs request body |
| 3 | `config/CustomHttpServletRequestWrapper.java` | CustomHttpServletRequestWrapper | Wraps request for body re-read |
| 4 | `config/CardLimitSecurityFilter.java` | CardLimitSecurityFilter | Skipped (URI does not match) |
| 5 | `config/SecurityConfig.java` | SecurityConfig | CORS + permitAll |
| 6 | `model/UpgradeAtmDebitCardRequest.java` | UpgradeAtmDebitCardRequest | Request DTO (15 @NotBlank + 8 conditional) |
| 7 | `exception/RestExceptionHandler.java` | RestExceptionHandler | Handles validation errors (if any) |
| 8 | `controller/BankAccountCustomerServiceController.java` | BankAccountCustomerServiceController | REST endpoint |
| 9 | `service/RedisServiceProxy.java` | RedisServiceProxy | Feign client for session |
| 10 | `model/OAuthSession.java` | OAuthSession | Session token model |
| 11 | `service/CardLimitService.java` | CardLimitService | Business logic |
| 12 | `config/UpgradeAtmDebitCardProperties.java` | UpgradeAtmDebitCardProperties | DEH URL, keys config |
| 13 | `util/CryptoUtil.java` | CryptoUtil | Encrypt request / Decrypt response |
| 14 | `config/CardLimitRestTemplateConfig.java` | CardLimitRestTemplateConfig | RestTemplate bean |
| 15 | `model/UpgradeAtmDebitCardResponse.java` | UpgradeAtmDebitCardResponse | Response DTO (15 flat fields) |

---

## Line by Line Execution

### PHASE 1: Request Enters Application

UI Application sends (Communication Address scenario):

```
POST http://localhost:8081/customerservice/bankaccounts/upgradeAtmDebitCard
Content-Type: application/json
apikey: 11d9fSFdkAzxfgQTCrQGOU6Fym7gp6Cwbt08tIIHATw2wjk
Cookie: VirtualUserSession=abc123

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

---

### PHASE 2: UniqueIdFilter (Request Correlation)

**File:** `config/UniqueIdFilter.java`

| Line | Code | What Happens |
|------|------|-------------|
| 23 | `doFilterInternal(request, response, chain)` | Filter triggered for every request |
| 27 | `final String token = extractToken(request)` | Calls extractToken() |
| 43 | `String token = request.getHeader(requestHeader)` | Reads `logId` header from request |
| 45-47 | `if (token == null)` `token = UUID.randomUUID().toString()` | No logId header found, generates UUID e.g. `"c3a5b7d9-0e2f-4a6b-8c1d-3e5f7a9b0c2d"` |
| 28 | `MDC.put(mdcKey, token)` | Stores UUID in MDC (thread-local) for all log entries |
| 30-32 | `if (response.getHeaders("logId").isEmpty())` `response.addHeader(responseHeader, token)` | Adds `logId` header to HTTP response |
| 35 | `chain.doFilter(request, response)` | Passes request to next filter |
| 38 | `MDC.remove(mdcKey)` | Cleans up MDC after request completes (in finally block) |

---

### PHASE 3: RequestLoggingFilter (Body Caching & Logging)

**File:** `config/RequestLoggingFilter.java`
**Registered via:** `config/FilterConfig.java` line 13 -> `registrationBean.setFilter(new RequestLoggingFilter())` for pattern `/*`

| Line | Code | What Happens |
|------|------|-------------|
| 22 | `doFilter(request, response, chain)` | Filter triggered |
| 25 | `HttpServletRequest httpServletRequest = (HttpServletRequest) request` | Cast to HttpServletRequest |
| 28 | `CustomHttpServletRequestWrapper wrappedRequest = new CustomHttpServletRequestWrapper(httpServletRequest)` | **Creates wrapper to cache body** |

**File:** `config/CustomHttpServletRequestWrapper.java` (called at line 28 above)

| Line | Code | What Happens |
|------|------|-------------|
| 19 | `public CustomHttpServletRequestWrapper(HttpServletRequest request)` | Constructor called |
| 21 | `InputStream requestInputStream = request.getInputStream()` | Gets raw input stream |
| 22 | `ByteArrayOutputStream buffer = new ByteArrayOutputStream()` | Creates buffer |
| 24-27 | `while ((bytesRead = requestInputStream.read(data, 0, data.length)) != -1)` `buffer.write(data, 0, bytesRead)` | Reads entire request body into buffer (1024 bytes at a time) |
| 28 | `this.cachedBody = buffer.toByteArray()` | Stores body as `byte[]` so it can be read multiple times |

**Back to RequestLoggingFilter:**

| Line | Code | What Happens |
|------|------|-------------|
| 31 | `String body = new String(wrappedRequest.getCachedBody(), StandardCharsets.UTF_8)` | Converts cached body to String (the full 18-field JSON) |
| 35 | `String sanitizedBody = sanitizeForLogs(body)` | Sanitizes: truncates at 500 chars, escapes `\n`, `\r`, `\t`, `\\`, replaces non-printable chars |
| 36 | `LOGGER.debug("Sanitized Request Body: {}", sanitizedBody)` | Logs sanitized body at DEBUG level (body is ~500 chars so may truncate with `...`) |
| 39 | `chain.doFilter(wrappedRequest, response)` | Passes **wrapped** request (with cached body) to next filter |

---

### PHASE 4: CardLimitSecurityFilter (Skipped)

**File:** `config/CardLimitSecurityFilter.java`

| Line | Code | What Happens |
|------|------|-------------|
| 32 | `shouldNotFilter(HttpServletRequest request)` | Called by Spring to decide if filter applies |
| 33 | `String uri = request.getRequestURI()` | URI = `/customerservice/bankaccounts/upgradeAtmDebitCard` |
| 34-35 | `return !uri.startsWith("/v1/servicerequest/banks/users") && !uri.startsWith("/v2/servicerequest/banks/users")` | Returns `true` (URI does NOT start with `/v1/` or `/v2/`) |
| | | **FILTER SKIPPED** - does not apply to this endpoint |

---

### PHASE 5: Spring Security (SecurityConfig)

**File:** `config/SecurityConfig.java`

| Line | Code | What Happens |
|------|------|-------------|
| 21 | `.cors(cors -> cors.configurationSource(corsConfigurationSource()))` | CORS check: allows all origins (`*`), all methods, all headers |
| 22 | `.csrf(csrf -> csrf.disable())` | CSRF disabled - POST request allowed without CSRF token |
| 23 | `.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())` | All requests permitted - no authentication required |
| | | **Request passes through security** |

---

### PHASE 6: Request Deserialization & Validation

**Spring Framework** reads the request body using `@RequestBody` and deserializes JSON into `UpgradeAtmDebitCardRequest`.

**File:** `model/UpgradeAtmDebitCardRequest.java`

**15 Mandatory fields (Jackson calls setters):**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 77 | `setUserId("SRIRET")` | `this.userId = "SRIRET"` |
| 85 | `setBankId("DBS")` | `this.bankId = "DBS"` |
| 93 | `setSavingsAccNumber("624225014838")` | `this.savingsAccNumber = "624225014838"` |
| 101 | `setDebitCardNumber("5166400558168317")` | `this.debitCardNumber = "5166400558168317"` |
| 109 | `setDebitCardType("Gemstone Debit Cards")` | `this.debitCardType = "Gemstone Debit Cards"` |
| 117 | `setMobileNumber("8054908448")` | `this.mobileNumber = "8054908448"` |
| 125 | `setEmailId("juhi@gmail.com")` | `this.emailId = "juhi@gmail.com"` |
| 133 | `setPanCardDetails("BBAPJ8519F")` | `this.panCardDetails = "BBAPJ8519F"` |
| 141 | `setCardTypeRadio("COR")` | `this.CardTypeRadio = "COR"` (via `@JsonProperty("CardTypeRadio")` at line 38) |
| 149 | `setNameOnCard("JUHI")` | `this.nameOnCard = "JUHI"` |
| 157 | `setExpDebitCardType("Sapphiro Debit Card")` | `this.expDebitCardType = "Sapphiro Debit Card"` |
| 165 | `setMinorAct("abcc")` | `this.minorAct = "abcc"` |
| 173 | `setEdcType("Expressions Coral Debit Card")` | `this.edcType = "Expressions Coral Debit Card"` |
| 181 | `setMode("C")` | `this.mode = "C"` |
| 189 | `setTypeOfAddress("Communication Address")` | `this.typeOfAddress = "Communication Address"` |

**3 Conditional fields for Communication Address:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 205 | `setCommAddress("h no 333")` | `this.commAddress = "h no 333"` |
| 213 | `setCity("chd")` | `this.city = "chd"` |
| 221 | `setState("chd")` | `this.state = "chd"` |

**4 Conditional fields for iBOX (NOT sent in this request, remain null):**

| Line | Field | Value |
|------|-------|-------|
| 67 | `iboxCity` | `null` |
| 68 | `iboxState` | `null` |
| 69 | `iboxTerminal` | `null` |
| 70 | `iboxTerminalAddress` | `null` |

**1 Optional field (NOT sent):**

| Line | Field | Value |
|------|-------|-------|
| 59 | `addrType` | `null` |

**Validation** (`@Valid` on controller parameter triggers Bean Validation):

| Line | Annotation | Field | Check | Result |
|------|-----------|-------|-------|--------|
| 13 | `@NotBlank(message = "userId is mandatory")` | userId | `"SRIRET"` != blank | PASS |
| 16 | `@NotBlank(message = "bankId is mandatory")` | bankId | `"DBS"` != blank | PASS |
| 19 | `@NotBlank(message = "savingsAccNumber is mandatory")` | savingsAccNumber | `"624225014838"` != blank | PASS |
| 22 | `@NotBlank(message = "debitCardNumber is mandatory")` | debitCardNumber | `"5166400558168317"` != blank | PASS |
| 25 | `@NotBlank(message = "debitCardType is mandatory")` | debitCardType | `"Gemstone Debit Cards"` != blank | PASS |
| 28 | `@NotBlank(message = "mobileNumber is mandatory")` | mobileNumber | `"8054908448"` != blank | PASS |
| 31 | `@NotBlank(message = "emailId is mandatory")` | emailId | `"juhi@gmail.com"` != blank | PASS |
| 34 | `@NotBlank(message = "panCardDetails is mandatory")` | panCardDetails | `"BBAPJ8519F"` != blank | PASS |
| 37 | `@NotBlank(message = "CardTypeRadio is mandatory")` | CardTypeRadio | `"COR"` != blank | PASS |
| 41 | `@NotBlank(message = "nameOnCard is mandatory")` | nameOnCard | `"JUHI"` != blank | PASS |
| 44 | `@NotBlank(message = "expDebitCardType is mandatory")` | expDebitCardType | `"Sapphiro Debit Card"` != blank | PASS |
| 47 | `@NotBlank(message = "minorAct is mandatory")` | minorAct | `"abcc"` != blank | PASS |
| 50 | `@NotBlank(message = "edcType is mandatory")` | edcType | `"Expressions Coral Debit Card"` != blank | PASS |
| 53 | `@NotBlank(message = "mode is mandatory")` | mode | `"C"` != blank | PASS |
| 57 | `@NotBlank(message = "typeOfAddress is mandatory")` | typeOfAddress | `"Communication Address"` != blank | PASS |

**If any validation fails**, Spring throws `MethodArgumentNotValidException` handled by:

**File:** `exception/RestExceptionHandler.java`

| Line | Code | What Happens |
|------|------|-------------|
| 27 | `handleMethodArgumentNotValid(ex, headers, status, request)` | Catches validation exception |
| 31 | `List<FieldValidationModel> list = new ArrayList<>()` | Creates error list |
| 33-39 | `for (ObjectError error : ex.getBindingResult().getAllErrors())` | Loops through each validation error |
| 34 | `String fieldName = ((FieldError) error).getField()` | Gets field name e.g. `"savingsAccNumber"` |
| 35 | `String errorMessage = error.getDefaultMessage()` | Gets message e.g. `"savingsAccNumber is mandatory"` |
| 38 | `new FieldValidationModel(errorMessage, code, fieldName, errorDescription)` | Creates error model |
| 42 | `new ResponseEntity<>(list, HttpStatus.BAD_REQUEST)` | Returns **400 Bad Request** with error list |

**In our case: All 15 mandatory fields are valid, so validation passes.**

---

### PHASE 7: Controller - upgradeAtmDebitCard()

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 86 | `@PostMapping(value = "/upgradeAtmDebitCard", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)` | Spring maps POST request to this method |
| 87 | `public ResponseEntity<?> upgradeAtmDebitCard(@RequestBody @Valid UpgradeAtmDebitCardRequest upgradeRequest,` | Method receives deserialized & validated request object (18 fields populated, 5 null) |
| 88 | `@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)` | Extracts `apikey` header (optional). `httpRequest` for cookie access |
| 91 | `LOGGER.info("[UPGRADE ATM DEBIT CARD] Plain JSON request received for userId: {}", upgradeRequest.getUserId())` | Logs: `"Plain JSON request received for userId: SRIRET"` |
| 93 | `String authorization = validateSessionAndGetToken(upgradeRequest.getUserId(), httpRequest)` | **Calls session validation** (see Phase 8) |

---

### PHASE 8: Session Validation - validateSessionAndGetToken()

**File:** `controller/BankAccountCustomerServiceController.java`

#### Path A: Local Mode (sessionCheck = false)

| Line | Code | What Happens |
|------|------|-------------|
| 123 | `private String validateSessionAndGetToken(String userId, HttpServletRequest httpRequest)` | Method called with `userId = "SRIRET"` |
| 124 | `if (!sessionCheck)` | `sessionCheck = false` (from `application-local.properties`) -> **TRUE** |
| 125 | `LOGGER.info("[SESSION] Session check DISABLED (local mode)...")` | Logs: session check disabled |
| 126 | `return ""` | Returns empty string (no access token needed locally) |

#### Path B: UAT/PROD Mode (sessionCheck = true)

| Line | Code | What Happens |
|------|------|-------------|
| 124 | `if (!sessionCheck)` | `sessionCheck = true` -> **FALSE**, continues |
| 129 | `if (proxy == null)` | Checks if Feign proxy is injected. If null -> return null (403) |
| 134 | `OAuthSession oAuthSession = proxy.loadTokenBasedOnId(userId)` | **Feign call to rib-redis-live** |

**File:** `service/RedisServiceProxy.java`

| Line | Code | What Happens |
|------|------|-------------|
| 10 | `@FeignClient(name = "rib-redis-live")` | Eureka discovers `rib-redis-live` service |
| 16 | `@PostMapping("/upi/loadTokenBasedOnId")` | POST to Redis service with userId in body |
| 17 | `public OAuthSession loadTokenBasedOnId(@RequestBody String userId)` | Returns OAuthSession from Redis |

**File:** `model/OAuthSession.java` (response from Redis)

| Line | Field | Value |
|------|-------|-------|
| 8 | `sessionId` | `"abc123"` (stored in Redis) |
| 9 | `access_token` | `"Bearer eyJhbGciOi..."` (OAuth token for DEH) |

**Back to Controller:**

| Line | Code | What Happens |
|------|------|-------------|
| 135 | `if (oAuthSession == null \|\| oAuthSession.getSessionId() == null)` | Checks Redis returned valid session |
| 139 | `String sessionId = retrieveSessionIdFromCookie(httpRequest)` | **Extracts cookie value** |

**retrieveSessionIdFromCookie():**

| Line | Code | What Happens |
|------|------|-------------|
| 148 | `Cookie[] cookies = request.getCookies()` | Gets all cookies from HTTP request |
| 149-150 | `if (cookies == null) return null` | If no cookies -> returns null |
| 152-155 | `for (Cookie cookie : cookies)` `if (VIRTUAL_SESSION.equals(cookie.getName()))` `return cookie.getValue()` | Finds cookie named `"VirtualUserSession"`, returns `"abc123"` |

**Back to validateSessionAndGetToken():**

| Line | Code | What Happens |
|------|------|-------------|
| 140 | `if (!oAuthSession.getSessionId().equals(sessionId))` | Compares Redis `"abc123"` with cookie `"abc123"` -> **MATCH** |
| 144 | `return oAuthSession.getAccess_token()` | Returns `"Bearer eyJhbGciOi..."` |

---

### PHASE 9: Controller Continues After Session Validation

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 93 | `String authorization = validateSessionAndGetToken(...)` | `authorization = ""` (local) or `"Bearer eyJ..."` (uat) |
| 94 | `if (authorization == null)` | Not null -> continues |
| 100-101 | `UpgradeAtmDebitCardResponse response = cardLimitService.upgradeAtmDebitCard(upgradeRequest, apikey, authorization)` | **Calls service layer** (see Phase 10) |

---

### PHASE 10: Service - upgradeAtmDebitCard()

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 159 | `public UpgradeAtmDebitCardResponse upgradeAtmDebitCard(UpgradeAtmDebitCardRequest request, String apikey, String authorization)` | Method called |
| 160 | `log.info("[UPGRADE ATM DEBIT CARD SERVICE] Processing request for userId: {}", request.getUserId())` | Logs: `"Processing request for userId: SRIRET"` |
| 162 | `String plainJson = mapper.writeValueAsString(request)` | **Serializes Java object to JSON string** (18 non-null fields; 5 null fields excluded by `non_null` config) |
| 163 | `log.info("[UPGRADE ATM DEBIT CARD SERVICE] Plain JSON size: {} chars", plainJson.length())` | Logs: `"Plain JSON size: 420 chars"` (approx) |
| 165 | `String encryptedRequest = CryptoUtil.encryptPayload(plainJson, upgradeProps.getPubKeyRequest())` | **Calls encryption** (see Phase 11) |

**Serialized JSON (plainJson) - Communication Address scenario:**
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
  "CardTypeRadio": "COR",
  "nameOnCard": "JUHI",
  "expDebitCardType": "Sapphiro Debit Card",
  "minorAct": "abcc",
  "edcType": "Expressions Coral Debit Card",
  "mode": "C",
  "typeOfAddress": "Communication Address",
  "commAddress": "h no 333",
  "city": "chd",
  "state": "chd"
}
```

> **Note:** `@JsonProperty("CardTypeRadio")` at line 38 ensures the JSON field name is `"CardTypeRadio"` (uppercase C) even though getter is `getCardTypeRadio()`. Null fields (`addrType`, `iboxCity`, `iboxState`, `iboxTerminal`, `iboxTerminalAddress`) are excluded by `spring.jackson.default-property-inclusion=non_null`.

---

### PHASE 11: CryptoUtil.encryptPayload() - Encrypt Request

**File:** `util/CryptoUtil.java`

| Line | Code | What Happens |
|------|------|-------------|
| 55 | `public static String encryptPayload(String plainJson, String pubKeyBase64)` | Called with plain JSON + RSA public key (Base64) |
| 56 | `log.info("[CRYPTO ENCRYPT] Starting payload encryption, size: {} chars", plainJson.length())` | Logs: `"Starting payload encryption, size: 420 chars"` |

**Step 11a: Load RSA Public Key**

| Line | Code | What Happens |
|------|------|-------------|
| 58 | `PublicKey publicKey = loadPublicKeyFromBase64(pubKeyBase64)` | Calls helper method |
| 30 | `log.info("[CRYPTO] Loading RSA public key from Base64 ({} chars)", base64Key.length())` | Logs key length |
| 31 | `byte[] keyBytes = Base64.getDecoder().decode(base64Key)` | Decodes Base64 string to bytes |
| 32 | `X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes)` | Creates X509 key spec |
| 33 | `PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(spec)` | Generates RSA PublicKey object (2048-bit) |
| 35 | `return publicKey` | Returns public key |

**Step 11b: Generate AES Session Key**

| Line | Code | What Happens |
|------|------|-------------|
| 60 | `String sessionKey = generateRandomSessionKey()` | Calls helper method |
| 48 | `StringBuilder sb = new StringBuilder(16)` | Creates 16-char builder |
| 49-51 | `for (int i = 0; i < 16; i++)` `sb.append(ALPHANUMERIC.charAt(RANDOM.nextInt(...)))` | Generates 16 random alphanumeric chars e.g. `"bD4fH8jL0nP2rT6v"` |
| 52 | `return sb.toString()` | Returns random session key |
| 61 | `byte[] aesKeyBytes = sessionKey.getBytes("UTF-8")` | Converts to byte array (16 bytes = 128-bit AES key) |

**Step 11c: Generate Random IV**

| Line | Code | What Happens |
|------|------|-------------|
| 63 | `byte[] iv = new byte[16]` | Creates 16-byte array |
| 64 | `RANDOM.nextBytes(iv)` | Fills with 16 random bytes (Initialization Vector) |

**Step 11d: AES Encrypt the JSON Payload**

| Line | Code | What Happens |
|------|------|-------------|
| 66 | `SecretKeySpec aesSpec = new SecretKeySpec(aesKeyBytes, "AES")` | Creates AES key spec from session key |
| 67 | `Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding")` | Gets AES cipher in CBC mode with PKCS5 padding |
| 68 | `aesCipher.init(Cipher.ENCRYPT_MODE, aesSpec, new IvParameterSpec(iv))` | Initializes cipher with key + IV |
| 69 | `byte[] encrypted = aesCipher.doFinal(plainJson.getBytes("UTF-8"))` | **Encrypts 18-field JSON string** -> encrypted bytes |

**Step 11e: RSA Encrypt the AES Key**

| Line | Code | What Happens |
|------|------|-------------|
| 71 | `Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding")` | Gets RSA cipher |
| 72 | `rsaCipher.init(Cipher.ENCRYPT_MODE, publicKey)` | Initializes with ICICI public key |
| 73 | `byte[] encryptedKey = rsaCipher.doFinal(aesKeyBytes)` | **Encrypts AES session key with RSA** -> 256 bytes |

**Step 11f: Build Encrypted JSON Envelope**

| Line | Code | What Happens |
|------|------|-------------|
| 75 | `ObjectNode node = mapper.createObjectNode()` | Creates JSON object |
| 76 | `node.put("requestId", "")` | Sets requestId = "" |
| 77 | `node.put("service", "")` | Sets service = "" |
| 78 | `node.put("encryptedKey", Base64.getEncoder().encodeToString(encryptedKey))` | Base64 encodes RSA-encrypted AES key |
| 79 | `node.put("oaepHashingAlgorithm", "NONE")` | Sets hashing algorithm = NONE |
| 80 | `node.put("iv", Base64.getEncoder().encodeToString(iv))` | Base64 encodes IV |
| 81 | `node.put("encryptedData", Base64.getEncoder().encodeToString(encrypted))` | Base64 encodes AES-encrypted payload |
| 82 | `node.put("clientInfo", "")` | Sets clientInfo = "" |
| 83 | `node.put("optionalParam", "")` | Sets optionalParam = "" |
| 85 | `String result = mapper.writeValueAsString(node)` | Converts to JSON string |
| 87 | `return result` | Returns encrypted envelope JSON |

**Output (encrypted request):**
```json
{
  "requestId": "",
  "service": "",
  "encryptedKey": "VKEABTqBL2EOrUn4...",
  "oaepHashingAlgorithm": "NONE",
  "iv": "BEVoiQlsk/mPVzLZdfb6lw==",
  "encryptedData": "7gIv2/9KWQPjXwXe...",
  "clientInfo": "",
  "optionalParam": ""
}
```

---

### PHASE 12: Service Continues - Send to DEH

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 166 | `log.info("[UPGRADE ATM DEBIT CARD SERVICE] Request encrypted successfully")` | Logs success |
| 168 | `String dehUrl = upgradeProps.getDehBaseUrl() + upgradeProps.getDehUpgradeRequestPath()` | Builds URL: `"https://mwpuat.icicibankltd.com"` + `"/v1/servicerequest/banks/users/corpservicerequests/corpcustomdebitcards/upgraderequest"` = full DEH URL |
| 169 | `log.info("[UPGRADE ATM DEBIT CARD SERVICE] DEH URL: {}", dehUrl)` | Logs: full DEH URL |
| 171 | `String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization, upgradeProps.getPrivKeyResponse(), upgradeRestTemplate)` | **Calls DEH communication method** |

---

### PHASE 13: callDehEncrypted() - HTTP Call to DEH

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 191 | `private String callDehEncrypted(String encryptedBody, String dehUrl, String apikey, String auth, String privKey, RestTemplate rt)` | Method called |
| 193 | `log.info("[CALL DEH] Starting DEH communication, URL: {}", dehUrl)` | Logs DEH URL |

**Step 13a: Build HTTP Headers**

| Line | Code | What Happens |
|------|------|-------------|
| 195 | `HttpHeaders headers = new HttpHeaders()` | Creates headers object |
| 196 | `headers.setContentType(MediaType.TEXT_PLAIN)` | Sets `Content-Type: text/plain` (encrypted body is not JSON) |
| 197 | `if (apikey != null && !apikey.trim().isEmpty())` | Checks if apikey exists -> **TRUE** |
| 198 | `headers.set("apikey", apikey)` | Sets `apikey: 11d9fSFdkAzx...` header |
| 200 | `headers.set("Authorization", auth)` | Sets `Authorization: Bearer eyJ...` header |

**Step 13b: Send POST to DEH**

| Line | Code | What Happens |
|------|------|-------------|
| 202 | `HttpEntity<String> entity = new HttpEntity<>(encryptedBody, headers)` | Wraps encrypted body + headers |
| 204 | `long startTime = System.currentTimeMillis()` | Records start time |
| 205 | `ResponseEntity<String> dehResponse = rt.postForEntity(dehUrl, entity, String.class)` | **HTTP POST to DEH** using `upgradeAtmDebitCardRestTemplate` (10s connect timeout, 30s read timeout) |
| 206 | `long elapsedMs = System.currentTimeMillis() - startTime` | Calculates response time |
| 208 | `log.info("[CALL DEH] DEH responded - Status: {}, Time: {} ms", dehResponse.getStatusCode(), elapsedMs)` | Logs: `"DEH responded - Status: 200, Time: 680 ms"` |

**Step 13c: Validate DEH Response**

| Line | Code | What Happens |
|------|------|-------------|
| 210 | `String dehBody = dehResponse.getBody()` | Gets encrypted response body |
| 211 | `if (dehBody == null \|\| dehBody.trim().isEmpty())` | Checks for empty response -> NOT empty |
| 213 | `throw new RuntimeException("Empty response from DEH")` | Skipped (response has data) |

**Step 13d: Decrypt Response**

| Line | Code | What Happens |
|------|------|-------------|
| 216 | `String decryptedJson = CryptoUtil.decryptPayload(dehBody, privKey)` | **Calls decryption** (see Phase 14) |
| 217 | `log.info("[CALL DEH] Decryption completed, size: {} chars", decryptedJson.length())` | Logs decrypted size |
| 219 | `return decryptedJson` | Returns plain JSON string |

---

### PHASE 14: CryptoUtil.decryptPayload() - Decrypt Response

**File:** `util/CryptoUtil.java`

| Line | Code | What Happens |
|------|------|-------------|
| 95 | `public static String decryptPayload(String responseJson, String privKeyBase64)` | Called with DEH encrypted response + RSA private key |
| 96 | `log.info("[CRYPTO DECRYPT] Starting payload decryption, size: {} chars", responseJson.length())` | Logs encrypted size |

**Step 14a: Load RSA Private Key**

| Line | Code | What Happens |
|------|------|-------------|
| 98 | `PrivateKey privateKey = loadPrivateKeyFromBase64(privKeyBase64)` | Calls helper |
| 39 | `log.info("[CRYPTO] Loading RSA private key...")` | Logs |
| 40 | `byte[] keyBytes = Base64.getDecoder().decode(base64Key)` | Decodes Base64 private key |
| 41 | `PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes)` | Creates PKCS8 key spec |
| 42 | `PrivateKey privateKey = KeyFactory.getInstance("RSA").generatePrivate(spec)` | Generates RSA PrivateKey object |
| 44 | `return privateKey` | Returns private key |

**Step 14b: Parse Encrypted Response JSON**

| Line | Code | What Happens |
|------|------|-------------|
| 100 | `ObjectNode node = (ObjectNode) mapper.readTree(responseJson)` | Parses encrypted JSON from DEH |
| 101 | `String encryptedKeyB64 = node.get("encryptedKey").asText()` | Extracts `"encryptedKey"` field |
| 102 | `String encryptedDataB64 = node.get("encryptedData").asText()` | Extracts `"encryptedData"` field |

**Step 14c: RSA Decrypt the AES Key**

| Line | Code | What Happens |
|------|------|-------------|
| 104 | `Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding")` | Gets RSA cipher |
| 105 | `rsaCipher.init(Cipher.DECRYPT_MODE, privateKey)` | Initializes with private key |
| 106 | `byte[] aesKeyBytes = rsaCipher.doFinal(Base64.getDecoder().decode(encryptedKeyB64))` | **Decrypts AES session key**: Base64 decode -> RSA decrypt -> 16-byte AES key |

**Step 14d: Extract IV and Ciphertext from encryptedData**

| Line | Code | What Happens |
|------|------|-------------|
| 108 | `byte[] combined = Base64.getDecoder().decode(encryptedDataB64)` | Base64 decodes encryptedData into byte array |
| 109 | `byte[] iv = Arrays.copyOfRange(combined, 0, 16)` | **First 16 bytes = IV** (Initialization Vector) |
| 110 | `byte[] ciphertext = Arrays.copyOfRange(combined, 16, combined.length)` | **Remaining bytes = encrypted payload** |

**Step 14e: AES Decrypt the Payload**

| Line | Code | What Happens |
|------|------|-------------|
| 112 | `SecretKeySpec aesSpec = new SecretKeySpec(aesKeyBytes, "AES")` | Creates AES key spec from decrypted session key |
| 113 | `Cipher aesCipher = Cipher.getInstance("AES/CBC/PKCS5Padding")` | Gets AES cipher in CBC mode |
| 114 | `aesCipher.init(Cipher.DECRYPT_MODE, aesSpec, new IvParameterSpec(iv))` | Initializes with AES key + IV |
| 115 | `byte[] plainBytes = aesCipher.doFinal(ciphertext)` | **Decrypts ciphertext** -> plain JSON bytes |
| 117 | `String result = new String(plainBytes, "UTF-8")` | Converts bytes to String |
| 118 | `log.info("[CRYPTO DECRYPT] Payload decryption completed, size: {} chars", result.length())` | Logs decrypted size |
| 119 | `return result` | Returns plain JSON string |

**Decrypted Output (Communication Address scenario):**
```json
{
  "requestRefNo": "SR507215",
  "resCode": "000",
  "userField37": "8054908448",
  "userField38": "juhi@gmail.com",
  "dummyField3": "BBAPJ8519F",
  "minorAct": "abcc",
  "typeOfAddress": "Communication Address",
  "classification1": "iBOX",
  "classification2": "iBOX",
  "mandUserField3": "iBOX"
}
```

**Decrypted Output (iBOX scenario):**
```json
{
  "requestRefNo": "SR507215",
  "resCode": "000",
  "userField37": "8054908448",
  "userField38": "juhi@gmail.com",
  "dummyField3": "BBAPJ8519F",
  "minorAct": "abcc",
  "typeOfAddress": "iBOX",
  "iboxCity": "HYDERABAD",
  "iboxState": "TELANGANA",
  "iboxTerminal": "TELANGANA",
  "iboxTerminalAddress": "ICICI Bank Ltd, G-10 & 11, Amrutha Sai Residency...",
  "classification1": "iBOX",
  "classification2": "iBOX",
  "mandUserField3": "iBOX"
}
```

---

### PHASE 15: Service - Deserialize Response

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 173 | `UpgradeAtmDebitCardResponse response = mapper.readValue(decryptedJson, UpgradeAtmDebitCardResponse.class)` | **Jackson deserializes JSON into Java object** |

**File:** `model/UpgradeAtmDebitCardResponse.java` (setters called by Jackson)

**Core response fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 38 | `setRequestRefNo("SR507215")` | `this.requestRefNo = "SR507215"` |
| 46 | `setResCode("000")` | `this.resCode = "000"` |
| 54 | `setRespMessage(null)` | `this.respMessage = null` (not present in response JSON, stays null) |

**User info fields (mapped from request data):**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 62 | `setUserField37("8054908448")` | `this.userField37 = "8054908448"` (mobile number) |
| 70 | `setUserField38("juhi@gmail.com")` | `this.userField38 = "juhi@gmail.com"` (email id) |
| 78 | `setDummyField3("BBAPJ8519F")` | `this.dummyField3 = "BBAPJ8519F"` (PAN card) |

**Address and classification fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 86 | `setMinorAct("abcc")` | `this.minorAct = "abcc"` |
| 94 | `setTypeOfAddress("Communication Address")` | `this.typeOfAddress = "Communication Address"` |
| 102 | `setClassification1("iBOX")` | `this.classification1 = "iBOX"` |
| 110 | `setClassification2("iBOX")` | `this.classification2 = "iBOX"` |
| 118 | `setMandUserField3("iBOX")` | `this.mandUserField3 = "iBOX"` |

**Conditional iBOX fields (Communication Address scenario - NOT present, remain null):**

| Line | Field | Value |
|------|-------|-------|
| 28 | `iboxCity` | `null` (not in response) |
| 29 | `iboxState` | `null` (not in response) |
| 30 | `iboxTerminal` | `null` (not in response) |
| 31 | `iboxTerminalAddress` | `null` (not in response) |

**Conditional iBOX fields (iBOX scenario - present, setters called):**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 126 | `setIboxCity("HYDERABAD")` | `this.iboxCity = "HYDERABAD"` |
| 134 | `setIboxState("TELANGANA")` | `this.iboxState = "TELANGANA"` |
| 142 | `setIboxTerminal("TELANGANA")` | `this.iboxTerminal = "TELANGANA"` |
| 150 | `setIboxTerminalAddress("ICICI Bank Ltd, G-10 & 11...")` | `this.iboxTerminalAddress = "ICICI Bank Ltd, G-10 & 11..."` |

**Back to Service:**

| Line | Code | What Happens |
|------|------|-------------|
| 174 | `log.info("[UPGRADE ATM DEBIT CARD SERVICE] Response deserialized successfully")` | Logs success |
| 175 | `return response` | Returns `UpgradeAtmDebitCardResponse` object to controller |

---

### PHASE 16: Controller - Return JSON to UI

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 100-101 | `UpgradeAtmDebitCardResponse response = cardLimitService.upgradeAtmDebitCard(...)` | Receives response object |
| 103 | `LOGGER.info("[UPGRADE ATM DEBIT CARD] Response received successfully")` | Logs success |
| 104 | `return ResponseEntity.ok(response)` | Returns **HTTP 200** with response object |

**Spring Framework** serializes `UpgradeAtmDebitCardResponse` to JSON (because `produces = APPLICATION_JSON_VALUE`) using Jackson `ObjectMapper`:
- Calls all getters on the response object
- `spring.jackson.default-property-inclusion=non_null` excludes null fields (`respMessage`, and iBOX fields in Communication Address scenario)

---

### PHASE 17: Response Sent to UI

**HTTP Response (Communication Address scenario):**

```
HTTP/1.1 200 OK
Content-Type: application/json
logId: c3a5b7d9-0e2f-4a6b-8c1d-3e5f7a9b0c2d

{
  "requestRefNo": "SR507215",
  "resCode": "000",
  "userField37": "8054908448",
  "userField38": "juhi@gmail.com",
  "dummyField3": "BBAPJ8519F",
  "minorAct": "abcc",
  "typeOfAddress": "Communication Address",
  "classification1": "iBOX",
  "classification2": "iBOX",
  "mandUserField3": "iBOX"
}
```

**HTTP Response (iBOX scenario):**

```
HTTP/1.1 200 OK
Content-Type: application/json
logId: c3a5b7d9-0e2f-4a6b-8c1d-3e5f7a9b0c2d

{
  "requestRefNo": "SR507215",
  "resCode": "000",
  "userField37": "8054908448",
  "userField38": "juhi@gmail.com",
  "dummyField3": "BBAPJ8519F",
  "minorAct": "abcc",
  "typeOfAddress": "iBOX",
  "classification1": "iBOX",
  "classification2": "iBOX",
  "mandUserField3": "iBOX",
  "iboxCity": "HYDERABAD",
  "iboxState": "TELANGANA",
  "iboxTerminal": "TELANGANA",
  "iboxTerminalAddress": "ICICI Bank Ltd, G-10 & 11, Amrutha Sai Residency..."
}
```

---

## Complete Execution Summary

| Phase | File | Method/Action | Line(s) |
|-------|------|--------------|---------|
| 1 | HTTP Request | UI sends POST JSON (18 fields for Comm Addr / 19 fields for iBOX) | - |
| 2 | UniqueIdFilter.java | Generate logId, store in MDC | 23-38 |
| 3 | RequestLoggingFilter.java | Cache body, log sanitized | 22-39 |
| 3a | CustomHttpServletRequestWrapper.java | Read & cache request body | 19-28 |
| 4 | CardLimitSecurityFilter.java | shouldNotFilter() returns true, **SKIPPED** | 32-35 |
| 5 | SecurityConfig.java | CORS pass, CSRF disabled, permitAll | 19-25 |
| 6 | UpgradeAtmDebitCardRequest.java | Jackson deserializes JSON (18 setters for Comm Addr) | setters |
| 6a | UpgradeAtmDebitCardRequest.java | `@JsonProperty("CardTypeRadio")` maps uppercase field | 38 |
| 6b | UpgradeAtmDebitCardRequest.java | @NotBlank validation (15 mandatory fields) | 13,16,19,22,25,28,31,34,37,41,44,47,50,53,57 |
| 7 | BankAccountCustomerServiceController.java | upgradeAtmDebitCard() entry | 86-91 |
| 8 | BankAccountCustomerServiceController.java | validateSessionAndGetToken() | 123-145 |
| 8a | RedisServiceProxy.java | Feign call to rib-redis-live (if UAT) | 16-17 |
| 8b | BankAccountCustomerServiceController.java | Cookie extraction & session match | 147-158 |
| 9 | CardLimitService.java | upgradeAtmDebitCard() - serialize to JSON (null fields excluded) | 159-163 |
| 10 | CryptoUtil.java | encryptPayload() - load RSA public key | 55-58, 29-35 |
| 11 | CryptoUtil.java | encryptPayload() - generate AES key + IV | 60-64, 47-52 |
| 12 | CryptoUtil.java | encryptPayload() - AES encrypt payload | 66-69 |
| 13 | CryptoUtil.java | encryptPayload() - RSA encrypt AES key | 71-73 |
| 14 | CryptoUtil.java | encryptPayload() - build JSON envelope | 75-87 |
| 15 | CardLimitService.java | callDehEncrypted() - build headers (text/plain + apikey + auth) | 195-200 |
| 16 | CardLimitService.java | callDehEncrypted() - POST to DEH via upgradeAtmDebitCardRestTemplate | 202-208 |
| 17 | CardLimitService.java | callDehEncrypted() - validate response not empty | 210-214 |
| 18 | CryptoUtil.java | decryptPayload() - load RSA private key | 95-98, 38-44 |
| 19 | CryptoUtil.java | decryptPayload() - parse encrypted JSON | 100-102 |
| 20 | CryptoUtil.java | decryptPayload() - RSA decrypt AES key | 104-106 |
| 21 | CryptoUtil.java | decryptPayload() - extract IV + ciphertext | 108-110 |
| 22 | CryptoUtil.java | decryptPayload() - AES decrypt payload | 112-119 |
| 23 | CardLimitService.java | Deserialize JSON to UpgradeAtmDebitCardResponse | 173 |
| 23a | UpgradeAtmDebitCardResponse.java | Jackson calls setters (10 fields Comm Addr / 14 fields iBOX) | setters |
| 24 | BankAccountCustomerServiceController.java | ResponseEntity.ok(response) | 104 |
| 25 | Spring Framework | Serialize response to JSON (null fields excluded), send HTTP 200 | - |

---

## Key Differences from Fetch and Update APIs

| Aspect | Fetch | Update | Upgrade |
|--------|-------|--------|---------|
| **Controller method** | `getDebitCardLimits()` (line 42) | `updateDebitCardLimits()` (line 64) | `upgradeAtmDebitCard()` (line 87) |
| **Request mandatory fields** | 4 | 6 | 15 |
| **Request optional/conditional fields** | 0 | 16 | 8 (conditional on typeOfAddress) |
| **Total request fields** | 4 | 22 | 23 |
| **Has @JsonProperty** | No | No | Yes (`CardTypeRadio` at line 38) |
| **Service method** | `getDebitCardLimits()` (line 115) | `updateDebitCardLimits()` (line 137) | `upgradeAtmDebitCard()` (line 159) |
| **Properties class** | `FetchDebitCardLimitProperties` | `UpdateDebitCardLimitProperties` | `UpgradeAtmDebitCardProperties` |
| **RestTemplate bean** | `fetchDebitCardLimitRestTemplate` | `updateDebitCardLimitRestTemplate` | `upgradeAtmDebitCardRestTemplate` |
| **DEH path property** | `dehGetLimitsPath` | `dehUpdateLimitsPath` | `dehUpgradeRequestPath` |
| **DEH endpoint** | `.../cardDetails/getLimits` | `.../cardUpdateDetails/updateLimits` | `.../corpcustomdebitcards/upgraderequest` |
| **Response nested objects** | No | Yes (RequestId, RequestStatus) | No |
| **Response conditional fields** | No | No | Yes (iBOX fields based on typeOfAddress) |
| **Response total fields** | 22 | 15 (+ 2 nested) | 15 (10 or 14 based on scenario) |
| **Null exclusion matters** | Minimal | Minimal | Critical (iBOX vs Comm Addr response) |
| **Request scenarios** | 1 | 1 | 4 (2 card types x 2 address types) |
