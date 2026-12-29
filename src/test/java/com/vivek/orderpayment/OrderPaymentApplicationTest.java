package com.vivek.orderpayment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class OrderPaymentApplicationTest {

    @Test
    void applicationStarts() {
        assertDoesNotThrow(() -> OrderPaymentApplication.main(new String[]{}));
    }
}
