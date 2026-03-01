# Update Debit Card Limits - Line by Line Code Flow

## API Details

| Property | Value |
|----------|-------|
| **Method** | POST |
| **URL** | `/customerservice/bankaccounts/updateDebitCardLimits` |
| **Consumes** | application/json |
| **Produces** | application/json |
| **DEH Endpoint** | `{dehBaseUrl}/v1/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits` |

---

## Files Involved (Execution Order)

| # | File | Class | Role |
|---|------|-------|------|
| 1 | `config/UniqueIdFilter.java` | UniqueIdFilter | Assigns logId to request |
| 2 | `config/RequestLoggingFilter.java` | RequestLoggingFilter | Caches & logs request body |
| 3 | `config/CustomHttpServletRequestWrapper.java` | CustomHttpServletRequestWrapper | Wraps request for body re-read |
| 4 | `config/CardLimitSecurityFilter.java` | CardLimitSecurityFilter | Skipped (URI does not match) |
| 5 | `config/SecurityConfig.java` | SecurityConfig | CORS + permitAll |
| 6 | `model/UpdateDebitCardLimitRequest.java` | UpdateDebitCardLimitRequest | Request DTO (6 @NotBlank + 16 optional) |
| 7 | `exception/RestExceptionHandler.java` | RestExceptionHandler | Handles validation errors (if any) |
| 8 | `controller/BankAccountCustomerServiceController.java` | BankAccountCustomerServiceController | REST endpoint |
| 9 | `service/RedisServiceProxy.java` | RedisServiceProxy | Feign client for session |
| 10 | `model/OAuthSession.java` | OAuthSession | Session token model |
| 11 | `service/CardLimitService.java` | CardLimitService | Business logic |
| 12 | `config/UpdateDebitCardLimitProperties.java` | UpdateDebitCardLimitProperties | DEH URL, keys config |
| 13 | `util/CryptoUtil.java` | CryptoUtil | Encrypt request / Decrypt response |
| 14 | `config/CardLimitRestTemplateConfig.java` | CardLimitRestTemplateConfig | RestTemplate bean |
| 15 | `model/UpdateDebitCardLimitResponse.java` | UpdateDebitCardLimitResponse | Response DTO |
| 16 | `model/RequestId.java` | RequestId | Nested response object |
| 17 | `model/RequestStatus.java` | RequestStatus | Nested response object |

---

## Line by Line Execution

### PHASE 1: Request Enters Application

UI Application sends:

