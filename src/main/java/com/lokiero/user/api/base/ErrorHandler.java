package com.lokiero.user.api.base;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

import static java.util.stream.Collectors.toList;

@ControllerAdvice
public class ErrorHandler {

    @ExceptionHandler
    public ResponseEntity<CustomError> handle(ConstraintViolationException e) {
        return ResponseEntity.badRequest().body(
                new CustomError(
                        e.getConstraintViolations().stream().map(ConstraintViolation::getMessage).collect(toList())));
    }

    private record CustomError(List<String> errors) {
    }

}
