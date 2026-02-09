package com.icici.spring.exception;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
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

	@Value("${serviceUnavailableMsg}")
	private String serviceUnavailableMsg;

	@Value("${gatewayTimeoutMsg}")
	private String gatewayTimeoutMsg;

	@ExceptionHandler(AccountNotFoundException.class)
	public final ResponseEntity<ErrorResponse> handleUserNotFoundException(AccountNotFoundException e, WebRequest request) {
		String messageResponse = e.getMessage();
		String corelationId = e.getCorelationId();

		ErrorResponse response = new Gson().fromJson(messageResponse, ErrorResponse.class);
		LOGGER.debug("Error response coming from DEH --" + response);

		HttpHeaders dehHeaders = new HttpHeaders();
		dehHeaders.setContentType(MediaType.APPLICATION_JSON);
		dehHeaders.add(BankServiceConstant.CHANNEL_CONTEXT, messageResponse);
		dehHeaders.add(BankServiceConstant.CORELEATION_ID, corelationId);

		LOGGER.debug("Message Reponse ----" + messageResponse);
		LOGGER.debug("CorelationId Reponse ----" + corelationId);

		return new ResponseEntity<>(response, dehHeaders, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(BankAccountServerException.class)
	public final ResponseEntity<ServerExceptionResponse> handleServerException(BankAccountServerException e, WebRequest request) {
		String corelationId = e.getCorelationId();
		ServerExceptionResponse response = new ServerExceptionResponse(e.getMessage(), e.getLocalizedMessage(), e.getStatusCode());

		HttpHeaders dehHeaders = new HttpHeaders();
		dehHeaders.setContentType(MediaType.APPLICATION_JSON);
		dehHeaders.add(BankServiceConstant.CORELEATION_ID, corelationId);

		if (e.getCorelationId() != null && e.getStatusCode() == 503) {
			response.setCause(serviceUnavailableMsg);
			return new ResponseEntity<>(response, dehHeaders, HttpStatus.SERVICE_UNAVAILABLE);
		} else {
			response.setCause(gatewayTimeoutMsg);
			return new ResponseEntity<>(response, dehHeaders, HttpStatus.GATEWAY_TIMEOUT);
		}
	}

	@ExceptionHandler(BankAccountSocketException.class)
	public final ResponseEntity<?> handleGeneralException(BankAccountSocketException e, WebRequest request) {
		ServerExceptionResponse response = new ServerExceptionResponse(e.getMessage(), e.getLocalizedMessage(), null);
		HttpHeaders dehHeaders = new HttpHeaders();
		dehHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<>(response, dehHeaders, HttpStatus.GATEWAY_TIMEOUT);
	}

	@Override
	public final ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
		ResponseEntity<Object> responseEntity = null;
		LOGGER.error("handleMethodArgumentNotValid : " + ex);

		List<FieldValidationModel> list = new ArrayList<>();

		for (ObjectError error : ex.getBindingResult().getAllErrors()) {
			String fieldName = ((FieldError) error).getField();
			String errorMessage = error.getDefaultMessage();
			String code = "400 Bad Request";
			String errorDescription = error.getDefaultMessage();
			FieldValidationModel errors = new FieldValidationModel(errorMessage, code, fieldName, errorDescription);
			list.add(errors);
		}

		responseEntity = new ResponseEntity<>(list, HttpStatus.BAD_REQUEST);
		return responseEntity;
	}
}