package com.nick.jsfspringboot.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@WebFilter("/*")
public class RequestLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String requestURI = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();

        System.out.println("=== REQUEST FILTER ===");
        System.out.println("Method: " + method);
        System.out.println("URI: " + requestURI);
        System.out.println("Context Path: " + httpRequest.getContextPath());
        System.out.println("Servlet Path: " + httpRequest.getServletPath());
        System.out.println("Path Info: " + httpRequest.getPathInfo());

        long startTime = System.currentTimeMillis();

        try {
            chain.doFilter(request, response);
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            System.out.println("Response Status: " + httpResponse.getStatus());
            System.out.println("Duration: " + duration + "ms");
            System.out.println("=== REQUEST COMPLETED ===");
            System.out.println();
        }
    }
}