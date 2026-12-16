package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.model.Prenda;
import org.example.model.Polera;
import org.example.model.Pantalon;
import org.example.model.Poleron;

public class InventarioController {


    // lista de las prendas
    private static ObservableList<Prenda> inventario =
            FXCollections.observableArrayList();



    // agregar prendas
    public void agregarPrenda(Prenda prenda) {
        inventario.add(prenda);
    }


    // obtener el inventario
    public ObservableList<Prenda> getInventario() {
        return inventario;
    }


    // calculo del stock del inventario
    public int calcularStockTotal() {

        int total = 0;

        for (Prenda prenda : inventario) {

            if (prenda instanceof Polera) {
                total += ((Polera) prenda).calcularStockTotal();
            }

            else if (prenda instanceof Pantalon) {
                total += ((Pantalon) prenda).calcularStockTotal();
            }

            else if (prenda instanceof Poleron) {
                total += ((Poleron) prenda).calcularStockTotal();
            }
        }
        return total;
    }
}