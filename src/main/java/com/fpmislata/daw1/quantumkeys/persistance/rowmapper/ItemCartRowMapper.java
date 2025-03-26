package com.fpmislata.daw1.quantumkeys.persistance.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.fpmislata.daw1.quantumkeys.domain.entity.ItemCart;

public class ItemCartRowMapper {
    public ItemCart mapRow(ResultSet resultSet) throws SQLException {
        ItemCart itemCart = new ItemCart();
        itemCart.setIdItemCarro(resultSet.getInt("id_item_carro"));
        itemCart.setIdProduct(resultSet.getInt("id_product"));
        itemCart.setCantidad(resultSet.getInt("cantidad"));
        return itemCart;
    }
}
