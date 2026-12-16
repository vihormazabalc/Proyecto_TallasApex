
package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;

import org.example.DAO.RegistroDAO;
import org.example.DAO.InventarioDAO;
import org.example.Main;

import org.example.model.Prenda;
import org.example.model.TallaDetalles;
import org.example.model.Polera;
import org.example.model.Pantalon;
import org.example.model.Poleron;
import org.example.model.Cliente;

import java.util.List;

public class StockController {

    @FXML private TableView<Prenda> tablaPrendas;

    @FXML private TableColumn<Prenda, String> columnaNombre;
    @FXML private TableColumn<Prenda, String> columnaTipo;
    @FXML private TableColumn<Prenda, Integer> columnaStock;
    @FXML private TableColumn<Prenda, String> columnaCliente;
    @FXML private TableColumn<Prenda, String> columnaEstado;

    @FXML private TextField textoBuscar;

    private final InventarioDAO inventarioDAO = new InventarioDAO();

    @FXML
    public void initialize() {

        // Columna nombre
        columnaNombre.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getNombre())
        );

        // Columna tipo
        columnaTipo.setCellValueFactory(data -> {

            Prenda prenda = data.getValue();

            String tipo = "Desconocido";

            if (prenda instanceof Polera) {
                tipo = "Polera";
            } else if (prenda instanceof Pantalon) {
                tipo = "Pantalon";
            } else if (prenda instanceof Poleron) {
                tipo = "Poleron";
            }

            return new SimpleStringProperty(tipo);
        });

        // Columna stock total
        columnaStock.setCellValueFactory(data -> {

            Prenda prenda = data.getValue();

            int stockTotal = 0;

            for (TallaDetalles detalle : prenda.getDetallesTalla()) {
                stockTotal += detalle.getStock();
            }

            return new SimpleIntegerProperty(stockTotal).asObject();
        });

        // Columna cliente
        columnaCliente.setCellValueFactory(data -> {

            Cliente cliente = data.getValue().getCliente();

            String nombreCliente = cliente != null
                    ? cliente.getNombre()
                    : "Sin cliente";

            return new SimpleStringProperty(nombreCliente);
        });

        // Columna estado
        columnaEstado.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getEstado())
        );

        // Cargar inventario
        cargarInventario();

        // Buscador
        textoBuscar.textProperty().addListener(
                (observable, anterior, nuevo) ->
                        filtrarInventario(nuevo)
        );

    }

    // Cargar prendas desde la base de datos
    private void cargarInventario() {

        try {

            List<Prenda> lista = inventarioDAO.listarPrendas();

            tablaPrendas.setItems(
                    FXCollections.observableArrayList(lista)
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Buscar por nombre o cliente
    private void filtrarInventario(String texto) {

        if (texto == null || texto.trim().isEmpty()) {
            cargarInventario();
            return;
        }

        String busqueda = texto.toLowerCase().trim();

        List<Prenda> lista = inventarioDAO.listarPrendas();

        ObservableList<Prenda> filtradas =
                FXCollections.observableArrayList();

        for (Prenda prenda : lista) {

            String nombre = prenda.getNombre() != null
                    ? prenda.getNombre().toLowerCase()
                    : "";

            String cliente = "";

            if (prenda.getCliente() != null
                    && prenda.getCliente().getNombre() != null) {

                cliente = prenda.getCliente().getNombre().toLowerCase();
            }

            if (nombre.contains(busqueda)
                    || cliente.contains(busqueda)) {

                filtradas.add(prenda);
            }
        }

        tablaPrendas.setItems(filtradas);
    }


    public Prenda getPrendaSeleccionada() {
        return tablaPrendas.getSelectionModel().getSelectedItem();
    }

    public void editarSeleccionada() {

        Prenda seleccionada = getPrendaSeleccionada();

        if (seleccionada == null) {
            return;
        }

        FormularioController.setPrendaEditar(seleccionada);

        Main.cambiarEscena("FormularioPrenda.fxml");
    }

    public void eliminarSeleccionada() {

        Prenda seleccionada = getPrendaSeleccionada();

        if (seleccionada == null) {
            return;
        }

        try {
            new RegistroDAO().eliminar(seleccionada.getCodigo());
            cargarInventario();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
