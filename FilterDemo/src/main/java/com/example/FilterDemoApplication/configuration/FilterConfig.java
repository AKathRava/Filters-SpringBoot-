package com.example.FilterDemoApplication.configuration;

import com.example.FilterDemoApplication.filter.DummyFilter;
import com.example.FilterDemoApplication.filter.LoggingFilter;
import jakarta.servlet.Filter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DummyFilter> filterRegistrationBean()
    {
        FilterRegistrationBean<DummyFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new DummyFilter());

        registrationBean.setOrder(1);

        registrationBean.addUrlPatterns("/api/*,/admin/*");

        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<LoggingFilter> loggingFilterRegistration(LoggingFilter filter) {
        FilterRegistrationBean<LoggingFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(filter);
        registration.addUrlPatterns("/api/*");
        registration.setOrder(2); // Runs second
        return registration;
    }

}
