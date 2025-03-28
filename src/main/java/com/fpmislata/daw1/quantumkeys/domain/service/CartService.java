package com.fpmislata.daw1.quantumkeys.domain.service;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;

public interface CartService {
    void showTotalPrice(Cart cart);
    void showTotalProducts(Cart cart);
}
