# Fetch Debit Card Limits - Line by Line Code Flow

## API Details

| Property | Value |
|----------|-------|
| **Method** | POST |
| **URL** | `/customerservice/bankaccounts/fetchDebitCardLimits` |
| **Consumes** | application/json |
| **Produces** | application/json |
| **DEH Endpoint** | `{dehBaseUrl}/v1/servicerequest/banks/users/servicerequests/cardDetails/getLimits` |

---

## Files Involved (Execution Order)

| # | File | Class | Role |
|---|------|-------|------|
| 1 | `config/UniqueIdFilter.java` | UniqueIdFilter | Assigns logId to request |
| 2 | `config/RequestLoggingFilter.java` | RequestLoggingFilter | Caches & logs request body |
| 3 | `config/CustomHttpServletRequestWrapper.java` | CustomHttpServletRequestWrapper | Wraps request for body re-read |
| 4 | `config/CardLimitSecurityFilter.java` | CardLimitSecurityFilter | Skipped (URI does not match) |
| 5 | `config/SecurityConfig.java` | SecurityConfig | CORS + permitAll |
| 6 | `model/FetchDebitCardLimitRequest.java` | FetchDebitCardLimitRequest | Request DTO + @NotBlank validation |
| 7 | `exception/RestExceptionHandler.java` | RestExceptionHandler | Handles validation errors (if any) |
| 8 | `controller/BankAccountCustomerServiceController.java` | BankAccountCustomerServiceController | REST endpoint |
| 9 | `service/RedisServiceProxy.java` | RedisServiceProxy | Feign client for session |
| 10 | `model/OAuthSession.java` | OAuthSession | Session token model |
| 11 | `service/CardLimitService.java` | CardLimitService | Business logic |
| 12 | `config/FetchDebitCardLimitProperties.java` | FetchDebitCardLimitProperties | DEH URL, keys config |
| 13 | `util/CryptoUtil.java` | CryptoUtil | Encrypt request / Decrypt response |
| 14 | `config/CardLimitRestTemplateConfig.java` | CardLimitRestTemplateConfig | RestTemplate bean |
| 15 | `model/FetchDebitCardLimitResponse.java` | FetchDebitCardLimitResponse | Response DTO |

---

## Line by Line Execution

### PHASE 1: Request Enters Application

UI Application sends:

