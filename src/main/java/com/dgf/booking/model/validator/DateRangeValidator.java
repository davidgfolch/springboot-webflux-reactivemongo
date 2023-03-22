package com.dgf.booking.model.validator;

import com.dgf.booking.model.DateRange;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.context.annotation.Profile;

import java.time.Period;

@Profile({"monolith","producer"})
public class DateRangeValidator implements ConstraintValidator<DateBooking, DateRange> {

    @Override
    public void initialize(DateBooking ann) {
        ConstraintValidator.super.initialize(ann);
    }

    @Override
    public boolean isValid(DateRange range, ConstraintValidatorContext context) {
        return Period.between(range.checkIn(), range.checkOut()).getDays() >= 1;
    }
}
