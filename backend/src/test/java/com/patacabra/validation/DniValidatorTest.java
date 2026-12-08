package com.patacabra.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class DniValidatorTest {
    private final DniValidator validator = new DniValidator();

    @ParameterizedTest
    @ValueSource(strings = {"12345678Z", "00000000T", "99999999R"})
    void acceptsValidDnis(String dni) {
        assertTrue(validator.isValid(dni, null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345678A", "0000000A", "123456789A", "12345678z", "z12345678", ""})
    void rejectsInvalidDnis(String dni) {
        assertFalse(validator.isValid(dni, null));
    }

    @Test
    void acceptsNull() {
        // null is left to @NotBlank: @ValidDni only checks the format and the letter
        assertTrue(validator.isValid(null, null));
    }
}