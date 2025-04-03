package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;
import com.fpmislata.daw1.quantumkeys.domain.entity.ItemCart;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;


import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemCartTest {

    @ParameterizedTest(name = "ItemCart::constructor - quantity={0}")
    @CsvSource({
            "20",
            "-40",
            "30"
    })
    @DisplayName("Comprobación Constructor ItemCart()")

  
    void testItemCartConstructor(int quantity) {
        Product product = new Product();
        Cart cart = new Cart();
        ItemCart itemCart = new ItemCart(product, cart, quantity);

        assertAll(
                () -> assertEquals(cart, itemCart.getCart()),
                () -> assertEquals(product, itemCart.getProduct()),
                () -> assertEquals(quantity, itemCart.getQuantity()));
    }
}
