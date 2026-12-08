package com.valdirsantos714.biblia.comentarios.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiError> handleApiException(ApiException exception, HttpServletRequest request) {
        ApiError error = new ApiError(
                Instant.now(),
                exception.getStatus().value(),
                exception.getErrorCode().name(),
                exception.getErrorCode().getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(exception.getStatus()).body(error);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiError> handleMissingParameter(
            MissingServletRequestParameterException exception,
            HttpServletRequest request
    ) {
        ErrorCode code = "book".equals(exception.getParameterName())
                ? ErrorCode.SRV_COMENTARIOS_001
                : "chapter".equals(exception.getParameterName())
                        ? ErrorCode.SRV_COMENTARIOS_003
                        : ErrorCode.SRV_COMENTARIOS_004;

        ApiError error = new ApiError(
                Instant.now(), HttpStatus.BAD_REQUEST.value(),
                code.name(), code.getMessage(), request.getRequestURI()
        );
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleUnhandledException(
            Exception exception,
            HttpServletRequest request
    ) {
        ErrorCode code = ErrorCode.SRV_COMENTARIOS_006;
        ApiError error = new ApiError(
                Instant.now(), HttpStatus.INTERNAL_SERVER_ERROR.value(),
                code.name(), code.getMessage(), request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiError> handleTypeMismatch(
            MethodArgumentTypeMismatchException exception,
            HttpServletRequest request
    ) {
        ErrorCode code = "chapter".equals(exception.getName())
                ? ErrorCode.SRV_COMENTARIOS_004
                : ErrorCode.SRV_COMENTARIOS_002;
        ApiError error = new ApiError(
                Instant.now(), HttpStatus.BAD_REQUEST.value(),
                code.name(), code.getMessage(), request.getRequestURI()
        );
        return ResponseEntity.badRequest().body(error);
    }
}
