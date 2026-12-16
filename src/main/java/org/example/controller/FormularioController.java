package org.example.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.DAO.RegistroDAO;
import org.example.DAO.ClienteDAO;
import org.example.model.Prenda;
import org.example.model.Cliente;
import org.example.model.Polera;
import org.example.model.Pantalon;
import org.example.model.Poleron;
import org.example.model.TallaDetalles;
import org.example.Main;

public class FormularioController {

    @FXML private ComboBox<String> cambioTipo;
    @FXML private ComboBox<String> cambioTela;
    @FXML private ComboBox<String> cambioCaracteristica1;
    @FXML private ComboBox<String> cambioCaracteristica2;
    @FXML private ComboBox<String> cambioTalla;
    @FXML private ComboBox<Cliente> cambioCliente;
    @FXML private ComboBox<String> cambioEstado;
    @FXML private Label labelCaracteristica1;
    @FXML private Label labelCaracteristica2;
    @FXML private Label labelEstado;
    @FXML private TextField textoNombre;
    @FXML private TextField textoPrecio;
    @FXML private TextField textoStock;
    @FXML private TableView<TallaStock> tablaTallas;
    @FXML private TableColumn<TallaStock, String> columnaTalla;
    @FXML private TableColumn<TallaStock, Double> columnaPrecio;
    @FXML private TableColumn<TallaStock, Integer> columnaStock;

    // registrar prenda
    // editar prenda
    private static Prenda prendaEditar = null;

    private final ObservableList<TallaStock> tallas =
            FXCollections.observableArrayList();

    public static void setPrendaEditar(Prenda prenda) {
        prendaEditar = prenda;
    }

    public static Prenda getPrendaEditar() {
        return prendaEditar;
    }

