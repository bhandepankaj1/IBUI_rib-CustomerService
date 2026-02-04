package com.icici.spring.config;

import java.io.IOException;
import java.util.UUID;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class UniqueIdFilter extends OncePerRequestFilter {

	private final String responseHeader;
	private final String mdcKey;
	private final String requestHeader;

	public UniqueIdFilter() {
		responseHeader = UniqueIdFilterConfiguration.DEFAULT_HEADER_TOKEN;
		mdcKey = UniqueIdFilterConfiguration.DEFAULT_MDC_UUID_TOKEN_KEY;
		requestHeader = UniqueIdFilterConfiguration.DEFAULT_HEADER_TOKEN;
	}

	public UniqueIdFilter(final String responseHeader, final String mdcTokenKey, final String requestHeader) {
		this.responseHeader = responseHeader;
		this.mdcKey = mdcTokenKey;
		this.requestHeader = requestHeader;
	}

	@Override
	protected void doFilterInternal(final HttpServletRequest request, final HttpServletResponse response,
			final FilterChain chain) throws IOException, ServletException {

		try {
			final String token = extractToken(request);
			MDC.put(mdcKey, token);

			if (StringUtils.hasText(responseHeader)) {
				response.addHeader(responseHeader, token);
			}
			chain.doFilter(request, response);
		} finally {
			MDC.remove(mdcKey);
		}
	}

	private String extractToken(final HttpServletRequest request) {
		final String token;
		final String tokenHeader = request.getHeader(requestHeader);

		if (StringUtils.hasText(tokenHeader)) {
			token = tokenHeader;
		} else {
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

	public String getResponseHeader() {
		return responseHeader;
	}

	public String getMdcKey() {
		return mdcKey;
	}

	public String getRequestHeader() {
		return requestHeader;
	}
	
	public String getRquestHeader() {
		return requestHeader;
	}
}