```
POST http://localhost:8081/customerservice/bankaccounts/fetchDebitCardLimits
Content-Type: application/json
apikey: 11d9fSFdkAzxfgQTCrQGOU6Fym7gp6Cwbt08tIIHATw2wjk
Cookie: VirtualUserSession=abc123

{
  "userId": "SRIRET",
  "bankId": "DBS",
  "accountNumber": "123456789",
  "debitCardNumber": "4018066262025300"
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
| 45-47 | `if (token == null)` `token = UUID.randomUUID().toString()` | No logId header found, generates UUID e.g. `"f47ac10b-58cc-4372-a567-0e02b2c3d479"` |
| 28 | `MDC.put(mdcKey, token)` | Stores UUID in MDC (thread-local) for all log entries |
| 30-32 | `if (response.getHeaders("logId").isEmpty())` `response.addHeader(responseHeader, token)` | Adds `logId` header to HTTP response |
| 35 | `chain.doFilter(request, response)` | Passes request to next filter |
| 38 | `MDC.remove(mdcKey)` | Cleans up MDC after request completes (in finally block) |

---

### PHASE 3: RequestLoggingFilter (Body Caching & Logging)

**File:** `config/RequestLoggingFilter.java`
**Registered via:** `config/FilterConfig.java` line 13 → `registrationBean.setFilter(new RequestLoggingFilter())` for pattern `/*`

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
| 31 | `String body = new String(wrappedRequest.getCachedBody(), StandardCharsets.UTF_8)` | Converts cached body to String: `{"userId":"SRIRET","bankId":"DBS","accountNumber":"123456789","debitCardNumber":"4018066262025300"}` |
| 35 | `String sanitizedBody = sanitizeForLogs(body)` | Sanitizes: truncates at 500 chars, escapes `\n`, `\r`, `\t`, `\\`, replaces non-printable chars |
| 36 | `LOGGER.debug("Sanitized Request Body: {}", sanitizedBody)` | Logs sanitized body at DEBUG level |
| 39 | `chain.doFilter(wrappedRequest, response)` | Passes **wrapped** request (with cached body) to next filter |

---

### PHASE 4: CardLimitSecurityFilter (Skipped)

**File:** `config/CardLimitSecurityFilter.java`

| Line | Code | What Happens |
|------|------|-------------|
| 32 | `shouldNotFilter(HttpServletRequest request)` | Called by Spring to decide if filter applies |
| 33 | `String uri = request.getRequestURI()` | URI = `/customerservice/bankaccounts/fetchDebitCardLimits` |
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

**Spring Framework** reads the request body using `@RequestBody` and deserializes JSON into `FetchDebitCardLimitRequest`.

**File:** `model/FetchDebitCardLimitRequest.java`

| Line | Code | What Happens |
|------|------|-------------|
| 5 | `public class FetchDebitCardLimitRequest` | Spring creates new instance |
| 23 | `public void setUserId(String userId)` | Jackson calls setter: `this.userId = "SRIRET"` |
| 31 | `public void setBankId(String bankId)` | Jackson calls setter: `this.bankId = "DBS"` |
| 39 | `public void setAccountNumber(String accountNumber)` | Jackson calls setter: `this.accountNumber = "123456789"` |
| 47 | `public void setDebitCardNumber(String debitCardNumber)` | Jackson calls setter: `this.debitCardNumber = "4018066262025300"` |

**Validation** (`@Valid` on controller parameter triggers Bean Validation):

| Line | Code | What Happens |
|------|------|-------------|
| 7 | `@NotBlank(message = "userId is mandatory")` | Checks `userId` != null and not blank -> PASS ("SRIRET") |
| 10 | `@NotBlank(message = "bankId is mandatory")` | Checks `bankId` != null and not blank -> PASS ("DBS") |
| 13 | `@NotBlank(message = "accountNumber is mandatory")` | Checks `accountNumber` != null and not blank -> PASS ("123456789") |
| 16 | `@NotBlank(message = "debitCardNumber is mandatory")` | Checks `debitCardNumber` != null and not blank -> PASS ("4018066262025300") |

**If any validation fails**, Spring throws `MethodArgumentNotValidException` handled by:

**File:** `exception/RestExceptionHandler.java`

| Line | Code | What Happens |
|------|------|-------------|
| 27 | `handleMethodArgumentNotValid(ex, headers, status, request)` | Catches validation exception |
| 31 | `List<FieldValidationModel> list = new ArrayList<>()` | Creates error list |
| 33-39 | `for (ObjectError error : ex.getBindingResult().getAllErrors())` | Loops through each validation error |
| 34 | `String fieldName = ((FieldError) error).getField()` | Gets field name e.g. `"userId"` |
| 35 | `String errorMessage = error.getDefaultMessage()` | Gets message e.g. `"userId is mandatory"` |
| 38 | `new FieldValidationModel(errorMessage, code, fieldName, errorDescription)` | Creates error model |
| 42 | `new ResponseEntity<>(list, HttpStatus.BAD_REQUEST)` | Returns **400 Bad Request** with error list |

**In our case: All 4 fields are valid, so validation passes.**

---

### PHASE 7: Controller - getDebitCardLimits()

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 41 | `@PostMapping(value = "/fetchDebitCardLimits", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)` | Spring maps POST request to this method |
| 42 | `public ResponseEntity<?> getDebitCardLimits(@RequestBody @Valid FetchDebitCardLimitRequest fetchRequest,` | Method receives deserialized & validated request object |
| 43 | `@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)` | Extracts `apikey` header (optional). `httpRequest` for cookie access |
| 46 | `LOGGER.info("[FETCH DEBIT CARD LIMITS] Plain JSON request received for userId: {}", fetchRequest.getUserId())` | Logs: `"Plain JSON request received for userId: SRIRET"` |
| 48 | `String authorization = validateSessionAndGetToken(fetchRequest.getUserId(), httpRequest)` | **Calls session validation** (see Phase 8) |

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
| 152-155 | `for (Cookie cookie : cookies)` `if (VIRTUAL_SESSION.equals(cookie.getName()))` `return cookie.getValue()` | Finds cookie named `"VirtualUserSession"` or `"SecondaryVTUserSession"`, returns its value `"abc123"` |

**Back to validateSessionAndGetToken():**

| Line | Code | What Happens |
|------|------|-------------|
| 140 | `if (!oAuthSession.getSessionId().equals(sessionId))` | Compares Redis sessionId `"abc123"` with cookie sessionId `"abc123"` -> **MATCH** |
| 144 | `return oAuthSession.getAccess_token()` | Returns `"Bearer eyJhbGciOi..."` |

---

### PHASE 9: Controller Continues After Session Validation

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 48 | `String authorization = validateSessionAndGetToken(...)` | `authorization = ""` (local) or `"Bearer eyJ..."` (uat) |
| 49 | `if (authorization == null)` | Not null -> continues |
| 55 | `FetchDebitCardLimitResponse response = cardLimitService.getDebitCardLimits(fetchRequest, apikey, authorization)` | **Calls service layer** (see Phase 10) |

---

### PHASE 10: Service - getDebitCardLimits()

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 115 | `public FetchDebitCardLimitResponse getDebitCardLimits(FetchDebitCardLimitRequest request, String apikey, String authorization)` | Method called |
| 116 | `log.info("[FETCH DEBIT CARD LIMITS SERVICE] Processing request for userId: {}", request.getUserId())` | Logs: `"Processing request for userId: SRIRET"` |
| 118 | `String plainJson = mapper.writeValueAsString(request)` | **Serializes Java object to JSON string:** `{"userId":"SRIRET","bankId":"DBS","accountNumber":"123456789","debitCardNumber":"4018066262025300"}` |
| 119 | `log.info("[FETCH DEBIT CARD LIMITS SERVICE] Plain JSON size: {} chars", plainJson.length())` | Logs: `"Plain JSON size: 95 chars"` |
| 121 | `String encryptedRequest = CryptoUtil.encryptPayload(plainJson, fetchProps.getPubKeyRequest())` | **Calls encryption** (see Phase 11) |

---

### PHASE 11: CryptoUtil.encryptPayload() - Encrypt Request

**File:** `util/CryptoUtil.java`

| Line | Code | What Happens |
|------|------|-------------|
| 55 | `public static String encryptPayload(String plainJson, String pubKeyBase64)` | Called with plain JSON + RSA public key (Base64) |
| 56 | `log.info("[CRYPTO ENCRYPT] Starting payload encryption, size: {} chars", plainJson.length())` | Logs: `"Starting payload encryption, size: 95 chars"` |

**Step 11a: Load RSA Public Key**

| Line | Code | What Happens |
|------|------|-------------|
| 58 | `PublicKey publicKey = loadPublicKeyFromBase64(pubKeyBase64)` | Calls helper method |
| 30 | `log.info("[CRYPTO] Loading RSA public key from Base64 ({} chars)", base64Key.length())` | Logs key length |
| 31 | `byte[] keyBytes = Base64.getDecoder().decode(base64Key)` | Decodes Base64 string to bytes |
| 32 | `X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes)` | Creates X509 key spec |
| 33 | `PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(spec)` | Generates RSA PublicKey object |
| 35 | `return publicKey` | Returns 2048-bit RSA public key |

**Step 11b: Generate AES Session Key**

| Line | Code | What Happens |
|------|------|-------------|
| 60 | `String sessionKey = generateRandomSessionKey()` | Calls helper method |
| 48 | `StringBuilder sb = new StringBuilder(16)` | Creates 16-char builder |
| 49-51 | `for (int i = 0; i < 16; i++)` `sb.append(ALPHANUMERIC.charAt(RANDOM.nextInt(...)))` | Generates 16 random alphanumeric chars e.g. `"aB3kL9mN2pQ5rT7x"` |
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
| 69 | `byte[] encrypted = aesCipher.doFinal(plainJson.getBytes("UTF-8"))` | **Encrypts JSON string** -> encrypted bytes |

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
  "encryptedKey": "m+A7ITKMj7pi...",
  "oaepHashingAlgorithm": "NONE",
  "iv": "y9U54IQ0oN/2qbo+Hevatw==",
  "encryptedData": "jUXKxb3waq7LcG...",
  "clientInfo": "",
  "optionalParam": ""
}
```

---

### PHASE 12: Service Continues - Send to DEH

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 122 | `log.info("[FETCH DEBIT CARD LIMITS SERVICE] Request encrypted successfully")` | Logs success |
| 124 | `String dehUrl = fetchProps.getDehBaseUrl() + fetchProps.getDehGetLimitsPath()` | Builds URL: `"https://mwpuat.icicibankltd.com"` + `"/v1/servicerequest/banks/users/servicerequests/cardDetails/getLimits"` = full DEH URL |
| 125 | `log.info("[FETCH DEBIT CARD LIMITS SERVICE] DEH URL: {}", dehUrl)` | Logs: full DEH URL |
| 127 | `String decryptedJson = callDehEncrypted(encryptedRequest, dehUrl, apikey, authorization, fetchProps.getPrivKeyResponse(), fetchRestTemplate)` | **Calls DEH communication method** |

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
| 197 | `if (apikey != null && !apikey.trim().isEmpty())` | Checks if apikey exists |
| 198 | `headers.set("apikey", apikey)` | Sets `apikey: 11d9fSFdkAzx...` header |
| 200 | `headers.set("Authorization", auth)` | Sets `Authorization: Bearer eyJ...` header |

**Step 13b: Send POST to DEH**

| Line | Code | What Happens |
|------|------|-------------|
| 202 | `HttpEntity<String> entity = new HttpEntity<>(encryptedBody, headers)` | Wraps encrypted body + headers |
| 204 | `long startTime = System.currentTimeMillis()` | Records start time |
| 205 | `ResponseEntity<String> dehResponse = rt.postForEntity(dehUrl, entity, String.class)` | **HTTP POST to DEH** using `fetchDebitCardLimitRestTemplate` (10s connect timeout, 30s read timeout) |
| 206 | `long elapsedMs = System.currentTimeMillis() - startTime` | Calculates response time |
| 208 | `log.info("[CALL DEH] DEH responded - Status: {}, Time: {} ms", dehResponse.getStatusCode(), elapsedMs)` | Logs: `"DEH responded - Status: 200, Time: 450 ms"` |

**Step 13c: Validate DEH Response**

| Line | Code | What Happens |
|------|------|-------------|
| 210 | `String dehBody = dehResponse.getBody()` | Gets encrypted response body |
| 211 | `if (dehBody == null \|\| dehBody.trim().isEmpty())` | Checks for empty response |
| 213 | `throw new RuntimeException("Empty response from DEH")` | Throws if empty (not in our case) |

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
| 101 | `String encryptedKeyB64 = node.get("encryptedKey").asText()` | Extracts `"encryptedKey"` field (Base64 RSA-encrypted AES key) |
| 102 | `String encryptedDataB64 = node.get("encryptedData").asText()` | Extracts `"encryptedData"` field (Base64 AES-encrypted payload with IV prepended) |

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

### PHASE 15: Service - Deserialize Response

**File:** `service/CardLimitService.java`

| Line | Code | What Happens |
|------|------|-------------|
| 129 | `FetchDebitCardLimitResponse response = mapper.readValue(decryptedJson, FetchDebitCardLimitResponse.class)` | **Jackson deserializes JSON into Java object** |

**File:** `model/FetchDebitCardLimitResponse.java` (setters called by Jackson)

| Line | Setter Called | Value Set |
|------|-------------|-----------|
| 45 | `setAccountNumber("123456789")` | `accountNumber = "123456789"` |
| 53 | `setDebitCardNumber("4018066262025300")` | `debitCardNumber = "4018066262025300"` |
| 61 | `setEmailID("xxxxx@infy.com")` | `emailID = "xxxxx@infy.com"` |
| 69 | `setMobileNumber("xxxxxxxx9898")` | `mobileNumber = "xxxxxxxx9898"` |
| 77 | `setCardType("EMV SALARY GOLD")` | `cardType = "EMV SALARY GOLD"` |
| 85 | `setAtmLimit("75000")` | `atmLimit = "75000"` |
| 93 | `setPosLimit("500000")` | `posLimit = "500000"` |
| 101 | `setEcomLimit("500000")` | `ecomLimit = "500000"` |
| 109 | `setContDomLimit("0")` | `contDomLimit = "0"` |
| 117 | `setAtmIntLimit("150000")` | `atmIntLimit = "150000"` |
| 125 | `setPosIntLimit("200000")` | `posIntLimit = "200000"` |
| 133 | `seteComIntLimit("0")` | `eComIntLimit = "0"` (uses `@JsonProperty("eComIntLimit")` at line 22) |
| 141 | `setContIntLimit("0")` | `contIntLimit = "0"` |
| 149 | `setActivatedForInternationalLimit("Y")` | `activatedForInternationalLimit = "Y"` |
| 157 | `setAtmDomFlag("Y")` | `atmDomFlag = "Y"` |
| 165 | `setPosDomFlag("Y")` | `posDomFlag = "Y"` |
| 173 | `setEcomDomFlag("Y")` | `ecomDomFlag = "Y"` |
| 181 | `setContDomFlag("Y")` | `contDomFlag = "Y"` |
| 189 | `setAtmIntFlag("Y")` | `atmIntFlag = "Y"` |
| 197 | `setPosIntFlag("Y")` | `posIntFlag = "Y"` |
| 205 | `setEcomIntFlag("Y")` | `ecomIntFlag = "Y"` |
| 213 | `setContIntFlag("Y")` | `contIntFlag = "Y"` |

**Back to Service:**

| Line | Code | What Happens |
|------|------|-------------|
| 130 | `log.info("[FETCH DEBIT CARD LIMITS SERVICE] Response deserialized successfully")` | Logs success |
| 131 | `return response` | Returns `FetchDebitCardLimitResponse` object to controller |

---

### PHASE 16: Controller - Return JSON to UI

**File:** `controller/BankAccountCustomerServiceController.java`

| Line | Code | What Happens |
|------|------|-------------|
| 55 | `FetchDebitCardLimitResponse response = cardLimitService.getDebitCardLimits(...)` | Receives response object |
| 57 | `LOGGER.info("[FETCH DEBIT CARD LIMITS] Response received successfully")` | Logs success |
| 58 | `return ResponseEntity.ok(response)` | Returns **HTTP 200** with response object |

**Spring Framework** serializes `FetchDebitCardLimitResponse` to JSON (because `produces = APPLICATION_JSON_VALUE`) using Jackson `ObjectMapper`:
- Calls all getters on the response object
- `@JsonProperty("eComIntLimit")` ensures field name is `"eComIntLimit"` in JSON
- `spring.jackson.default-property-inclusion=non_null` excludes null fields

---

### PHASE 17: Response Sent to UI

**HTTP Response:**

```
HTTP/1.1 200 OK
Content-Type: application/json
logId: f47ac10b-58cc-4372-a567-0e02b2c3d479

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

## Complete Execution Summary

| Phase | File | Method/Action | Line(s) |
|-------|------|--------------|---------|
| 1 | HTTP Request | UI sends POST JSON | - |
| 2 | UniqueIdFilter.java | Generate logId, store in MDC | 23-38 |
| 3 | RequestLoggingFilter.java | Cache body, log sanitized | 22-39 |
| 3a | CustomHttpServletRequestWrapper.java | Read & cache request body | 19-28 |
| 4 | CardLimitSecurityFilter.java | shouldNotFilter() returns true, **SKIPPED** | 32-35 |
| 5 | SecurityConfig.java | CORS pass, CSRF disabled, permitAll | 19-25 |
| 6 | FetchDebitCardLimitRequest.java | Jackson deserializes JSON to object | setters |
| 6a | FetchDebitCardLimitRequest.java | @NotBlank validation (4 fields) | 7,10,13,16 |
| 7 | BankAccountCustomerServiceController.java | getDebitCardLimits() entry | 41-46 |
| 8 | BankAccountCustomerServiceController.java | validateSessionAndGetToken() | 123-145 |
| 8a | RedisServiceProxy.java | Feign call to rib-redis-live (if UAT) | 16-17 |
| 8b | BankAccountCustomerServiceController.java | Cookie extraction & session match | 147-158 |
| 9 | CardLimitService.java | getDebitCardLimits() - serialize to JSON | 115-119 |
| 10 | CryptoUtil.java | encryptPayload() - load RSA public key | 55-58, 29-35 |
| 11 | CryptoUtil.java | encryptPayload() - generate AES key + IV | 60-64, 47-52 |
| 12 | CryptoUtil.java | encryptPayload() - AES encrypt payload | 66-69 |
| 13 | CryptoUtil.java | encryptPayload() - RSA encrypt AES key | 71-73 |
| 14 | CryptoUtil.java | encryptPayload() - build JSON envelope | 75-87 |
| 15 | CardLimitService.java | callDehEncrypted() - build headers | 195-200 |
| 16 | CardLimitService.java | callDehEncrypted() - POST to DEH | 202-208 |
| 17 | CardLimitService.java | callDehEncrypted() - validate response | 210-214 |
| 18 | CryptoUtil.java | decryptPayload() - load RSA private key | 95-98, 38-44 |
| 19 | CryptoUtil.java | decryptPayload() - parse encrypted JSON | 100-102 |
| 20 | CryptoUtil.java | decryptPayload() - RSA decrypt AES key | 104-106 |
| 21 | CryptoUtil.java | decryptPayload() - extract IV + ciphertext | 108-110 |
| 22 | CryptoUtil.java | decryptPayload() - AES decrypt payload | 112-119 |
| 23 | CardLimitService.java | Deserialize JSON to FetchDebitCardLimitResponse | 129 |
| 23a | FetchDebitCardLimitResponse.java | Jackson calls 22 setters | setters |
| 24 | BankAccountCustomerServiceController.java | ResponseEntity.ok(response) | 58 |
| 25 | Spring Framework | Serialize response to JSON, send HTTP 200 | - |
