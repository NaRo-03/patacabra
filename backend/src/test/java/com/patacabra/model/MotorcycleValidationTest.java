package com.patacabra.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MotorcycleValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    private Motorcycle validMotorcycle() {
        MotorcycleModel model = new MotorcycleModel(
                "Yamaha", "MT-07", 689, MotorcycleType.NAKED, new BigDecimal("7999.00"));
        return new Motorcycle(
                "JYARM06E0LA012345", model, "Black", 2024, 0, Condition.NEW, new BigDecimal("7999.00"));
    }

    @Test
    void validMotorcycleHasNoViolations() {
        Set<ConstraintViolation<Motorcycle>> violations = validator.validate(validMotorcycle());

        assertTrue(violations.isEmpty());
    }

    @Test
    void rejectsVinWithWrongLength() {
        Motorcycle motorcycle = validMotorcycle();
        motorcycle.setVin("ABC123"); // no forbidden letters: only the length is wrong

        Set<ConstraintViolation<Motorcycle>> violations = validator.validate(motorcycle);

        assertEquals(1, violations.size());
        assertEquals("vin", violations.iterator().next().getPropertyPath().toString());
    }

    @Test
    void rejectsVinWithForbiddenLetter() {
        Motorcycle motorcycle = validMotorcycle();
        motorcycle.setVin("JYARM06E0LA01234I"); // contains I

        Set<ConstraintViolation<Motorcycle>> violations = validator.validate(motorcycle);

        assertEquals(1, violations.size());
        assertEquals("vin", violations.iterator().next().getPropertyPath().toString());
    }

    @Test
    void rejectsNegativePrice() {
        Motorcycle motorcycle = validMotorcycle();
        motorcycle.setPrice(new BigDecimal("-0.01"));

        Set<ConstraintViolation<Motorcycle>> violations = validator.validate(motorcycle);

        assertEquals(1, violations.size());
        assertEquals("price", violations.iterator().next().getPropertyPath().toString());
    }

    @Test
    void rejectsYearBefore1900() {
        Motorcycle motorcycle = validMotorcycle();
        motorcycle.setManufactureYear(1899);

        Set<ConstraintViolation<Motorcycle>> violations = validator.validate(motorcycle);

        assertEquals(1, violations.size());
        assertEquals("manufactureYear", violations.iterator().next().getPropertyPath().toString());
    }
}