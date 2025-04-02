package com.fpmislata.daw1.quantumkeys.unit.domain.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;
import com.fpmislata.daw1.quantumkeys.domain.entity.ItemCart;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;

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

        Product product1 = new Product(); // OriginalPrice, DiscountedPrice
        Product product2 = new Product(); // OriginalPrice igual que DiscountedPrice

        // Crear items con los productos y cantidades
        ItemCart item1 = new ItemCart();  // 2 unidades de product1
        ItemCart item2 = new ItemCart();  // 1 unidad de product2

        // Crear una lista de items
        List<ItemCart> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);

        // Act: Crear el carrito con items y los valores totales

        Cart cart = new Cart();

        // Assert: Verificar los valores del carrito
        assertAll(
                () -> assertEquals(cartId, cart.getCartId()),
                () -> assertEquals(total_price, cart.getTotal_price(), 0.001),
                () -> assertEquals(total_products, cart.getTotal_products(), 0.001),
                () -> assertEquals(3, cart.getItems().size())  // Verifica que hay 3 productos en total (2 de product1 y 1 de product2)
        );
    }

}