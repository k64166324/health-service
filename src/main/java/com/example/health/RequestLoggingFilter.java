package com.example.health;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerMapping;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RequestLoggingFilter implements Filter {
    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    /**
     * Filter that logs incoming HTTP requests including the controller simple class name
     * when available (read from HandlerMapping attribute after the request is processed).
     *
     * @param request  the servlet request
     * @param response the servlet response
     * @param chain    filter chain
     * @throws IOException      on I/O errors
     * @throws ServletException on servlet errors
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        if (!(request instanceof HttpServletRequest)) {
            chain.doFilter(request, response);
            return;
        }

        HttpServletRequest req = (HttpServletRequest) request;
        String method = req.getMethod();
        String path = req.getRequestURI();

        // Proceed with the chain first so DispatcherServlet can resolve the handler.
        chain.doFilter(request, response);

        // After processing, try to read the resolved handler to get controller info.
        Object handler = req.getAttribute(HandlerMapping.BEST_MATCHING_HANDLER_ATTRIBUTE);
        String controllerName = "UnknownController";
        if (handler instanceof HandlerMethod) {
            HandlerMethod hm = (HandlerMethod) handler;
            controllerName = hm.getBeanType().getSimpleName();
        } else if (handler != null) {
            controllerName = handler.getClass().getSimpleName();
        }

        logger.info("[{}] {} - {}", method, path, controllerName);
    }
}
