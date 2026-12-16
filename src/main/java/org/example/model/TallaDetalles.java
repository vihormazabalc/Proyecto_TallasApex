package org.example.model;

public class TallaDetalles {

    private String talla;
    private double precio;
    private int stock;

    public TallaDetalles(String talla, double precio, int stock) {
        this.talla = talla;
        this.precio = precio;
        this.stock = stock;
    }

    public String getTalla() {
        return talla;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }
}