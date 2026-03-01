package com.icici.spring.retcustmod.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.icici.spring.retcustmod.config.RetCustModProperties;
import com.icici.spring.retcustmod.dto.RetCustModRequest;
import com.icici.spring.retcustmod.dto.RetCustModResponse;
import com.icici.spring.util.CryptoUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RetCustModServiceTest {

    @InjectMocks
    private RetCustModService service;

    @Mock
    private RetCustModProperties props;

    @Mock
    private RestTemplate restTemplate;

    private final ObjectMapper mapper = new ObjectMapper();

    private static final String FAKE_PUB_KEY  = "fakePubKey";
    private static final String FAKE_PRIV_KEY = "fakePrivKey";
    private static final String FAKE_DEH_URL  = "https://test.icicibankltd.com/v1/api/FI-INT";
    private static final String ENCRYPTED_PAYLOAD = "mock-encrypted-payload";
    private static final String ENCRYPTED_DEH_RESPONSE = "mock-deh-encrypted-response";
    private static final String DECRYPTED_DEH_RESPONSE =
            "{\"MessageType\":\"1210\",\"ProcCode\":\"FI_RETCUSTMOD\",\"ActCode\":\"000\"}";

    @BeforeEach
    void setUp() {
        lenient().when(props.getPubKeyRequest()).thenReturn(FAKE_PUB_KEY);
        lenient().when(props.getPrivKeyResponse()).thenReturn(FAKE_PRIV_KEY);
        lenient().when(props.getDehBaseUrl()).thenReturn("https://test.icicibankltd.com");
        lenient().when(props.getDehPath()).thenReturn("/v1/api/FI-INT");
        lenient().when(restTemplate.postForEntity(eq(FAKE_DEH_URL), any(), eq(String.class)))
                .thenReturn(ResponseEntity.ok(ENCRYPTED_DEH_RESPONSE));
    }

    // ==================== Email Only ====================

    @Test
    void retCustMod_withEmailOnly_returnsResponse() throws Exception {
        RetCustModRequest request = buildRequest(558228124L, "user@example.com", "Y", null, null);

        try (MockedStatic<CryptoUtil> crypto = Mockito.mockStatic(CryptoUtil.class)) {
            ArgumentCaptor<String> plainJsonCaptor = ArgumentCaptor.forClass(String.class);
            crypto.when(() -> CryptoUtil.encryptPayload(plainJsonCaptor.capture(), eq(FAKE_PUB_KEY)))
                    .thenReturn(ENCRYPTED_PAYLOAD);
            crypto.when(() -> CryptoUtil.decryptPayload(eq(ENCRYPTED_DEH_RESPONSE), eq(FAKE_PRIV_KEY)))
                    .thenReturn(DECRYPTED_DEH_RESPONSE);

            RetCustModResponse response = service.retCustMod(request, "testApiKey", "Bearer token");

            // Assert response fields
            assertNotNull(response);
            assertEquals("1210", response.getMessageType());
            assertEquals("FI_RETCUSTMOD", response.getProcCode());
            assertEquals("000", response.getActCode());

            // Assert DEH JSON structure (email only)
            JsonNode root = mapper.readTree(plainJsonCaptor.getValue());
            JsonNode xml = root.get("XML");
            assertEquals(1200, xml.get("MessageType").asInt());
            assertEquals("FI_RETCUSTMOD", xml.get("ProcCode").asText());

            JsonNode custModData = xml.get("FIXML").get("Body")
                    .get("RetCustModRequest").get("RetCustModRq")
                    .get("RetCustModMainData").get("CustModData");

            assertEquals(558228124L, custModData.get("CustId").asLong());
            JsonNode phoneEmailModData = custModData.get("PhoneEmailModData");
            assertEquals(1, phoneEmailModData.size());
            assertEquals("EMAIL", phoneEmailModData.get(0).get("PhoneOrEmail").asText());
            assertEquals("user@example.com", phoneEmailModData.get(0).get("Email").asText());
            assertEquals("Y", phoneEmailModData.get(0).get("PrefFlag").asText());
            assertEquals("COMMEML", phoneEmailModData.get(0).get("PhoneEmailTypeModData").get("HiddenCustId").asText());
        }
    }

    // ==================== Phone Only ====================

    @Test
    void retCustMod_withPhoneOnly_returnsResponse() throws Exception {
        RetCustModRequest request = buildRequest(558228124L, null, null, 91L, 9619182060L);

        try (MockedStatic<CryptoUtil> crypto = Mockito.mockStatic(CryptoUtil.class)) {
            ArgumentCaptor<String> plainJsonCaptor = ArgumentCaptor.forClass(String.class);
            crypto.when(() -> CryptoUtil.encryptPayload(plainJsonCaptor.capture(), eq(FAKE_PUB_KEY)))
                    .thenReturn(ENCRYPTED_PAYLOAD);
            crypto.when(() -> CryptoUtil.decryptPayload(eq(ENCRYPTED_DEH_RESPONSE), eq(FAKE_PRIV_KEY)))
                    .thenReturn(DECRYPTED_DEH_RESPONSE);

            RetCustModResponse response = service.retCustMod(request, "testApiKey", "Bearer token");

            assertNotNull(response);
            assertEquals("1210", response.getMessageType());

            // Assert phone entry in DEH JSON
            JsonNode custModData = mapper.readTree(plainJsonCaptor.getValue())
                    .get("XML").get("FIXML").get("Body")
                    .get("RetCustModRequest").get("RetCustModRq")
                    .get("RetCustModMainData").get("CustModData");

            JsonNode phoneEmailModData = custModData.get("PhoneEmailModData");
            assertEquals(1, phoneEmailModData.size());
            assertEquals("PHONE", phoneEmailModData.get(0).get("PhoneOrEmail").asText());
            assertEquals(91L, phoneEmailModData.get(0).get("PhoneNumCountryCode").asLong());
            assertEquals(9619182060L, phoneEmailModData.get(0).get("PhoneNumLocalCode").asLong());
            assertEquals("CELLPH", phoneEmailModData.get(0).get("PhoneEmailTypeModData").get("HiddenCustId").asText());
        }
    }

    // ==================== Both Email and Phone ====================

    @Test
    void retCustMod_withEmailAndPhone_buildsTwoEntries() throws Exception {
        RetCustModRequest request = buildRequest(558228124L, "user@example.com", "Y", 91L, 9619182060L);

        try (MockedStatic<CryptoUtil> crypto = Mockito.mockStatic(CryptoUtil.class)) {
            ArgumentCaptor<String> plainJsonCaptor = ArgumentCaptor.forClass(String.class);
            crypto.when(() -> CryptoUtil.encryptPayload(plainJsonCaptor.capture(), eq(FAKE_PUB_KEY)))
                    .thenReturn(ENCRYPTED_PAYLOAD);
            crypto.when(() -> CryptoUtil.decryptPayload(eq(ENCRYPTED_DEH_RESPONSE), eq(FAKE_PRIV_KEY)))
                    .thenReturn(DECRYPTED_DEH_RESPONSE);

            service.retCustMod(request, "testApiKey", "Bearer token");

            JsonNode phoneEmailModData = mapper.readTree(plainJsonCaptor.getValue())
                    .get("XML").get("FIXML").get("Body")
                    .get("RetCustModRequest").get("RetCustModRq")
                    .get("RetCustModMainData").get("CustModData")
                    .get("PhoneEmailModData");

            assertEquals(2, phoneEmailModData.size());
            assertEquals("EMAIL", phoneEmailModData.get(0).get("PhoneOrEmail").asText());
            assertEquals("PHONE", phoneEmailModData.get(1).get("PhoneOrEmail").asText());
        }
    }

    // ==================== Default Country Code ====================

    @Test
    void retCustMod_phoneWithNoCountryCode_defaultsTo91() throws Exception {
        RetCustModRequest request = buildRequest(558228124L, null, null, null, 9619182060L);

        try (MockedStatic<CryptoUtil> crypto = Mockito.mockStatic(CryptoUtil.class)) {
            ArgumentCaptor<String> plainJsonCaptor = ArgumentCaptor.forClass(String.class);
            crypto.when(() -> CryptoUtil.encryptPayload(plainJsonCaptor.capture(), eq(FAKE_PUB_KEY)))
                    .thenReturn(ENCRYPTED_PAYLOAD);
            crypto.when(() -> CryptoUtil.decryptPayload(eq(ENCRYPTED_DEH_RESPONSE), eq(FAKE_PRIV_KEY)))
                    .thenReturn(DECRYPTED_DEH_RESPONSE);

            service.retCustMod(request, "testApiKey", "Bearer token");

            JsonNode phoneEntry = mapper.readTree(plainJsonCaptor.getValue())
                    .get("XML").get("FIXML").get("Body")
                    .get("RetCustModRequest").get("RetCustModRq")
                    .get("RetCustModMainData").get("CustModData")
                    .get("PhoneEmailModData").get(0);

            assertEquals(91L, phoneEntry.get("PhoneNumCountryCode").asLong());
        }
    }

    // ==================== Static Header Fields ====================

    @Test
    void retCustMod_dehJson_hasCorrectStaticHeaderFields() throws Exception {
        RetCustModRequest request = buildRequest(558228124L, "test@test.com", "Y", null, null);

        try (MockedStatic<CryptoUtil> crypto = Mockito.mockStatic(CryptoUtil.class)) {
            ArgumentCaptor<String> plainJsonCaptor = ArgumentCaptor.forClass(String.class);
            crypto.when(() -> CryptoUtil.encryptPayload(plainJsonCaptor.capture(), eq(FAKE_PUB_KEY)))
                    .thenReturn(ENCRYPTED_PAYLOAD);
            crypto.when(() -> CryptoUtil.decryptPayload(eq(ENCRYPTED_DEH_RESPONSE), eq(FAKE_PRIV_KEY)))
                    .thenReturn(DECRYPTED_DEH_RESPONSE);

            service.retCustMod(request, "testApiKey", "Bearer token");

            JsonNode messageKey = mapper.readTree(plainJsonCaptor.getValue())
                    .get("XML").get("FIXML").get("Header")
                    .get("RequestHeader").get("MessageKey");

            assertTrue(messageKey.get("RequestUUID").asText().startsWith("Req_"));
            assertEquals("RetCustMod", messageKey.get("ServiceRequestId").asText());
            assertEquals(10.2, messageKey.get("ServiceRequestVersion").asDouble(), 0.001);
            assertEquals("TAB", messageKey.get("ChannelId").asText());

            JsonNode customData = mapper.readTree(plainJsonCaptor.getValue())
                    .get("XML").get("FIXML").get("Body")
                    .get("RetCustModRequest").get("RetCustMod_CustomData");
            assertEquals("FIXUSR", customData.get("ModifiedBySystemID").asText());
        }
    }

    // ==================== Empty DEH Response ====================

    @Test
    void retCustMod_emptyDehResponse_throwsRuntimeException() {
        when(restTemplate.postForEntity(eq(FAKE_DEH_URL), any(), eq(String.class)))
                .thenReturn(ResponseEntity.ok(""));
        RetCustModRequest request = buildRequest(558228124L, "test@test.com", "Y", null, null);

        try (MockedStatic<CryptoUtil> crypto = Mockito.mockStatic(CryptoUtil.class)) {
            crypto.when(() -> CryptoUtil.encryptPayload(any(), eq(FAKE_PUB_KEY)))
                    .thenReturn(ENCRYPTED_PAYLOAD);

            RuntimeException ex = assertThrows(RuntimeException.class,
                    () -> service.retCustMod(request, "testApiKey", "Bearer token"));
            assertEquals("Empty response from DEH", ex.getMessage());
        }
    }

    // ==================== Helper ====================

    private RetCustModRequest buildRequest(Long custId, String email, String prefFlag,
                                           Long countryCode, Long localCode) {
        RetCustModRequest req = new RetCustModRequest();
        req.setUserId("testUser");
        req.setCustId(custId);
        req.setEmail(email);
        req.setPrefFlag(prefFlag);
        req.setPhoneNumCountryCode(countryCode);
        req.setPhoneNumLocalCode(localCode);
        return req;
    }
}
