package com.icici.spring.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.icici.spring.model.BankAccountDetailRequest;
import com.icici.spring.model.BankAccountListRequest;
import com.icici.spring.model.DetailedStatementRequest;
import com.icici.spring.model.EstatementRequest;
import com.icici.spring.model.MiniTransactionRequest;
import com.icici.spring.model.OAuthSession;
import com.icici.spring.model.UEDTFetchRequest;
import com.icici.spring.model.UpdatePrimaryAccountRequest;
import com.icici.spring.service.BankAccountDetailService;
import com.icici.spring.service.RedisServiceProxy;

import javax.servlet.http.HttpServletRequest;
	
@RestController
public class BankAccountController {

    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CONTENT_DISPOSITION = "Content-Disposition";

    private static final Logger LOGGER = LoggerFactory.getLogger(BankAccountController.class);

    private BankAccountDetailService bankAccountDetailService;
    private RedisServiceProxy proxy;

    private boolean isMocked;
    private String Apikey;
    private boolean sessionCheck;

    public ResponseEntity<?> bankAccountList(
            BankAccountListRequest request,
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public ResponseEntity<?> bankAccountDetail(
            BankAccountDetailRequest request,
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public ResponseEntity<?> miniTransactionDetail(
            MiniTransactionRequest request,
            HttpServletRequest httpServletRequest,
            String accountNo) {
        return null;
    }

    public ResponseEntity<?> detailedStatement(
            DetailedStatementRequest request,
            HttpServletRequest httpServletRequest,
            String accountNo) {
        return null;
    }

    public ResponseEntity<?> estatement(
            EstatementRequest request,
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public ResponseEntity<?> fetchaccounts(
            UEDTFetchRequest request,
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public ResponseEntity<?> updatePrimaryAccount(
            UpdatePrimaryAccountRequest request,
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public ResponseEntity<?> fetchPrimaryAccount(
            UpdatePrimaryAccountRequest request,
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public ResponseEntity<?> sessionValidation(
            HttpServletRequest httpServletRequest) {
        return null;
    }

    public OAuthSession retrieveAccessTokenFromRedisCache(String sessionId) {
        return null;
    }

    public String retrieveSessionIdFromCookie(HttpServletRequest httpServletRequest) {
        return null;
    }
}
