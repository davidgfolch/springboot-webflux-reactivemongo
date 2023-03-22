package com.dgf.booking.port.api.base;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@ControllerAdvice
@Profile({"monolith","producer"})
public class ErrorHandler {

    @ExceptionHandler
    public ResponseEntity<CustomError> handle(ConstraintViolationException e) {
        return ResponseEntity.badRequest().body(
                new CustomError(
                        e.getConstraintViolations().stream().map(ConstraintViolation::getMessage).toList()));
    }

    private record CustomError(List<String> errors) {
    }

}
