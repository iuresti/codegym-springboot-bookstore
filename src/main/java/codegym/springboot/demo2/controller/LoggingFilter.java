package codegym.springboot.demo2.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Slf4j
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpReq = (HttpServletRequest) request;

        MDC.put("correlationId", UUID.randomUUID().toString());

        log.info("{} Request from: {}", httpReq.getMethod(), httpReq.getRequestURI());

        try {
            chain.doFilter(request, response);
            HttpServletResponse httpResp = (HttpServletResponse) response;
            log.info("Response status code: {}", httpResp.getStatus());
        } finally {
            MDC.remove("correlationId");
        }


    }
}
