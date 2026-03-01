package com.icici.spring.exception;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.icici.spring.exception.model.FieldValidationModel;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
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
