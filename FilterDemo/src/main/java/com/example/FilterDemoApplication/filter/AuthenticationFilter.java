package com.example.FilterDemoApplication.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.http.HttpRequest;

//@Component
public class AuthenticationFilter implements Filter
{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        HttpServletResponse resp = (HttpServletResponse) response;

        String token = req.getHeader("token");

        if(token == null || !token.equals("1234"))
        {
            resp.setStatus(401);

            resp.setContentType("application/json");

            resp.getWriter().write("{\n" +
                    "    \"message\":\"Authentication required\"\n" +
                    "}");
            return;
        }



        chain.doFilter(request, response);
    }
}
