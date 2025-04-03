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

    @ParameterizedTest(name = "Cart::constructor - cartId={0}, totalPrice={1}, totalProducts={2}") 
    @CsvSource({
            "1, 100.0, 5.0",
            "2, 250.0, 10.0",
            "3, 0.0, 0.0",
            "4, 99.99, 1.0"
    })
    @DisplayName("Test del constructor de Cart con cesta Vacia")

    public void testCartConstructor(int cartId, double totalPrice, double totalProducts) {
 
        List<ItemCart> items = new ArrayList<>();
        Cart cart = new Cart(items, cartId, totalPrice, totalProducts);

        assertAll (
                () -> assertEquals(cartId, cart.getCartId()),
                () -> assertEquals(totalPrice, cart.getTotalPrice(), 0.001),
                () -> assertEquals(totalProducts, cart.getTotalProducts(), 0.001)
        );
    }

    @ParameterizedTest(name = "Cart::constructor - cartId={0}, totalPrice={1}, totalProducts={2}")
    @CsvSource({
            "1, 1500.0, 99.0",
            "2, 0.0, 100.0",
            "3, 10.0, 3.0",
            "4, 199.99, 4.0"
    })
    @DisplayName("Test del constructor de Cart con productos y cantidades")
    
    public void testCartWithProducts(int cartId, double totalPrice, double totalProducts) {

        Product product1 = new Product(); 
        Product product2 = new Product(); 
        Cart cart1=new Cart();
        Cart cart2=new Cart();

        
        ItemCart item1 = new ItemCart(product1, cart1, totalProducts);  
        ItemCart item2 = new ItemCart(product2, cart2, totalProducts);  

        
        List<ItemCart> items = new ArrayList<>();
        items.add(item1);
        items.add(item2);


        Cart cart = new Cart(items, cartId, totalPrice, totalProducts);
        
        assertAll(
                () -> assertEquals(cartId, cart.getCartId()),
                () -> assertEquals(totalPrice, cart.getTotalPrice(), 0.001),
                () -> assertEquals(totalProducts, cart.getTotalProducts(), 0.001),
                () -> assertEquals(2, cart.getItems().size())  
        );
    }

}