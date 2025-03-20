package com.fpmislata.daw1.quantumkeys.domain.entity;

public class ItemCarro {
    private int idItemCarro;
    private int cantidad;

    public ItemCarro(int idItemCarro, int cantidad) {
        this.idItemCarro = idItemCarro;
        this.cantidad = cantidad;
    }

    public ItemCarro(){

    }

    public int getIdItemCarro() {
        return idItemCarro;
    }

    public void setIdItemCarro(int idItemCarro) {
        this.idItemCarro = idItemCarro;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "ItemCarro{" +
                "idItemCarro=" + idItemCarro +
                ", cantidad=" + cantidad +
                '}';
    }
}