```
POST http://localhost:8081/customerservice/bankaccounts/updateDebitCardLimits
Content-Type: application/json
apikey: 11d9fSFdkAzxfgQTCrQGOU6Fym7gp6Cwbt08tIIHATw2wjk
Cookie: VirtualUserSession=abc123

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

---

### PHASE 2: UniqueIdFilter (Request Correlation)

**File:** `config/UniqueIdFilter.java`

| Line | Code | What Happens |
|------|------|-------------|
| 23 | `doFilterInternal(request, response, chain)` | Filter triggered for every request |
| 27 | `final String token = extractToken(request)` | Calls extractToken() |
| 43 | `String token = request.getHeader(requestHeader)` | Reads `logId` header from request |
| 45-47 | `if (token == null)` `token = UUID.randomUUID().toString()` | No logId header found, generates UUID e.g. `"d2e4f6a8-1b3c-5d7e-9f0a-2b4c6d8e0f1a"` |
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
| 31 | `String body = new String(wrappedRequest.getCachedBody(), StandardCharsets.UTF_8)` | Converts cached body to String (the full 22-field JSON) |
| 35 | `String sanitizedBody = sanitizeForLogs(body)` | Sanitizes: truncates at 500 chars, escapes `\n`, `\r`, `\t`, `\\`, replaces non-printable chars |
| 36 | `LOGGER.debug("Sanitized Request Body: {}", sanitizedBody)` | Logs sanitized body at DEBUG level (body is ~500 chars so may truncate with `...`) |
| 39 | `chain.doFilter(wrappedRequest, response)` | Passes **wrapped** request (with cached body) to next filter |

---

### PHASE 4: CardLimitSecurityFilter (Skipped)

**File:** `config/CardLimitSecurityFilter.java`

| Line | Code | What Happens |
|------|------|-------------|
| 32 | `shouldNotFilter(HttpServletRequest request)` | Called by Spring to decide if filter applies |
| 33 | `String uri = request.getRequestURI()` | URI = `/customerservice/bankaccounts/updateDebitCardLimits` |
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

**Spring Framework** reads the request body using `@RequestBody` and deserializes JSON into `UpdateDebitCardLimitRequest`.

**File:** `model/UpdateDebitCardLimitRequest.java`

**6 Mandatory fields (Jackson calls setters):**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 62 | `setUserId("SRIRET")` | `this.userId = "SRIRET"` |
| 70 | `setBankId("DBS")` | `this.bankId = "DBS"` |
| 78 | `setAccountNumber("123456789")` | `this.accountNumber = "123456789"` |
| 86 | `setDebitCardNumber("4143676255007137")` | `this.debitCardNumber = "4143676255007137"` |
| 94 | `setLimitChange("Temporary")` | `this.limitChange = "Temporary"` |
| 102 | `setTypeOflimit("Both")` | `this.typeOflimit = "Both"` |

**4 Optional Domestic Limit fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 110 | `setLimitForCW("75000")` | `this.limitForCW = "75000"` |
| 118 | `setLimitForRT("50000")` | `this.limitForRT = "50000"` |
| 126 | `setLimitForET("50000")` | `this.limitForET = "50000"` |
| 134 | `setLimitForCP("15000")` | `this.limitForCP = "15000"` |

**4 Optional International Limit fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 142 | `setIlimitForCW("20000")` | `this.ilimitForCW = "20000"` |
| 150 | `setIlimitForRT("3000")` | `this.ilimitForRT = "3000"` |
| 158 | `setIlimitForET("50000")` | `this.ilimitForET = "50000"` |
| 166 | `setIlimitForCP("40000")` | `this.ilimitForCP = "40000"` |

**4 Optional Domestic Flag fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 174 | `setAtmDomesticFlag("Y")` | `this.atmDomesticFlag = "Y"` |
| 182 | `setPosDomesticFlag("Y")` | `this.posDomesticFlag = "Y"` |
| 190 | `setEcomDomesticFlag("Y")` | `this.ecomDomesticFlag = "Y"` |
| 198 | `setNfcDomesticFlag("Y")` | `this.nfcDomesticFlag = "Y"` |

**4 Optional International Flag fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 206 | `setAtmInternationalFlag("Y")` | `this.atmInternationalFlag = "Y"` |
| 214 | `setPosInternationalFlag("Y")` | `this.posInternationalFlag = "Y"` |
| 222 | `setEcomInternationalFlag("Y")` | `this.ecomInternationalFlag = "Y"` |
| 230 | `setNfcInternationalFlag("Y")` | `this.nfcInternationalFlag = "Y"` |

**2 Optional Other fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 238 | `setEmailID("shree@infosys.com")` | `this.emailID = "shree@infosys.com"` |
| 246 | `setActivatedForInternationalLimit("Y")` | `this.activatedForInternationalLimit = "Y"` |

**Validation** (`@Valid` on controller parameter triggers Bean Validation):

| Line | Annotation | Field | Check | Result |
|------|-----------|-------|-------|--------|
| 11 | `@NotBlank(message = "userId is mandatory")` | userId | `"SRIRET"` != blank | PASS |
| 14 | `@NotBlank(message = "bankId is mandatory")` | bankId | `"DBS"` != blank | PASS |
| 17 | `@NotBlank(message = "accountNumber is mandatory")` | accountNumber | `"123456789"` != blank | PASS |
| 20 | `@NotBlank(message = "debitCardNumber is mandatory")` | debitCardNumber | `"4143676255007137"` != blank | PASS |
| 23 | `@NotBlank(message = "limitChange is mandatory")` | limitChange | `"Temporary"` != blank | PASS |
| 26 | `@NotBlank(message = "typeOflimit is mandatory")` | typeOflimit | `"Both"` != blank | PASS |

**If any validation fails**, Spring throws `MethodArgumentNotValidException` handled by:

**File:** `exception/RestExceptionHandler.java`

| Line | Code | What Happens |
|------|------|-------------|
| 27 | `handleMethodArgumentNotValid(ex, headers, status, request)` | Catches validation exception |
| 31 | `List<FieldValidationModel> list = new ArrayList<>()` | Creates error list |
| 33-39 | `for (ObjectError error : ex.getBindingResult().getAllErrors())` | Loops through each validation error |
| 34 | `String fieldName = ((FieldError) error).getField()` | Gets field name e.g. `"limitChange"` |
| 35 | `String errorMessage = error.getDefaultMessage()` | Gets message e.g. `"limitChange is mandatory"` |
| 38 | `new FieldValidationModel(errorMessage, code, fieldName, errorDescription)` | Creates error model |
| 42 | `new ResponseEntity<>(list, HttpStatus.BAD_REQUEST)` | Returns **400 Bad Request** with error list |

**In our case: All 6 mandatory fields are valid, so validation passes.**

---

### PHASE 7: Controller - updateDebitCardLimits()

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 63 | `@PostMapping(value = "/updateDebitCardLimits", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)` | Spring maps POST request to this method |
| 64 | `public ResponseEntity<?> updateDebitCardLimits(@RequestBody @Valid UpdateDebitCardLimitRequest updateRequest,` | Method receives deserialized & validated request object (22 fields populated) |
| 65 | `@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)` | Extracts `apikey` header (optional). `httpRequest` for cookie access |
| 68 | `LOGGER.info("[UPDATE DEBIT CARD LIMITS] Plain JSON request received for userId: {}", updateRequest.getUserId())` | Logs: `"Plain JSON request received for userId: SRIRET"` |
| 70 | `String authorization = validateSessionAndGetToken(updateRequest.getUserId(), httpRequest)` | **Calls session validation** (see Phase 8) |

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
| 70 | `String authorization = validateSessionAndGetToken(...)` | `authorization = ""` (local) or `"Bearer eyJ..."` (uat) |
| 71 | `if (authorization == null)` | Not null -> continues |
| 77-78 | `UpdateDebitCardLimitResponse response = cardLimitService.updateDebitCardLimits(updateRequest, apikey, authorization)` | **Calls service layer** (see Phase 10) |

---

### PHASE 10: Service - updateDebitCardLimits()

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 137 | `public UpdateDebitCardLimitResponse updateDebitCardLimits(UpdateDebitCardLimitRequest request, String apikey, String authorization)` | Method called |
| 138 | `log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Processing request for userId: {}", request.getUserId())` | Logs: `"Processing request for userId: SRIRET"` |
| 140 | `String plainJson = mapper.writeValueAsString(request)` | **Serializes Java object to JSON string** (all 22 fields) |
| 141 | `log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Plain JSON size: {} chars", plainJson.length())` | Logs: `"Plain JSON size: 450 chars"` (approx) |
| 143 | `String encryptedRequest = CryptoUtil.encryptPayload(plainJson, updateProps.getPubKeyRequest())` | **Calls encryption** (see Phase 11) |

