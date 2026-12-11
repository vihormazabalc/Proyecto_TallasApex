package org.example.model;

import org.example.interfaces.GestionableStock;

public class Poleron extends Prenda implements GestionableStock {

    // atributos
    private String tipoCierre;
    private String tipoCapucha;

    // stock por cada talla
    private int stockS;
    private int stockM;
    private int stockL;
    private int stockXL;
    private int stock2XL;



    public Poleron(String nombre, String tipoTela, String institucion,
                   String tipoCierre, String tipoCapucha) {

        super(nombre, "S", 1, tipoTela, 0, institucion);

        this.tipoCierre = tipoCierre;
        this.tipoCapucha = tipoCapucha;

        this.stockS = 0;
        this.stockM = 0;
        this.stockL = 0;
        this.stockXL = 0;
        this.stock2XL = 0;
    }



    public String getTipoCierre() {
        return tipoCierre;
    }

    public void setTipoCierre(String tipoCierre) {
        this.tipoCierre = tipoCierre;
    }

    public String getTipoCapucha() {
        return tipoCapucha;
    }

    public void setTipoCapucha(String tipoCapucha) {
        this.tipoCapucha = tipoCapucha;
    }

    // Stock por talla
    public void setStockS(int stockS) {
        this.stockS = stockS;
    }

    public void setStockM(int stockM) {
        this.stockM = stockM;
    }

    public void setStockL(int stockL) {
        this.stockL = stockL;
    }

    public void setStockXL(int stockXL) {
        this.stockXL = stockXL;
    }

    public void setStock2XL(int stock2XL) {
        this.stock2XL = stock2XL;
    }




    // calculo del stock total
    public int calcularStockTotal() {
        return stockS + stockM + stockL + stockXL + stock2XL;
    }

    // calculo del precio con 5% adicional
    public double calcularPrecioConfeccion(double precioTalla) {
        return precioTalla * 1.05;
    }


    @Override
    public void aumentarStock(int cantidad) {
        if (cantidad > 0) {
            stockS += cantidad;
        }
    }

    @Override
    public void disminuirStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        }

        if (calcularStockTotal() >= cantidad) {
            stockS -= cantidad;
        } else {
            throw new IllegalArgumentException("No hay stock suficiente.");
        }
    }
}
