package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;
import com.fpmislata.daw1.quantumkeys.domain.entity.ItemCart;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemCarroTest {

    @ParameterizedTest
    @CsvSource({
            "1, 1, 20",
            "2, 2, 40",
            "3, 3, 30"
    })
  
    void testItemCarroConstructor(Product product, Cart cart, int quantity) {
        //Arrange
        List<Product> products = new ArrayList<>();

        //Act

        ItemCart itemCarro = new ItemCart(product, cart, quantity);


        assertAll(
                () -> assertEquals(cart, itemCarro.getCart()),
                () -> assertEquals(product, itemCarro.getProduct()),
                () -> assertEquals(quantity, itemCarro.getQuantity()));
    }



}
