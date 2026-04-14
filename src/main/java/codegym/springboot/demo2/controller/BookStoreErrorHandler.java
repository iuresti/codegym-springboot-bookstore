package codegym.springboot.demo2.controller;

import codegym.springboot.demo2.exceptions.ValidationException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class BookStoreErrorHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ValidationException.class)
    public Map<String, String> handleValidationException(ValidationException ex, HttpServletRequest request) {
        Map<String, String> map = new HashMap<>();

        log.error("Unhandled error calling {}", request.getRequestURI(), ex);

        map.put("self", request.getRequestURI());
        map.put("message", ex.getMessage());

        return map;
    }

    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    @ExceptionHandler(Exception.class)
    public Map<String, String> handleGeneralException(Exception exception, HttpServletRequest request) {
        Map<String, String> map = new HashMap<>();

        log.error("Unhandled error calling {}", request.getRequestURI(), exception);

        map.put("self", request.getRequestURI());
        map.put("message", exception.getMessage());

        return map;

    }

}
