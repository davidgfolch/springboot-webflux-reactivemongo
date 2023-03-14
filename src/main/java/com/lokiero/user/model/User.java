package com.lokiero.user.model;

import com.lokiero.user.model.validator.Adult;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.Map;

public record User(
        @Pattern(regexp = "[a-zA-Z0-9_\\-]{8,}", message = "{jakarta.validation.constraints.username.message}")
        String username,
        @NotBlank(message = "{jakarta.validation.constraints.password.message}")
        String password,
        @Adult
        LocalDate birthdate,
        @Min(1) @DecimalMax("2.3")
        Double height,
        @Min(40) @Max(150)
        Byte weight,
        Map<Integer, Double> yearBmi,
        Double averageBmi) {
}
