package com.fpmislata.daw1.quantumkeys.domain.entity;

public class ItemCart {
    private Product producto;
    private int idItemCarro;
    private int idProduct;
    private int cantidad;

    public ItemCart() {
    }

    public ItemCart(Product producto, int idItemCarro, int idProduct, int cantidad) {
        this.producto = producto;
        this.idItemCarro = idItemCarro;
        this.idProduct = idProduct;
        this.cantidad = cantidad;
    }

    public Product getProducto() {
        return producto;
    }

    public void setProducto(Product producto) {
        this.producto = producto;
    }

    public int getIdItemCarro() {
        return idItemCarro;
    }

    public void setIdItemCarro(int idItemCarro) {
        this.idItemCarro = idItemCarro;
    }

    public int getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(int idProduct) {
        this.idProduct = idProduct;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "ItemCart{" +
                "producto=" + producto +
                ", idItemCarro=" + idItemCarro +
                ", idProduct=" + idProduct +
                ", cantidad=" + cantidad +
                '}';
    }
}
