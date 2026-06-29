package org.example.paginationandsize.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ProductNameValidator.class)
public @interface ValidProductName {

    String message() default "Product name must start with a letter";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}