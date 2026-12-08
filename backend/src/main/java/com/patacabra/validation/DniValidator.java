package com.patacabra.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DniValidator implements ConstraintValidator<ValidDni, String> {

    private static final String LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

    @Override
    public boolean isValid(String dni, ConstraintValidatorContext context) {

        if (dni == null) {
            return true;
        }
        if (!dni.matches("\\d{8}[A-Z]")) {
            return false;
        }
        int number = Integer.parseInt(dni.substring(0, 8));
        char expectedLetter = LETTERS.charAt(number % 23);
        return (dni.charAt(8) == expectedLetter);
    }
}
