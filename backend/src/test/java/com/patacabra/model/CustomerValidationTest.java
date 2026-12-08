package com.patacabra.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CustomerValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
    }

    private Customer validCustomer() {
        return new Customer("12345678Z", "Lucia", "Garcia Lopez",
                "lucia@example.com", "600123456", "Calle Mayor 1, Orihuela");
    }

    @Test
    void validCustomerHasNoViolations() {
        Set<ConstraintViolation<Customer>> violations = validator.validate(validCustomer());

        assertTrue(violations.isEmpty());
    }

    @Test
    void rejectsDniWithWrongLetter() {
        Customer customer = validCustomer();
        customer.setDni("12345678A");

        Set<ConstraintViolation<Customer>> violations = validator.validate(customer);

        assertEquals(1, violations.size());
        assertEquals("dni", violations.iterator().next().getPropertyPath().toString());
    }
}