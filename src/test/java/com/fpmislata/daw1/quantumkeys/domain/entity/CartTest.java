package com.fpmislata.daw1.quantumkeys.domain.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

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
    @DisplayName("Test del constructor de Cart con cesta Vacia")
    public void testCartConstructor(Product product,int cartId, double total_price, double total_products) {
        //Arrange
        List<ItemCart> items = new ArrayList<>();

        // Act
        Cart cart = new Cart(items, cartId, total_price, total_products);


        // Assert
        assertAll (
                () -> assertEquals(cartId, cart.getCartId()),
                () -> assertEquals(total_price, cart.getTotal_price(), 0.001),
                () -> assertEquals(total_products, cart.getTotal_products(), 0.001)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "1, 100.0, 5.0",
            "2, 250.0, 10.0",
            "3, 0.0, 0.0",
            "4, 99.99, 1.0"
    })
    @DisplayName("Test del constructor de Cart con productos y cantidades")
    public void testCartWithProducts(int cartId, double total_price, double total_products) {
        // Crear productos de prueba
        Product product1 = new Product(1, 80.0, 60.0); // OriginalPrice, DiscountedPrice
        Product product2 = new Product(2, 50.0, 50.0); // OriginalPrice igual que DiscountedPrice

        // Crear items con los productos y cantidades
        ItemProducto item1 = new ItemProducto(product1, 2);  // 2 unidades de product1
        ItemProducto item2 = new ItemProducto(product2, 1);  // 1 unidad de product2

        // Crear una lista de items
        List<ItemProducto> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);

        // Act: Crear el carrito con items y los valores totales
        Cart cart = new Cart(cartId, total_price, total_products, items);

        // Assert: Verificar los valores del carrito
        assertAll(
                () -> assertEquals(cartId, cart.getCartId()),
                () -> assertEquals(total_price, cart.getTotal_price(), 0.001),
                () -> assertEquals(total_products, cart.getTotal_products(), 0.001),
                () -> assertEquals(3, cart.getItems().size())  // Verifica que hay 3 productos en total (2 de product1 y 1 de product2)
        );
    }

}