    @FXML
    public void initialize() {

        cambioTipo.setItems(FXCollections.observableArrayList(
                "Polera", "Pantalon", "Poleron"
        ));

        cambioTela.setItems(FXCollections.observableArrayList(
                Prenda.tipos_tela
        ));

        cambioTalla.setItems(FXCollections.observableArrayList(
                "S", "M", "L", "XL", "2XL"
        ));

        columnaTalla.setCellValueFactory(
                new PropertyValueFactory<>("talla"));

        columnaPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precio"));

        columnaStock.setCellValueFactory(
                new PropertyValueFactory<>("stock"));

        // limpiar las tallas anteriores
        tallas.clear();

        tablaTallas.setItems(tallas);

        tablaTallas.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionada) -> {
                    if (seleccionada != null) {
                        cambioTalla.setValue(seleccionada.getTalla());
                        textoPrecio.setText(String.valueOf(seleccionada.getPrecio()));
                        textoStock.setText(String.valueOf(seleccionada.getStock()));
                    }
                }
        );

        cambioTipo.setOnAction(event -> actualizarCaracteristicas());

        cargarClientes();

        // si existe una prenda seleccionada, cargar sus datos.
        // si no existe, el formulario queda vacio.
        if (prendaEditar != null) {
            cargarDatosPrenda(prendaEditar);
        }
    }

    @FXML
    private void agregarTalla() {

        String talla = cambioTalla.getValue();
        String precioTexto = textoPrecio.getText().trim();
        String stockTexto = textoStock.getText().trim();

        if (talla == null || precioTexto.isEmpty()
                || stockTexto.isEmpty()) {


            return;
        }

        try {

            double precio = Double.parseDouble(precioTexto);
            int stock = Integer.parseInt(stockTexto);

            if (precio <= 0 || stock < 0) {


                return;
            }

            for (TallaStock item : tallas) {

                if (item.getTalla().equals(talla)) {


                    return;
                }
            }

            tallas.add(new TallaStock(talla, precio, stock));

            cambioTalla.setValue(null);
            textoPrecio.clear();
            textoStock.clear();

        } catch (NumberFormatException e) {
            return;
        }
    }

    @FXML
    private void guardarPrenda() {

        String nombre = textoNombre.getText() == null
                ? "" : textoNombre.getText().trim();

        String tipo = cambioTipo.getValue();
        String tela = cambioTela.getValue();

        String caracteristica1 = cambioCaracteristica1.getValue();
        String caracteristica2 = cambioCaracteristica2.getValue();

        Cliente cliente = cambioCliente.getValue();

        if (nombre.isEmpty() || tipo == null || tela == null
                || caracteristica1 == null || caracteristica2 == null
                || cliente == null || tallas.isEmpty()) {


            return;
        }

        try {

            Prenda prenda;

            String institucion = cliente.getTipoCliente();

            switch (tipo) {

                case "Polera":
                    prenda = new Polera(
                            nombre, tela, institucion,
                            caracteristica1, caracteristica2
                    );
                    break;

                case "Pantalon":
                    prenda = new Pantalon(
                            nombre, tela, institucion,
                            caracteristica1, caracteristica2
                    );
                    break;

                case "Poleron":
                    prenda = new Poleron(
                            nombre, tela, institucion,
                            caracteristica1, caracteristica2
                    );
                    break;

                default:
                    return;
            }

            prenda.setCliente(cliente);

            if (prendaEditar != null) {
                prenda.setEstado(cambioEstado.getValue());
            } else {
                prenda.setEstado("Registrada");
            }

            for (TallaStock talla : tallas) {

                prenda.agregarDetalleTalla(
                        new TallaDetalles(
                                talla.getTalla(),
                                talla.getPrecio(),
                                talla.getStock()
                        )
                );
            }

            RegistroDAO dao = new RegistroDAO();

            // guardar referencia
            Prenda original = prendaEditar;

            if (original != null) {

                // edicion
                prenda.setCodigo(original.getCodigo());

                prenda.setEstado(cambioEstado.getValue());

                dao.editar(
                        prenda,
                        tipo,
                        caracteristica1,
                        caracteristica2
                );


            } else {

                // registro
                dao.registrar(
                        prenda,
                        tipo,
                        caracteristica1,
                        caracteristica2
                );

            }

            // limpiar formulario
            prendaEditar = null;
            tallas.clear();

            // volver al inventario
            Main.cambiarEscena("Inventario.fxml");

        } catch (Exception e) {


            e.printStackTrace();
        }
    }

    private void cargarClientes() {

        try {

            ClienteDAO clienteDAO = new ClienteDAO();

            cambioCliente.setItems(
                    FXCollections.observableArrayList(
                            clienteDAO.listar()
                    )
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        // estado
        boolean editando = prendaEditar != null;

        cambioEstado.setItems(FXCollections.observableArrayList(
                "Activa", "Descontinuada"
        ));

        cambioEstado.setVisible(editando);
        cambioEstado.setManaged(editando);

        labelEstado.setVisible(editando);
        labelEstado.setManaged(editando);
    }

    private void actualizarCaracteristicas() {

        String tipo = cambioTipo.getValue();

        if (tipo == null) {
            return;
        }

        if (tipo.equals("Polera")) {

            labelCaracteristica1.setText("Tipo de manga");
            labelCaracteristica2.setText("Tipo de cuello");

            cambioCaracteristica1.setItems(
                    FXCollections.observableArrayList(
                            "Corta", "Larga", "Sin mangas"
                    )
            );

            cambioCaracteristica2.setItems(
                    FXCollections.observableArrayList(
                            "Redondo", "En V", "Polo"
                    )
            );

        } else if (tipo.equals("Pantalon")) {

            labelCaracteristica1.setText("Tipo de corte");
            labelCaracteristica2.setText("Tipo de cintura");

            cambioCaracteristica1.setItems(
                    FXCollections.observableArrayList(
                            "Recto", "Slim", "Ancho"
                    )
            );

            cambioCaracteristica2.setItems(
                    FXCollections.observableArrayList(
                            "Normal", "Elasticada"
                    )
            );

        } else if (tipo.equals("Poleron")) {

            labelCaracteristica1.setText("Tipo de cierre");
            labelCaracteristica2.setText("Tipo de capucha");

            cambioCaracteristica1.setItems(
                    FXCollections.observableArrayList(
                            "Con cierre", "Sin cierre"
                    )
            );

            cambioCaracteristica2.setItems(
                    FXCollections.observableArrayList(
                            "Con capucha", "Sin capucha"
                    )
            );
        }

        cambioCaracteristica1.setValue(null);
        cambioCaracteristica2.setValue(null);
    }

    private void cargarDatosPrenda(Prenda prenda) {

        textoNombre.setText(prenda.getNombre());

        cambioTela.setValue(prenda.getTipoTela());

        String tipo = "";
        String caracteristica1 = "";
        String caracteristica2 = "";

        if (prenda instanceof Polera) {

            Polera p = (Polera) prenda;

            tipo = "Polera";
            caracteristica1 = p.getTipoManga();
            caracteristica2 = p.getTipoCuello();

        } else if (prenda instanceof Pantalon) {

            Pantalon p = (Pantalon) prenda;

            tipo = "Pantalon";
            caracteristica1 = p.getTipoCorte();
            caracteristica2 = p.getTipoCintura();

        } else if (prenda instanceof Poleron) {

            Poleron p = (Poleron) prenda;

            tipo = "Poleron";
            caracteristica1 = p.getTipoCierre();
            caracteristica2 = p.getTipoCapucha();
        }

        cambioTipo.setValue(tipo);

        // cargar las opciones del tipo seleccionado.
        actualizarCaracteristicas();

        cambioCaracteristica1.setValue(caracteristica1);
        cambioCaracteristica2.setValue(caracteristica2);

        // seleccionar cliente
        if (prenda.getCliente() != null) {

            String codigoCliente =
                    prenda.getCliente().getCodigo();

            for (Cliente cliente : cambioCliente.getItems()) {

                if (cliente.getCodigo().equals(codigoCliente)) {

                    cambioCliente.setValue(cliente);
                    break;
                }
            }

            // cargar el estado actual.
            if ("Descontinuada".equals(prenda.getEstado())) {
                cambioEstado.setValue("Descontinuada");
            } else {
                cambioEstado.setValue("Activa");
            }
        }

        // cargar las tallas existentes.
        tallas.clear();

        for (TallaDetalles detalle : prenda.getDetallesTalla()) {

            tallas.add(
                    new TallaStock(
                            detalle.getTalla(),
                            detalle.getPrecio(),
                            detalle.getStock()
                    )
            );
        }
    }

    public static class TallaStock {

        private String talla;
        private double precio;
        private int stock;

        public TallaStock(String talla, double precio, int stock) {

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

    @FXML
    private void modificarTalla() {

        TallaStock seleccionada =
                tablaTallas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            return;
        }

        try {
            String talla = cambioTalla.getValue();
            double precio = Double.parseDouble(textoPrecio.getText());
            int stock = Integer.parseInt(textoStock.getText());

            if (talla == null || precio <= 0 || stock < 0) {
                return;
            }

            for (TallaStock item : tallas) {
                if (item != seleccionada && item.getTalla().equals(talla)) {
                    return;
                }
            }

            int indice = tallas.indexOf(seleccionada);

            tallas.set(indice, new TallaStock(talla, precio, stock));

            tablaTallas.getSelectionModel().clearSelection();

            cambioTalla.setValue(null);
            textoPrecio.clear();
            textoStock.clear();

        } catch (NumberFormatException e) {
            return;
        }
    }

    @FXML
    private void eliminarTalla() {

        TallaStock seleccionada =
                tablaTallas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            return;
        }

        tallas.remove(seleccionada);

        cambioTalla.setValue(null);
        textoPrecio.clear();
        textoStock.clear();
    }
}
