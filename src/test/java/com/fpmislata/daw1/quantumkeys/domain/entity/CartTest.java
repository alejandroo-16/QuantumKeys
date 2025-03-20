package com.fpmislata.daw1.quantumkeys.domain.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CartTest {

    @ParameterizedTest
    @CsvSource({
            "1, 100.0, 5.0",
            "2, 250.0, 10.0",
            "3, 0.0, 0.0",
            "4, 99.99, 1.0"
    })
    @DisplayName("Test del constructor de Cart con valores parametrizados")
    public void testCartConstructor(int cartId, double total_price, double total_products) {
        // Act
        Cart cart = new Cart(cartId, total_price, total_products);

        // Assert
        assertAll (
                () -> assertEquals(cartId, cart.getCartId()),
                () -> assertEquals(total_price, cart.getTotal_price(), 0.001),
                () -> assertEquals(total_products, cart.getTotal_products(), 0.001)
        );
    }
}