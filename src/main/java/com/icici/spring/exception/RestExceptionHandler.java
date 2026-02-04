package com.icici.spring.exception;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.google.gson.Gson;
import com.icici.spring.exception.model.ErrorResponse;
import com.icici.spring.exception.model.FieldValidationModel;
import com.icici.spring.exception.model.ServerExceptionResponse;
import com.icici.spring.service.BankServiceConstant;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    @ExceptionHandler(AccountNotFoundException.class)
    public final ResponseEntity<ErrorResponse> handleUserNotFoundException(
            AccountNotFoundException e, WebRequest request) {

        String messageResponse = e.getMessage();
        String correlationId = e.getCorelationId();

        ErrorResponse response = new Gson().fromJson(messageResponse, ErrorResponse.class);
        LOGGER.debug("Error response coming from DEH --- " + response);

        HttpHeaders dehHeaders = new HttpHeaders();
        dehHeaders.setContentType(MediaType.APPLICATION_JSON);
        dehHeaders.add("ChannelContext", messageResponse);
        dehHeaders.add(BankServiceConstant.CORRELATION_ID, correlationId);

        LOGGER.debug("Message Response ----- " + messageResponse);
        LOGGER.debug("Correlation Response ----- " + correlationId);

        return new ResponseEntity<>(response, dehHeaders, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BankAccountServerException.class)
    public final ResponseEntity<ServerExceptionResponse> handleServerException(
            BankAccountServerException e, WebRequest request) {

        String correlationId = e.getCorelationId();
        ServerExceptionResponse response =
                new ServerExceptionResponse(e.getMessage(), e.getLocalizedMessage(), e.getStatusCode());

        HttpHeaders dehHeaders = new HttpHeaders();
        dehHeaders.setContentType(MediaType.APPLICATION_JSON);
        dehHeaders.add(BankServiceConstant.CORRELATION_ID, correlationId);

        if (e.getStatusCode() == 503) {
            response.setCause("Server currently unable to handle the request due to a temporary overloading or maintenance");
            return new ResponseEntity<>(response, dehHeaders, HttpStatus.SERVICE_UNAVAILABLE);
        } else if (e.getStatusCode() == 504) {
            response.setCause("The server did not receive a timely response from the upstream server specified by the request URL");
            return new ResponseEntity<>(response, dehHeaders, HttpStatus.GATEWAY_TIMEOUT);
        } else {
            response.setCause("System ran into problem");
            return new ResponseEntity<>(response, dehHeaders, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @ExceptionHandler(BankAccountSocketException.class)
    public final ResponseEntity<?> handleGeneralException(
            BankAccountSocketException e, WebRequest request) {

        ServerExceptionResponse response =
                new ServerExceptionResponse(e.getMessage(), e.getLocalizedMessage(), null);

        HttpHeaders dehHeaders = new HttpHeaders();
        dehHeaders.setContentType(MediaType.APPLICATION_JSON);

        return new ResponseEntity<>(response, dehHeaders, HttpStatus.GATEWAY_TIMEOUT);
    }

    @Override
    protected final ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatus status,
            WebRequest request) {

        ResponseEntity<Object> responseEntity = null;
        List<FieldValidationModel> list = new ArrayList<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            String code = "400 Bad Request";
            String errorDesc = error.getDefaultMessage();

            FieldValidationModel errors =
                    new FieldValidationModel(errorMessage, code, fieldName, errorDesc);
            list.add(errors);
        }

        responseEntity = new ResponseEntity<>(list, HttpStatus.BAD_REQUEST);
        return responseEntity;
    }
}
