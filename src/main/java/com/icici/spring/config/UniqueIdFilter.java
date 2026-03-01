package com.icici.spring.config;

import java.util.UUID;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class UniqueIdFilter extends OncePerRequestFilter {

	private final String responseHeader = "logId";
	private final String mdcKey = "logId";
	private final String requestHeader = "logId";

	@Override
	protected void doFilterInternal(final HttpServletRequest request, final HttpServletResponse response,
			final FilterChain chain) throws ServletException, java.io.IOException {

		try {
			final String token = extractToken(request);
			MDC.put(mdcKey, token);

			if (StringUtils.hasText(responseHeader) && response.getHeaders("logId").isEmpty()) {
				System.out.print("Added logid in response header : " + token + " ");
				response.addHeader(responseHeader, token);
			}

			chain.doFilter(request, response);

		} finally {
			MDC.remove(mdcKey);
		}
	}

	private String extractToken(final HttpServletRequest request) {
		String token = request.getHeader(requestHeader);

		if (token == null || token.isEmpty()) {
			// Generate a new UUID if no token exists
			token = UUID.randomUUID().toString();
		}

		return token;
	}

	@Override
	protected boolean isAsyncDispatch(final HttpServletRequest request) {
		return false;
	}

	@Override
	protected boolean shouldNotFilterErrorDispatch() {
		return false;
	}
}