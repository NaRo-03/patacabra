package com.patacabra.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DniValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDni {

    String message() default "must be a valid DNI (8 digits and the matching letter)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
