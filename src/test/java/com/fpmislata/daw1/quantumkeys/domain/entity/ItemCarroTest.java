package com.fpmislata.daw1.quantumkeys.domain.entity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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
    void testItemCarroConstructor(int idItemCarro, int idProduct, int cantidad) {
        //Arrange
        List<Product> products = new ArrayList<>();

        //Act
        ItemCart itemCarro = new ItemCart(idItemCarro, idProduct, cantidad, products);


        assertAll(
                () -> assertEquals(idItemCarro, itemCarro.getIdItemCarro()),
                () -> assertEquals(idProduct, itemCarro.getIdProduct()),
                () -> assertEquals(cantidad, itemCarro.getCantidad()));
    }



}
