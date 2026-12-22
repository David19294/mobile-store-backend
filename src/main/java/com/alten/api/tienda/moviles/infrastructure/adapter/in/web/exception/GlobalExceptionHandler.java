
package com.alten.api.tienda.moviles.infrastructure.adapter.in.web.exception;

import com.alten.api.tienda.moviles.application.exception.CheckoutValidationException;
import com.alten.api.tienda.moviles.generated.model.ErrorEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.converter.HttpMessageNotReadableException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorEntity> handleProductNotFound(
            ProductNotFoundException exception) {

        return errorResponse(
                HttpStatus.NOT_FOUND,
                "NOT_FOUND",
                exception.getMessage());
    }

    @ExceptionHandler(CheckoutValidationException.class)
    public ResponseEntity<ErrorEntity> handleCheckoutValidation(
            CheckoutValidationException exception) {

        return errorResponse(
                HttpStatus.BAD_REQUEST,
                "BAD_REQUEST",
                exception.getMessage());
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, MissingServletRequestParameterException.class, HttpMessageNotReadableException.class, ResponseStatusException.class})
    public ResponseEntity<ErrorEntity> handleInvalidRequest(Exception exception) {
        String message = exception instanceof ResponseStatusException statusException
                ? statusException.getReason() : "Invalid request";
        return errorResponse(HttpStatus.BAD_REQUEST, "BAD_REQUEST", message);
    }

    private ResponseEntity<ErrorEntity> errorResponse(
            HttpStatus status,
            String errorCode,
            String message) {

        ErrorEntity error = new ErrorEntity();
        error.setError(errorCode);
        error.setMessage(message);

        return ResponseEntity.status(status).body(error);
    }
}
