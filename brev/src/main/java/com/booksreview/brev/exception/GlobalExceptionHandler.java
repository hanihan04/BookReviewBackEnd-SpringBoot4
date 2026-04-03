package com.booksreview.brev.exception;

import com.booksreview.brev.dto.ErrorResTemplate;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import javax.naming.AuthenticationException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    private ResponseEntity<ErrorResTemplate> buildResErr(HttpStatus status, String message, WebRequest req) {
        ErrorResTemplate err = new ErrorResTemplate(
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                status.value(),
                status.getReasonPhrase(),
                message,
                req.getDescription(false).replace("url = ", "")
        );
        return new ResponseEntity<>(err, status);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResTemplate> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest req) {
        log.info("** ResourceNotFoundException **");
        return buildResErr(HttpStatus.NOT_FOUND, ex.getMessage(), req);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResTemplate> handleRuntimeException(RuntimeException ex, WebRequest req) {
        log.info("** RuntimeException **");
        return buildResErr(HttpStatus.BAD_REQUEST, ex.getMessage(), req);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResTemplate> handleAccessDeniedException(AccessDeniedException ex, WebRequest req) {
        log.info("** AccessDeniedException **");
        return buildResErr(HttpStatus.FORBIDDEN, "Access denied. Admin role required", req);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResTemplate> handleBadCredentialsException(BadCredentialsException ex, WebRequest req) {
        log.info("** BadCredentialsException **");
        return buildResErr(HttpStatus.UNAUTHORIZED, "Invalid credentials", req);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResTemplate> handlerAuthenticationException(AuthenticationException ex, WebRequest req){
        log.info("** AuthenticationException **");
        return buildResErr(HttpStatus.UNAUTHORIZED, ex.getMessage(), req);
    }

    @ExceptionHandler(InsufficientAuthenticationException.class)
    public ResponseEntity<ErrorResTemplate> handlerInsufficientAuthenticationException(InsufficientAuthenticationException ex, WebRequest req){
        log.info("** InsufficientAuthenticationException **");
        return buildResErr(HttpStatus.UNAUTHORIZED, ex.getMessage(), req);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResTemplate> handleValidationException(MethodArgumentNotValidException ex, WebRequest req) {
        log.info("** MethodArgumentNotValidException **");
        String errMsg = ex.getBindingResult().getFieldError().getDefaultMessage();
        return buildResErr(HttpStatus.BAD_REQUEST, errMsg, req);
    }

}
