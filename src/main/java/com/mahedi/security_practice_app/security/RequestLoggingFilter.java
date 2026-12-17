package com.mahedi.security_practice_app.security;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal
            (HttpServletRequest req, HttpServletResponse resp, FilterChain filterChain) throws ServletException, IOException {

        log.info("Incoming request: {} {}", req.getMethod(), req.getRequestURI());
        try{
            filterChain.doFilter(req, resp);
        } finally {
            log.info("Response Status: {}", resp.getStatus());
        }

    }
}