**Serialized JSON (plainJson):**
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

---

### PHASE 11: CryptoUtil.encryptPayload() - Encrypt Request

**File:** `util/CryptoUtil.java`

| Line | Code | What Happens |
|------|------|-------------|
| 55 | `public static String encryptPayload(String plainJson, String pubKeyBase64)` | Called with plain JSON + RSA public key (Base64) |
| 56 | `log.info("[CRYPTO ENCRYPT] Starting payload encryption, size: {} chars", plainJson.length())` | Logs: `"Starting payload encryption, size: 450 chars"` |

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
| 49-51 | `for (int i = 0; i < 16; i++)` `sb.append(ALPHANUMERIC.charAt(RANDOM.nextInt(...)))` | Generates 16 random alphanumeric chars e.g. `"xK7mP2nQ9rT4wY6v"` |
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
| 69 | `byte[] encrypted = aesCipher.doFinal(plainJson.getBytes("UTF-8"))` | **Encrypts 22-field JSON string** -> encrypted bytes |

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
  "encryptedKey": "DM/Uje7q0v5+QiP3...",
  "oaepHashingAlgorithm": "NONE",
  "iv": "12mN0xnkfP6CWmkX/YaAgw==",
  "encryptedData": "riE5EXvedRHutipI...",
  "clientInfo": "",
  "optionalParam": ""
}
```

---

### PHASE 12: Service Continues - Send to DEH

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 144 | `log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Request encrypted successfully")` | Logs success |
| 146 | `String dehUrl = updateProps.getDehBaseUrl() + updateProps.getDehUpdateLimitsPath()` | Builds URL: `"https://mwpuat.icicibankltd.com"` + `"/v1/servicerequest/banks/users/servicerequests/cardUpdateDetails/updateLimits"` = full DEH URL |
| 147 | `log.info("[UPDATE DEBIT CARD LIMITS SERVICE] DEH URL: {}", dehUrl)` | Logs: full DEH URL |
| 149 | `String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization, updateProps.getPrivKeyResponse(), updateRestTemplate)` | **Calls DEH communication method** |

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
| 205 | `ResponseEntity<String> dehResponse = rt.postForEntity(dehUrl, entity, String.class)` | **HTTP POST to DEH** using `updateDebitCardLimitRestTemplate` (10s connect timeout, 30s read timeout) |
| 206 | `long elapsedMs = System.currentTimeMillis() - startTime` | Calculates response time |
| 208 | `log.info("[CALL DEH] DEH responded - Status: {}, Time: {} ms", dehResponse.getStatusCode(), elapsedMs)` | Logs: `"DEH responded - Status: 200, Time: 520 ms"` |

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

