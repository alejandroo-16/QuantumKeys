package com.fpmislata.daw1.quantumkeys.service;

import com.fpmislata.daw1.quantumkeys.entity.Cart;

public interface CartService {
    void verTotalPrecio(Cart carrito);
    void verTotalProducto(Cart carrito);
}
