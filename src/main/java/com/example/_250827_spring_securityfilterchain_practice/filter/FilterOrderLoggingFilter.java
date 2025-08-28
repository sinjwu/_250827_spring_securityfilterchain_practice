package com.example._250827_spring_securityfilterchain_practice.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class FilterOrderLoggingFilter implements Filter {
    private static final Logger logger = LoggerFactory.getLogger(FilterOrderLoggingFilter.class);
    private final String filterName;
    private final int order;
    public FilterOrderLoggingFilter(String filterName, int order) {
        this.filterName = filterName;
        this.order = order;
    }
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, SecurityException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        logger.info("\uD83D\uDD0D [FILTER-{}] {} BEFORE - URI: {}", order, filterName, httpRequest.getRequestURI());
        try {
            filterChain.doFilter(servletRequest, servletResponse);
            logger.info("✅ [FILTER-{}] {} AFTER", order, filterName);
        } catch (Exception e) {
            logger.error("❌ [FILTER-{}] {} ERROR: {}", order,filterName, e.getMessage());
        }
    }
}