**Decrypted Output:**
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

### PHASE 15: Service - Deserialize Response

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 151 | `UpdateDebitCardLimitResponse response = mapper.readValue(decryptedJson, UpdateDebitCardLimitResponse.class)` | **Jackson deserializes JSON into Java object** |

**File:** `model/UpdateDebitCardLimitResponse.java` (setters called by Jackson)

**Nested object `requestId`:**

Jackson encounters `"requestId": { ... }`, creates `RequestId` object.

**File:** `model/RequestId.java`

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 18 | `setCodeType("AID")` | `this.codeType = "AID"` |
| 26 | `setCmCode("IDD")` | `this.cmCode = "IDD"` |
| 34 | `setCodeDescription("Debit Card limits")` | `this.codeDescription = "Debit Card limits"` |

**File:** `model/UpdateDebitCardLimitResponse.java`

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 38 | `setRequestId(requestIdObj)` | `this.requestId = RequestId{codeType="AID", cmCode="IDD", codeDescription="Debit Card limits"}` |

**Nested object `requestStatus`:**

Jackson encounters `"requestStatus": { ... }`, creates `RequestStatus` object.

**File:** `model/RequestStatus.java`

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 18 | `setCodeType("SQU")` | `this.codeType = "SQU"` |
| 26 | `setCmCode("SUB")` | `this.cmCode = "SUB"` |
| 34 | `setCodeDescription("Submitted to Host")` | `this.codeDescription = "Submitted to Host"` |

