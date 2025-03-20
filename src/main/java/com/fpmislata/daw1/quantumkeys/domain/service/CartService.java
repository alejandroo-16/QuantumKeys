package com.fpmislata.daw1.quantumkeys.domain.service;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;

public interface CartService {
    void verTotalPrecio(Cart carrito);
    void verTotalProducto(Cart carrito);
}
