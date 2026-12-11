package com.example.FilterDemoApplication.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.catalina.filters.ExpiresFilter;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
public class ResponseHeaderFilter implements Filter
{

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,FilterChain chain) throws IOException, ServletException {

        HttpServletResponse res = (HttpServletResponse) response;

        String Request_ID = UUID.randomUUID().toString();

        res.setHeader("X-Request-ID", Request_ID);

        chain.doFilter(request, response);

    }

}
