package com.example.FilterDemoApplication.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.UUID;

@Component
public class LoggingFilter implements Filter
{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest  req = (HttpServletRequest) request;

        HttpServletResponse resp = (HttpServletResponse) response;

        //Request log
        System.out.println("Incoming Request :"
        + req.getMethod()+" "
        + req.getRequestURI());

        // req id

        long startTime = System.currentTimeMillis();

        String RequestID = UUID.randomUUID().toString();

        resp.setHeader("X-Request-ID", RequestID);

        chain.doFilter(request, response);

        long durationTime = System.currentTimeMillis()-startTime;

        System.out.println("Response status :"+resp.getStatus());

        System.out.println("Api Response Time :"+durationTime);
    }

}
