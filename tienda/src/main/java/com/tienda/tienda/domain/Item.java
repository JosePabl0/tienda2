package com.tienda.tienda.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    // Referencia a la entidad Producto (ya cargada de la BD)
    private Producto producto;

    // Cantidad deseada por el usuario
    private int cantidad;
    private BigDecimal precioHistorico;

    public Item() {
    }

    public Item(Producto producto, int cantidad, BigDecimal precioHistorico) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioHistorico = precioHistorico;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioHistorico() {
        return precioHistorico;
    }

    public void setPrecioHistorico(BigDecimal precioHistorico) {
        this.precioHistorico = precioHistorico;
    }

    // Método para calcular el subtotal
    public BigDecimal getSubTotal() {
        return producto.getPrecio().multiply(new BigDecimal(cantidad));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item item)) return false;
        return cantidad == item.cantidad
                && Objects.equals(producto, item.producto)
                && Objects.equals(precioHistorico, item.precioHistorico);
    }

    @Override
    public int hashCode() {
        return Objects.hash(producto, cantidad, precioHistorico);
    }

    @Override
    public String toString() {
        return "Item{" +
                "producto=" + producto +
                ", cantidad=" + cantidad +
                ", precioHistorico=" + precioHistorico +
                '}';
    }
}