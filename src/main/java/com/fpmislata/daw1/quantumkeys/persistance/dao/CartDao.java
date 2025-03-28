package com.fpmislata.daw1.quantumkeys.persistance.dao;

import com.fpmislata.daw1.quantumkeys.domain.entity.Cart;

public interface CartDao {
    void showTotalPrice(Cart cart);
    void showTotalProducts(Cart cart);
}
