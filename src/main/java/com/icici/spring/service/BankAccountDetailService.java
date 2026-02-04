package com.icici.spring.service;

import java.io.InputStream;

import org.slf4j.Logger;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;
import com.icici.spring.model.*;
import com.icici.spring.util.DehApiGatewayEncryptionDecryption;

@Service
public class BankAccountDetailService {

    private String uriPrefix;
    private String miniStatementUrl;
    private String uedtfetchUrl;
    private String updatePrimaryAccountUrl;
    private String fetchPrimaryAccountUrl;

    private DehApiGatewayEncryptionDecryption dehApiGatewayEncryptionDecryption;
    private Gson gson;

    private static final Logger LOGGER = null;

    private RestTemplate template;

    public ResponseEntity<?> getAllBankAccount(
            BankAccountListRequest request,
            String requestHeader,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> getBankAccountDetail(
            BankAccountDetailRequest request,
            String requestHeader,
            boolean isMocked,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> getMiniTransaction(
            MiniTransactionRequest request,
            String requestHeader,
            String responseHeader,
            boolean isMocked,
            String mdckey) {
        return null;
    }

    public PDFModel getMiniTransactionFormat(
            MiniTransactionRequest request,
            String requestHeader,
            String responseHeader,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> getDetailedTransaction(
            DetailedStatementRequest request,
            String requestHeader,
            String responseHeader,
            String mdckey) {
        return null;
    }

    public PDFModel getDetailedTransactionFormat(
            DetailedStatementRequest request,
            String requestHeader,
            String responseHeader,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> getEstatementDetail(
            EstatementRequest request,
            String requestHeader,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> fetchaccounts(
            UEDTFetchRequest request,
            String requestHeader,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> updatePrimaryAccount(
            UpdatePrimaryAccountRequest request,
            String requestHeader,
            String mdckey) {
        return null;
    }

    public ResponseEntity<?> fetchPrimaryAccount(
            UpdatePrimaryAccountRequest request,
            String requestHeader,
            String mdckey) {
        return null;
    }

    public void addHeadersInDEHRequest(
            HeaderData headerData,
            HttpHeaders headers) {
    }

    public InputStream getFileAsIOStream(String fileName) {
        return null;
    }

    public void handleBusinessException(
            String apiName,
            HttpClientErrorException ex,
            String requestHeader,
            String responseHeader,
            String mdckey) {
    }

    public void handleServerException(
            String apiName,
            HttpServerErrorException ex,
            String requestHeader,
            String responseHeader,
            String mdckey) {
    }

    public void handleGeneralException(
            String apiName,
            Exception ex,
            String requestHeader,
            String responseHeader,
            String mdckey) {
    }

    public void handleSocketException(Exception ex) {
    }
}
