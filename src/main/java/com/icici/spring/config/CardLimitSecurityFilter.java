package com.icici.spring.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class CardLimitSecurityFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(CardLimitSecurityFilter.class);

    private final CardLimitProperties props;

    public CardLimitSecurityFilter(CardLimitProperties props) {
        this.props = props;
        log.info("CardLimitSecurityFilter initialized");
    }

    /**
     * IMPORTANT: Only apply this filter to card limit endpoints.
     * All other endpoints (e.g., /bankaccount/**) are NOT affected.
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String uri = request.getRequestURI();
        return !uri.startsWith("/v1/servicerequest/banks/users")
            && !uri.startsWith("/v2/servicerequest/banks/users");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String clientIp = extractClientIp(request);
        log.info("[CARD LIMIT FILTER] Incoming: {} {} from IP: {}", request.getMethod(), request.getRequestURI(), clientIp);

        // Allow CORS preflight (OPTIONS) requests through
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            log.info("[CARD LIMIT FILTER] CORS preflight - ALLOWED");
            filterChain.doFilter(request, response);
            return;
        }

        String auth = request.getHeader("Authorization");
        String contentType = request.getHeader("Content-Type");

        // Validate API Key (only when configured)
        if (props.isApiKeyConfigured()) {
            String apiKey = request.getHeader("apikey");
            if (apiKey == null || !apiKey.equals(props.getApiKey())) {
                log.warn("[CARD LIMIT FILTER] REJECTED - Invalid or missing API key from IP: {}", clientIp);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Unauthorized: invalid apikey");
                return;
            }
        } else {
            log.info("[CARD LIMIT FILTER] API key validation SKIPPED (not configured)");
        }

        // Validate Authorization header
        if (auth == null || auth.trim().isEmpty()) {
            log.warn("[CARD LIMIT FILTER] REJECTED - Missing Authorization header from IP: {}", clientIp);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: missing Authorization");
            return;
        }

        // Validate Content-Type (accept application/json or text/plain)
        if (contentType == null || (!contentType.toLowerCase().contains("application/json")
                && !contentType.toLowerCase().contains("text/plain"))) {
            log.warn("[CARD LIMIT FILTER] REJECTED - Unsupported Content-Type '{}' from IP: {}", contentType, clientIp);
            response.setStatus(HttpServletResponse.SC_UNSUPPORTED_MEDIA_TYPE);
            response.getWriter().write("Unsupported media type");
            return;
        }

        log.info("[CARD LIMIT FILTER] All validations PASSED for {} {}", request.getMethod(), request.getRequestURI());
        filterChain.doFilter(request, response);
    }

    private String extractClientIp(HttpServletRequest req) {
        String xf = req.getHeader("X-Forwarded-For");
        if (xf != null && !xf.trim().isEmpty()) {
            return xf.split(",")[0].trim();
        }
        return req.getRemoteAddr();
    }
}
