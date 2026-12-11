package org.example.controller;

import org.example.model.Polera;
import org.example.model.Pantalon;
import org.example.model.Poleron;

public class PrendasController {


    private InventarioController inventarioController;

    public PrendasController(InventarioController inventarioController) {
        this.inventarioController = inventarioController;
    }

    // registrar poleras
    public void registrarPolera(String nombre, String tela,
                                String institucion, String manga,
                                String cuello, int stockS, int stockM,
                                int stockL, int stockXL, int stock2XL) {

        Polera polera = new Polera(
                nombre, tela, institucion, manga, cuello
        );

        polera.setStockS(stockS);
        polera.setStockM(stockM);
        polera.setStockL(stockL);
        polera.setStockXL(stockXL);
        polera.setStock2XL(stock2XL);

        inventarioController.agregarPrenda(polera);
    }


    // registrar pantalones
    public void registrarPantalon(String nombre, String tela,
                                  String institucion, String corte,
                                  String cintura, int stockS, int stockM,
                                  int stockL, int stockXL, int stock2XL) {

        Pantalon pantalon = new Pantalon(
                nombre, tela, institucion, corte, cintura
        );

        pantalon.setStockS(stockS);
        pantalon.setStockM(stockM);
        pantalon.setStockL(stockL);
        pantalon.setStockXL(stockXL);
        pantalon.setStock2XL(stock2XL);

        inventarioController.agregarPrenda(pantalon);
    }



    // registrar polerones
    public void registrarPoleron(String nombre, String tela,
                                 String institucion, String cierre,
                                 String capucha, int stockS, int stockM,
                                 int stockL, int stockXL, int stock2XL) {

        Poleron poleron = new Poleron(
                nombre, tela, institucion, cierre, capucha
        );

        poleron.setStockS(stockS);
        poleron.setStockM(stockM);
        poleron.setStockL(stockL);
        poleron.setStockXL(stockXL);
        poleron.setStock2XL(stock2XL);

        inventarioController.agregarPrenda(poleron);
    }
}