**File:** `model/UpdateDebitCardLimitResponse.java`

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 46 | `setRequestStatus(requestStatusObj)` | `this.requestStatus = RequestStatus{codeType="SQU", cmCode="SUB", codeDescription="Submitted to Host"}` |

**Remaining flat fields:**

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 54 | `setAccountNumber("123456789")` | `this.accountNumber = "123456789"` |
| 62 | `setDebitCardNumber("4018066262025300")` | `this.debitCardNumber = "4018066262025300"` |
| 70 | `setEmailID("XXXXX@infy.com")` | `this.emailID = "XXXXX@infy.com"` |
| 78 | `setMobileNumber("XXXXXXXX9898")` | `this.mobileNumber = "XXXXXXXX9898"` |
| 86 | `setAtmlimit("60000")` | `this.atmlimit = "60000"` |
| 94 | `setPoslimit("51000")` | `this.poslimit = "51000"` |
| 102 | `setEcomlimit("35000")` | `this.ecomlimit = "35000"` |
| 110 | `setContDomLimit("15000")` | `this.contDomLimit = "15000"` |
| 118 | `setAtmIntLimit("155000")` | `this.atmIntLimit = "155000"` |
| 126 | `setPosIntLimit("205000")` | `this.posIntLimit = "205000"` |
| 134 | `setEcomIntLimit("5000")` | `this.ecomIntLimit = "5000"` |
| 142 | `setContIntLimit("5000")` | `this.contIntLimit = "5000"` |
| 150 | `setActivatedForInternationalLimit("Y")` | `this.activatedForInternationalLimit = "Y"` |

**Back to Service:**

| Line | Code | What Happens |
|------|------|-------------|
| 152 | `log.info("[UPDATE DEBIT CARD LIMITS SERVICE] Response deserialized successfully")` | Logs success |
| 153 | `return response` | Returns `UpdateDebitCardLimitResponse` object to controller |

---

### PHASE 16: Controller - Return JSON to UI

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 77-78 | `UpdateDebitCardLimitResponse response = cardLimitService.updateDebitCardLimits(...)` | Receives response object |
| 80 | `LOGGER.info("[UPDATE DEBIT CARD LIMITS] Response received successfully")` | Logs success |
| 81 | `return ResponseEntity.ok(response)` | Returns **HTTP 200** with response object |

**Spring Framework** serializes `UpdateDebitCardLimitResponse` to JSON (because `produces = APPLICATION_JSON_VALUE`) using Jackson `ObjectMapper`:
- Calls all getters on the response object
- Nested objects `RequestId` and `RequestStatus` are serialized as nested JSON
- `spring.jackson.default-property-inclusion=non_null` excludes null fields

---

### PHASE 17: Response Sent to UI

**HTTP Response:**

