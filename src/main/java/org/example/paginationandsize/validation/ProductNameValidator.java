package org.example.paginationandsize.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ProductNameValidator
        implements ConstraintValidator<ValidProductName, String> {

    @Override
    public boolean isValid(String value,
                           ConstraintValidatorContext context) {

        if (value == null || value.isBlank()) {
            return true;
        }

        return Character.isLetter(value.charAt(0));
    }
}