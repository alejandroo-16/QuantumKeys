package com.fpmislata.daw1.quantumkeys.domain.entity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemCarroTest {

    @ParameterizedTest
    @CsvSource({
            "1, 20",
            "2, 40",
            "3, 30"
    })
    void testItemCarroConstructor(int idItemCarro, int cantidad) {

        ItemCarro itemCarro = new ItemCarro(idItemCarro, cantidad);


        assertEquals(idItemCarro, itemCarro.getIdItemCarro());
        assertEquals(cantidad, itemCarro.getCantidad());
    }

}
