package org.example.model;

public class DetalleTalla {

    private String talla;
    private double precio;
    private int stock;

    public DetalleTalla(String talla, double precio, int stock) {
        this.talla = talla;
        this.precio = precio;
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }
}
