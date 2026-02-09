package com.icici.spring.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

@Component
public class RequestLoggingFilter implements Filter {

	private static final Logger LOGGER = LoggerFactory.getLogger(RequestLoggingFilter.class);

	private static final int MAX_LOG_INPUT_LENGTH = 500;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest httpServletRequest = (HttpServletRequest) request;

		try {
			CustomHttpServletRequestWrapper wrappedRequest = new CustomHttpServletRequestWrapper(httpServletRequest);

			// Only log body if it's safe and small enough
			String body = new String(wrappedRequest.getCachedBody(), StandardCharsets.UTF_8);

			// LOGGER.info("Raw Request Body: {}", body);

			String sanitizedBody = sanitizeForLogs(body);
			LOGGER.debug("Sanitized Request Body: {}", sanitizedBody);

			// Pass wrapped request along
			chain.doFilter(wrappedRequest, response);

		} finally {
			LOGGER.debug("Inside Finally block of RequestLoggingFilter doFilter method !");
		}
	}

	private String sanitizeForLogs(String input) {

		if (input == null)
			return "";

		// Truncate input to max length to avoid flooding logs
		if (input.length() > MAX_LOG_INPUT_LENGTH) {
			input = input.substring(0, MAX_LOG_INPUT_LENGTH) + "...";
		}

		StringBuilder encoded = new StringBuilder(input.length());

		for (char c : input.toCharArray()) {
			switch (c) {
			case '\\':
				encoded.append("\\\\"); // encode backslash
				break;
			case '\n':
				encoded.append("\\n"); // encode newline
				break;
			case '\r':
				encoded.append("\\r"); // encode carriage return
				break;
			case '\t':
				encoded.append("\\t"); // encode tab
				break;
			default:
				// Accept only printable ASCII characters; replace others with space
				if (c >= 32 && c <= 126) {
					encoded.append(c);
				} else {
					encoded.append(' ');
				}
				break;
			}
		}

		return encoded.toString();
	}
}