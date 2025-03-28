package com.fpmislata.daw1.quantumkeys.persistance.repository;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;

public interface CartRepository {
    void showTotalPrice(Cart cart);
    void showTotalProducts(Cart cart);
}
