package com.icici.spring.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.RequestScope;

import com.icici.spring.model.*;
import com.icici.spring.retcustmod.dto.RetCustModRequest;
import com.icici.spring.retcustmod.dto.RetCustModResponse;
import com.icici.spring.retcustmod.service.IRetCustModService;
import com.icici.spring.service.ICardLimitService;
import com.icici.spring.service.RedisServiceProxy;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RequestScope
@RestController
@RequestMapping("/customerservice/bankaccounts")
public class BankAccountCustomerServiceController {

	public static final Logger LOGGER = LoggerFactory.getLogger(BankAccountCustomerServiceController.class);
	private static final String VIRTUAL_SESSION = "VirtualUserSession";
	private static final String VIRTUAL_SESSION_SECONDARY = "SecondaryVTUserSession";

	@Autowired
	private ICardLimitService cardLimitService;

	@Autowired
	private IRetCustModService retCustModService;

	@Autowired(required = false)
	private RedisServiceProxy proxy;

	@Value("${sessionCheck:true}")
	private boolean sessionCheck;

	// ==================== Fetch Debit Card Limit V2 Endpoint ====================

	@PostMapping(value = "/fetchDebitCardLimits", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDebitCardLimits(@RequestBody @Valid FetchDebitCardLimitRequest fetchRequest,
			@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)
			throws Exception {

		LOGGER.info("[FETCH DEBIT CARD LIMITS] Plain JSON request received for userId: {}", fetchRequest.getUserId());

		String authorization = validateSessionAndGetToken(fetchRequest.getUserId(), httpRequest);
		if (authorization == null) {
			LOGGER.error("[FETCH DEBIT CARD LIMITS] Session Details Not Found In Redis for userId: {}",
					fetchRequest.getUserId());
			return new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}

		FetchDebitCardLimitResponse response = cardLimitService.getDebitCardLimits(fetchRequest, apikey, authorization);

		LOGGER.info("[FETCH DEBIT CARD LIMITS] Response received successfully");
		return ResponseEntity.ok(response);
	}

	// ==================== Update Debit Card Limit V2 Endpoint ====================

	@PostMapping(value = "/updateDebitCardLimits", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateDebitCardLimits(@RequestBody @Valid UpdateDebitCardLimitRequest updateRequest,
			@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)
			throws Exception {

		LOGGER.info("[UPDATE DEBIT CARD LIMITS] Plain JSON request received for userId: {}", updateRequest.getUserId());

		String authorization = validateSessionAndGetToken(updateRequest.getUserId(), httpRequest);
		if (authorization == null) {
			LOGGER.error("[UPDATE DEBIT CARD LIMITS] Session Details Not Found In Redis for userId: {}",
					updateRequest.getUserId());
			return new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}

		UpdateDebitCardLimitResponse response = cardLimitService.updateDebitCardLimits(updateRequest, apikey,
				authorization);

		LOGGER.info("[UPDATE DEBIT CARD LIMITS] Response received successfully");
		return ResponseEntity.ok(response);
	}

	// ==================== Upgrade ATM Debit Card V2 Endpoint ====================

	@PostMapping(value = "/upgradeAtmDebitCard", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> upgradeAtmDebitCard(@RequestBody @Valid UpgradeAtmDebitCardRequest upgradeRequest,
			@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)
			throws Exception {

		LOGGER.info("[UPGRADE ATM DEBIT CARD] Plain JSON request received for userId: {}", upgradeRequest.getUserId());

		String authorization = validateSessionAndGetToken(upgradeRequest.getUserId(), httpRequest);
		if (authorization == null) {
			LOGGER.error("[UPGRADE ATM DEBIT CARD] Session Details Not Found In Redis for userId: {}",
					upgradeRequest.getUserId());
			return new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}

		UpgradeAtmDebitCardResponse response = cardLimitService.upgradeAtmDebitCard(upgradeRequest, apikey,
				authorization);

		LOGGER.info("[UPGRADE ATM DEBIT CARD] Response received successfully");
		return ResponseEntity.ok(response);
	}

	// ==================== Ret Cust Mod Endpoint ====================

	@PostMapping(value = "/retCustMod", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> retCustMod(@RequestBody @Valid RetCustModRequest request,
			@RequestHeader(value = "apikey", required = false) String apikey, HttpServletRequest httpRequest)
			throws Exception {

		LOGGER.info("[RET CUST MOD] Plain JSON request received for userId: {}", request.getUserId());

		String authorization = validateSessionAndGetToken(request.getUserId(), httpRequest);
		if (authorization == null) {
			LOGGER.error("[RET CUST MOD] Session Details Not Found In Redis for userId: {}", request.getUserId());
			return new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}

		RetCustModResponse response = retCustModService.retCustMod(request, apikey, authorization);

		LOGGER.info("[RET CUST MOD] Response received successfully");
		return ResponseEntity.ok(response);
	}

	// ==================== Private Helper Methods ====================

	/**
	 * Validates session and returns access token.
	 *
	 * LOCAL (sessionCheck=false):
	 *   - Skips Redis call entirely, no Feign proxy needed
	 *   - Returns empty token so APIs can be tested without Redis
	 *
	 * UAT / CUG / PROD (sessionCheck=true):
	 *   - Calls rib-redis-live via Feign to get OAuthSession
	 *   - Validates cookie sessionId matches Redis sessionId
	 *   - Returns access_token for DEH calls
	 *
	 * @return access token if valid, null if invalid session
	 */
	private String validateSessionAndGetToken(String userId, HttpServletRequest httpRequest) {
		if (!sessionCheck) {
			LOGGER.info("[SESSION] Session check DISABLED (local mode) - skipping Redis for userId: {}", userId);
			return "";
		}

		if (proxy == null) {
			LOGGER.error("[SESSION] RedisServiceProxy not available - cannot validate session");
			return null;
		}

		OAuthSession oAuthSession = proxy.loadTokenBasedOnId(userId);
		if (oAuthSession == null || oAuthSession.getSessionId() == null) {
			return null;
		}

		String sessionId = retrieveSessionIdFromCookie(httpRequest);
		if (!oAuthSession.getSessionId().equals(sessionId)) {
			return null;
		}

		return oAuthSession.getAccess_token();
	}

	private String retrieveSessionIdFromCookie(HttpServletRequest request) {
		Cookie[] cookies = request.getCookies();
		if (cookies == null)
			return null;

		for (Cookie cookie : cookies) {
			if (VIRTUAL_SESSION.equals(cookie.getName()) || VIRTUAL_SESSION_SECONDARY.equals(cookie.getName())) {
				return cookie.getValue();
			}
		}
		return null;
	}
}
