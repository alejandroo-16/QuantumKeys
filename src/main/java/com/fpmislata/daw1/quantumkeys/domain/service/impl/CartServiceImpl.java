package com.fpmislata.daw1.quantumkeys.domain.service.impl;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;
import com.fpmislata.daw1.quantumkeys.domain.entity.Product;
import com.fpmislata.daw1.quantumkeys.domain.service.CartService;

import java.util.List;

public class CartServiceImpl implements CartService {
    @Override
    public void verTotalPrecio(Cart carrito) {

        List<Product> productos = obtenerProductosDelCarrito(carrito);

        if (carrito == null) {
            System.out.println("El carrito está vacío.");
            return;
        }

        double totalPrecio = 0;

        for (Product producto : productos) {
            if (producto.getDiscountedPrice() > 0) {
                totalPrecio += producto.getDiscountedPrice();
            } else {
                totalPrecio += producto.getOriginalPrice();
            }
        }

        carrito.setTotal_price(totalPrecio);
        System.out.println("Total del carrito: $" + totalPrecio);

    }

    @Override
    public void verTotalProducto(Cart carrito) {
        List<Product> productos = obtenerProductosDelCarrito(carrito);
        int totalProductos = 0;

        if (carrito == null) {
            System.out.println("El carrito está vacío.");
            return;
        }

        for (Product producto : productos) {
            totalProductos += 1;
        }
        carrito.setTotal_products(totalProductos);
        System.out.println("Total de productos en el carrito: " + totalProductos);
    }
}
