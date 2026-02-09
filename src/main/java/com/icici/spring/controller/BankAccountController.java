package com.icici.spring.controller;

import java.beans.IntrospectionException;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.RequestScope;

import com.google.gson.Gson;
import com.icici.spring.exception.*;
import com.icici.spring.model.*;
import com.icici.spring.response.MiniStatementFinalResponse;
import com.icici.spring.service.BankAccountDetailService;
import com.icici.spring.service.BankServiceConstant;
import com.icici.spring.service.RedisServiceProxy;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@RequestScope
@RestController
@RequestMapping("/bankaccount")
public class BankAccountController {

	private static final String CONTENT_TYPE = "Content-Type";
	private static final String CONTENT_DISPOSITION = "Content-Disposition";
	public static final Logger LOGGER = LoggerFactory.getLogger(BankAccountController.class);
	private static final String VIRTUAL_SESSION = "VirtualUserSession";
	private static final String VIRTUAL_SESSION_SECONDARY = "SecondaryVTUserSession";

	@Autowired
	private Gson gson;

	@Autowired
	private BankAccountDetailService bankAccountDetailService;

	@Autowired
	private RedisServiceProxy proxy;

	@Value("${isMocked}")
	private boolean isMocked;

	@Value("${icici.rib.apikey}")
	private String Apikey;

	@Value("${sessionCheck}")
	private boolean sessionCheck;

	@RequestMapping(value = "/bankAccountList", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> bankAccountList(@Valid @RequestBody BankAccountListRequest bankAccountListRequest,
			HttpServletRequest request) throws AccountNotFoundException, BankAccountGeneralException,
			BankAccountServerException, BankAccountSocketException {

		LOGGER.info("bankAccountList API called by User : " + bankAccountListRequest.getUserId());

		String sessionId = retrieveSessionIdFromCookie(request);
		ResponseEntity<?> entity;
		String retrieveSessionId = null;
		Boolean isSessionValid;

		OAuthSession oAuthSession = retrieveAccessTokenFromRedisCache(bankAccountListRequest.getUserId());

		if (oAuthSession != null)
			retrieveSessionId = oAuthSession.getSessionId();

		isSessionValid = retrieveSessionId != null && (!sessionCheck || retrieveSessionId.equals(sessionId));

		if (isSessionValid) {
			entity = bankAccountDetailService.getAllBankAccount(bankAccountListRequest, oAuthSession.getAccess_token(),
					Apikey);
		} else {
			LOGGER.error("Session Details Not Found In Redis !");
			entity = new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}

		return entity;
	}

	@RequestMapping(value = "/bankAccountDetail", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> bankAccountDetail(@Valid @RequestBody BankAccountDetailRequest bankAccountDetailRequest,
			HttpServletRequest request) throws AccountNotFoundException, InvalidKeyException, IllegalBlockSizeException,
			BadPaddingException, IOException, IntrospectionException, BankAccountGeneralException,
			BankAccountServerException, BankAccountSocketException {

		LOGGER.info("bankAccountList API called by User : " + bankAccountDetailRequest.getUserId());

		ResponseEntity<?> response;
		String sessionId = retrieveSessionIdFromCookie(request);
		String retrieveSessionId = null;

		OAuthSession oAuthSession = retrieveAccessTokenFromRedisCache(bankAccountDetailRequest.getUserId());

		if (oAuthSession != null)
			retrieveSessionId = oAuthSession.getSessionId();

		boolean isSessionValid = retrieveSessionId != null && (!sessionCheck || retrieveSessionId.equals(sessionId));

		if (isSessionValid) {
			response = bankAccountDetailService.getBankAccountDetail(bankAccountDetailRequest,
					oAuthSession.getAccess_token(), true, Apikey);
		} else {
			LOGGER.error("Session Details Not Found In Redis !");
			response = new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}

		return response;
	}

	@RequestMapping(value = "/miniTransactionDetail", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> miniTransactionDetail(@Valid @RequestBody MiniTransactionRequest miniTransactionRequest,
			HttpServletRequest request, @RequestHeader(required = false) String reportFormat)
			throws AccountNotFoundException, BankAccountGeneralException, BankAccountServerException,
			BankAccountSocketException {

		String sessionId = retrieveSessionIdFromCookie(request);
		String retrieveSessionId = null;
		Boolean isSessionValid;

		OAuthSession oAuthSession = retrieveAccessTokenFromRedisCache(miniTransactionRequest.getUserId());

		if (oAuthSession != null)
			retrieveSessionId = oAuthSession.getSessionId();

		isSessionValid = retrieveSessionId != null && (!sessionCheck || retrieveSessionId.equals(sessionId));

		LOGGER.info("miniTransactionDetail API called by user : " + miniTransactionRequest.getUserId());

		if (reportFormat != null && isSessionValid) {

			PDFModel pdfModel = bankAccountDetailService.getMiniTransactionFormat(miniTransactionRequest,
					oAuthSession.getAccess_token(), reportFormat, Apikey);

			String contentDisposition = pdfModel.getFileName();
			String contentType = pdfModel.getContentType();

			HttpHeaders headers = new HttpHeaders();
			headers.add(CONTENT_DISPOSITION, contentDisposition);
			headers.add(CONTENT_TYPE, contentType);
			headers.add(BankServiceConstant.CHANNEL_CONTEXT, pdfModel.getChannelContext());
			headers.add(BankServiceConstant.CORELEATION_ID, pdfModel.getCorelationId());

			return new ResponseEntity<>(pdfModel, headers, HttpStatus.OK);

		} else if (reportFormat == null && isSessionValid) {

			return bankAccountDetailService.getMiniTransaction(miniTransactionRequest, oAuthSession.getAccess_token(),
					reportFormat, true, Apikey);
		} else {
			LOGGER.error("Session Details Not Found In Redis !");
			return new ResponseEntity<>("Invalid Session", HttpStatus.FORBIDDEN);
		}
	}

	// Methods visible in outline but not shown in screenshots
	private OAuthSession retrieveAccessTokenFromRedisCache(String userId) {
		return ((BankAccountController) proxy).retrieveAccessTokenFromRedisCache(userId);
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