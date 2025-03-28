package com.fpmislata.daw1.quantumkeys.persistance.repository;

import com.fpmislata.daw1.quantumkeys.domain.entity.ItemCart;

public interface ItemCartRepository {
    ItemCart findById(int id);
}