```
HTTP/1.1 200 OK
Content-Type: application/json
logId: d2e4f6a8-1b3c-5d7e-9f0a-2b4c6d8e0f1a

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

## Complete Execution Summary

| Phase | File | Method/Action | Line(s) |
|-------|------|--------------|---------|
| 1 | HTTP Request | UI sends POST JSON (22 fields) | - |
| 2 | UniqueIdFilter.java | Generate logId, store in MDC | 23-38 |
| 3 | RequestLoggingFilter.java | Cache body, log sanitized | 22-39 |
| 3a | CustomHttpServletRequestWrapper.java | Read & cache request body | 19-28 |
| 4 | CardLimitSecurityFilter.java | shouldNotFilter() returns true, **SKIPPED** | 32-35 |
| 5 | SecurityConfig.java | CORS pass, CSRF disabled, permitAll | 19-25 |
| 6 | UpdateDebitCardLimitRequest.java | Jackson deserializes JSON (22 setters called) | setters |
| 6a | UpdateDebitCardLimitRequest.java | @NotBlank validation (6 mandatory fields) | 11,14,17,20,23,26 |
| 7 | BankAccountCustomerServiceController.java | updateDebitCardLimits() entry | 63-68 |
| 8 | BankAccountCustomerServiceController.java | validateSessionAndGetToken() | 123-145 |
| 8a | RedisServiceProxy.java | Feign call to rib-redis-live (if UAT) | 16-17 |
| 8b | BankAccountCustomerServiceController.java | Cookie extraction & session match | 147-158 |
| 9 | CardLimitService.java | updateDebitCardLimits() - serialize 22 fields to JSON | 137-141 |
| 10 | CryptoUtil.java | encryptPayload() - load RSA public key | 55-58, 29-35 |
| 11 | CryptoUtil.java | encryptPayload() - generate AES key + IV | 60-64, 47-52 |
| 12 | CryptoUtil.java | encryptPayload() - AES encrypt payload | 66-69 |
| 13 | CryptoUtil.java | encryptPayload() - RSA encrypt AES key | 71-73 |
| 14 | CryptoUtil.java | encryptPayload() - build JSON envelope | 75-87 |
| 15 | CardLimitService.java | callDehEncrypted() - build headers (text/plain + apikey + auth) | 195-200 |
| 16 | CardLimitService.java | callDehEncrypted() - POST to DEH via updateDebitCardLimitRestTemplate | 202-208 |
| 17 | CardLimitService.java | callDehEncrypted() - validate response not empty | 210-214 |
| 18 | CryptoUtil.java | decryptPayload() - load RSA private key | 95-98, 38-44 |
| 19 | CryptoUtil.java | decryptPayload() - parse encrypted JSON | 100-102 |
| 20 | CryptoUtil.java | decryptPayload() - RSA decrypt AES key | 104-106 |
| 21 | CryptoUtil.java | decryptPayload() - extract IV + ciphertext | 108-110 |
| 22 | CryptoUtil.java | decryptPayload() - AES decrypt payload | 112-119 |
| 23 | CardLimitService.java | Deserialize JSON to UpdateDebitCardLimitResponse | 151 |
| 23a | RequestId.java | Jackson creates nested RequestId (3 setters) | 18,26,34 |
| 23b | RequestStatus.java | Jackson creates nested RequestStatus (3 setters) | 18,26,34 |
| 23c | UpdateDebitCardLimitResponse.java | Jackson calls 15 setters (2 nested + 13 flat) | setters |
| 24 | BankAccountCustomerServiceController.java | ResponseEntity.ok(response) | 81 |
| 25 | Spring Framework | Serialize response to JSON (nested objects included), send HTTP 200 | - |

---

## Key Differences from Fetch API

| Aspect | Fetch Debit Card Limits | Update Debit Card Limits |
|--------|------------------------|--------------------------|
| **Controller method** | `getDebitCardLimits()` (line 42) | `updateDebitCardLimits()` (line 64) |
| **Request fields** | 4 mandatory, 0 optional | 6 mandatory, 16 optional |
| **Request validation** | 4 @NotBlank | 6 @NotBlank |
| **Service method** | `getDebitCardLimits()` (line 115) | `updateDebitCardLimits()` (line 137) |
| **Properties class** | `FetchDebitCardLimitProperties` | `UpdateDebitCardLimitProperties` |
| **RestTemplate bean** | `fetchDebitCardLimitRestTemplate` | `updateDebitCardLimitRestTemplate` |
| **DEH path property** | `dehGetLimitsPath` | `dehUpdateLimitsPath` |
| **DEH endpoint** | `.../cardDetails/getLimits` | `.../cardUpdateDetails/updateLimits` |
| **Response has nested objects** | No | Yes (`requestId`, `requestStatus`) |
| **Response fields** | 22 flat fields | 2 nested objects + 13 flat fields |
| **Response limit field names** | `atmLimit`, `posLimit`, `ecomLimit` | `atmlimit`, `poslimit`, `ecomlimit` (lowercase) |
