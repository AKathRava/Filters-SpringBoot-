package com.example.FilterDemoApplication.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class DummyFilter implements Filter
{

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

      //if we have to process for specific url

        HttpServletRequest req = (HttpServletRequest) request;

        String uri = req.getRequestURI();

        if(!uri.startsWith("/api/"))
        {
            chain.doFilter(request, response); //send to next filter
        }

        System.out.println("Dummy Filter Called");

        chain.doFilter(request, response);
    }
}
