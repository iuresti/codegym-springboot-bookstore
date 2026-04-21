package codegym.springboot.demo2.controller;

import codegym.springboot.demo2.exceptions.ValidationException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
    @ExceptionHandler(InternalAuthenticationServiceException.class)
    public Map<String, String> handleInternalAuthException(InternalAuthenticationServiceException exception, HttpServletRequest request) {
        Map<String, String> map = new HashMap<>();

        log.error("InternalAuthenticationServiceException calling {}", request.getRequestURI(), exception);

        map.put("self", request.getRequestURI());
        map.put("message", "No puede iniciar sesión en este momento. Inténtelo más tarde");

        return map;

    }

    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    @ExceptionHandler(DataAccessException.class)
    public Map<String, String> handleDataAccessException(DataAccessException exception, HttpServletRequest request) {
        Map<String, String> map = new HashMap<>();

        log.error("DataAccessException calling {}", request.getRequestURI(), exception);

        map.put("self", request.getRequestURI());
        map.put("message", "El sistema no está disponible en este momento. Por favor, inténtelo de nuevo más tarde.");

        return map;

    }


    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ExceptionHandler(AuthorizationDeniedException.class)
    public Map<String, String> handleDeniedException(AuthorizationDeniedException exception,
                                                     HttpServletRequest request,
                                                     @AuthenticationPrincipal UserDetails principal) {
        Map<String, String> map = new HashMap<>();

        log.error("Operation not allowed calling {} with {}", request.getRequestURI(), principal.getUsername(),  exception);

        map.put("self", request.getRequestURI());
        map.put("message", exception.getMessage());

        return map;

    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public Map<String, String> handleGeneralException(Exception exception, HttpServletRequest request) {
        Map<String, String> map = new HashMap<>();

        log.error("Unhandled error calling {}", request.getRequestURI(), exception);

        map.put("self", request.getRequestURI());
        map.put("message", exception.getMessage());

        return map;

    }

}
