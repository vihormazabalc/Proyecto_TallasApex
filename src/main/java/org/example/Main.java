package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.control.TextInputDialog;
import java.io.IOException;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import org.example.model.DetalleTalla;
import javafx.scene.control.TableColumn;
import javafx.beans.property.SimpleStringProperty;
import org.example.model.Prenda;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.DoubleStringConverter;
import javafx.util.converter.IntegerStringConverter;
import org.example.controller.InventarioController;
import org.example.controller.PrendasController;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.TableCell;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import java.util.Locale;
import javafx.scene.control.ButtonType;
import org.example.model.Polera;
import org.example.model.Pantalon;
import org.example.model.Poleron;





public class Main extends Application {



    private static Stage escenario;

    private static final InventarioController inventarioController =
            new InventarioController();

    private static final PrendasController prendasController =
            new PrendasController(inventarioController);


    @Override
    public void start(Stage stage) {
        escenario = stage;
        escenario.setTitle("TallasApex");

        cambiarEscena("Inventario.fxml");

        escenario.show();
    }

    // Cargado y cambio de escenas
    public static void cambiarEscena(String nombreVista) {
        cambiarEscena(nombreVista, null);
    }

    private static void cambiarEscena(String nombreVista, Prenda prendaEnEdicion) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Main.class.getResource("/Views/" + nombreVista)
            );

            Parent vista = loader.load();
            Scene escena = new Scene(vista);

            configurarNavegacion(loader, nombreVista, prendaEnEdicion);

            escenario.setScene(escena);
            escenario.sizeToScene();

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(
                    "No se pudo cargar la vista: " + nombreVista, e
            );
        }
    }

    // botones de configuracion
    private static void configurarNavegacion(
            FXMLLoader loader, String nombreVista, Prenda prendaEnEdicion) {

        if (nombreVista.equals("Inventario.fxml")) {

            TableView<Prenda> tablaPrendas = (TableView<Prenda>)
                    loader.getNamespace().get("tablaPrendas");

            TextField txtBuscar = (TextField)
                    loader.getNamespace().get("txtBuscar");

            FilteredList<Prenda> prendasFiltradas =
                    new FilteredList<>(inventarioController.getInventario());

            SortedList<Prenda> prendasOrdenadas = new SortedList<>(prendasFiltradas);
            prendasOrdenadas.comparatorProperty().bind(tablaPrendas.comparatorProperty());
            tablaPrendas.setItems(prendasOrdenadas);

            txtBuscar.textProperty().addListener((observable, anterior, texto) -> {
                String busqueda = texto.trim().toLowerCase(Locale.ROOT);

                prendasFiltradas.setPredicate(prenda ->
                        busqueda.isEmpty()
                                || prenda.getCodigo().toLowerCase(Locale.ROOT).contains(busqueda)
                                || prenda.getInstitucion().toLowerCase(Locale.ROOT).contains(busqueda));
            });

            Button btnEditar = (Button) loader.getNamespace().get("btnEditar");

            btnEditar.disableProperty().bind(
                    tablaPrendas.getSelectionModel().selectedItemProperty().isNull());

            btnEditar.setOnAction(event -> {
                Prenda seleccionada = tablaPrendas.getSelectionModel().getSelectedItem();
                cambiarEscena("FormularioPrenda.fxml", seleccionada);
            });
            Button btnEliminar = (Button)
                    loader.getNamespace().get("btnEliminar");

            btnEliminar.setOnAction(event -> {
                Prenda seleccionada = tablaPrendas.getSelectionModel().getSelectedItem();

                if (seleccionada == null) {
                    new Alert(Alert.AlertType.WARNING, "Selecciona una prenda de la tabla.")
                            .showAndWait();
                    return;
                }

                Alert confirmacion = new Alert(
                        Alert.AlertType.CONFIRMATION,
                        "¿Eliminar la prenda " + seleccionada.getCodigo() + "?",
                        ButtonType.OK, ButtonType.CANCEL);

                if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
                    inventarioController.getInventario().remove(seleccionada);
                }
            });

            TableColumn<Prenda, String> colCodigo =
                    (TableColumn<Prenda, String>)
                            loader.getNamespace().get("colCodigo");

            colCodigo.setCellValueFactory(datos ->
                    new SimpleStringProperty(
                            datos.getValue().getCodigo()));

            TableColumn<Prenda, String> colTipo =
                    (TableColumn<Prenda, String>)
                            loader.getNamespace().get("colTipo");

            colTipo.setCellValueFactory(datos ->
                    new SimpleStringProperty(
                            datos.getValue().getClass().getSimpleName()));

            TableColumn<Prenda, String> colCliente =
                    (TableColumn<Prenda, String>)
                            loader.getNamespace().get("colCliente");

            colCliente.setCellValueFactory(datos ->
                    new SimpleStringProperty(
                            datos.getValue().getInstitucion()));
            TableColumn<Prenda, String> colEstado =
                    (TableColumn<Prenda, String>)
                            loader.getNamespace().get("colEstado");

            colEstado.setCellValueFactory(datos ->
                    new SimpleStringProperty(
                            datos.getValue().getEstado().name()));
            TableColumn<Prenda, Double> colValorCalculado =
                    (TableColumn<Prenda, Double>)
                            loader.getNamespace().get("colValorCalculado");

            colValorCalculado.setCellValueFactory(datos ->
                    new SimpleDoubleProperty(
                            datos.getValue().calcularValorTotal()).asObject());
            colValorCalculado.setCellFactory(columna ->
                    new TableCell<Prenda, Double>() {
                        @Override
                        protected void updateItem(Double valor, boolean empty) {
                            super.updateItem(valor, empty);

                            setText(empty || valor == null ? null :
                                    String.format(
                                            java.util.Locale.forLanguageTag("es-CL"),
                                            "$%,.0f", valor));
                        }
                    });
            Button btnRegistrar = (Button)
                    loader.getNamespace().get("btnRegistrar");

            if (btnRegistrar != null) {
                btnRegistrar.setOnAction(event ->
                        cambiarEscena("FormularioPrenda.fxml")
                );
            }
        }

        if (nombreVista.equals("FormularioPrenda.fxml")) {

            ComboBox<?> cmbTipo = (ComboBox<?>)
                    loader.getNamespace().get("cmbTipo");

            Label lblCaracteristica1 = (Label)
                    loader.getNamespace().get("lblCaracteristica1");

            Label lblCaracteristica2 = (Label)
                    loader.getNamespace().get("lblCaracteristica2");

            ComboBox<String> cmbCaracteristica1 = (ComboBox<String>)
                    loader.getNamespace().get("cmbCaracteristica1");

            ComboBox<String> cmbCaracteristica2 = (ComboBox<String>)
                    loader.getNamespace().get("cmbCaracteristica2");

            if (cmbTipo != null) {
                cmbTipo.setOnAction(event -> {
                    System.out.println(cmbTipo.getValue());

                    if ("Polera".equals(cmbTipo.getValue())) {
                        lblCaracteristica1.setText("Tipo de manga");
                        lblCaracteristica2.setText("Tipo de cuello");
                        cmbCaracteristica1.getItems().setAll(
                                "Manga corta", "Manga larga", "Sin mangas");

                        cmbCaracteristica2.getItems().setAll(
                                "Redondo", "En V", "Polo");

                    }
                    else if ("Pantalon".equals(cmbTipo.getValue())) {
                        lblCaracteristica1.setText("Tipo de corte");
                        lblCaracteristica2.setText("Tipo de cintura");
                        cmbCaracteristica1.getItems().setAll(
                                "Recto", "Ajustado", "Ancho");

                        cmbCaracteristica2.getItems().setAll(
                                "Elastica", "Fija");

                    }
                    else if ("Poleron".equals(cmbTipo.getValue())) {
                        lblCaracteristica1.setText("Tipo de cierre");
                        lblCaracteristica2.setText("Tipo de capucha");
                        cmbCaracteristica1.getItems().setAll(
                                "Con cierre", "Sin cierre");

                        cmbCaracteristica2.getItems().setAll(
                                "Con capucha", "Sin capucha");

                    }
                });
            }

            TextField txtnombre = (TextField)
                    loader.getNamespace().get("txtnombre");

            ComboBox<String> cmbCliente = (ComboBox<String>)
                    loader.getNamespace().get("cmbCliente");

            ComboBox<?> cmbTela = (ComboBox<?>)
                    loader.getNamespace().get("cmbTela");



            Button btnCancelar = (Button)
                    loader.getNamespace().get("btnCancelar");


            TableView<DetalleTalla> tablaTallas = (TableView<DetalleTalla>)
                    loader.getNamespace().get("tablaTallas");

            TableColumn<DetalleTalla, String> colTalla =
                    (TableColumn<DetalleTalla, String>)
                            loader.getNamespace().get("colTalla");

            colTalla.setCellValueFactory(datos ->
                    new SimpleStringProperty(datos.getValue().getTalla()));

            TableColumn<DetalleTalla, Double> colPrecio =
                    (TableColumn<DetalleTalla, Double>)
                            loader.getNamespace().get("colPrecio");

            colPrecio.setCellValueFactory(datos ->
                    new SimpleDoubleProperty(
                            datos.getValue().getPrecio()).asObject());

            TableColumn<DetalleTalla, Integer> colStock =
                    (TableColumn<DetalleTalla, Integer>)
                            loader.getNamespace().get("colStock");

            colStock.setCellValueFactory(datos ->
                    new SimpleIntegerProperty(
                            datos.getValue().getStock()).asObject());
            tablaTallas.setEditable(true);
            colTalla.setEditable(false);
            colPrecio.setEditable(true);
            colStock.setEditable(true);
            colTalla.setSortable(false);
            colPrecio.setSortable(false);
            colStock.setSortable(false);
            colPrecio.setCellFactory(
                    TextFieldTableCell.forTableColumn(
                            new DoubleStringConverter() {

                                @Override
                                public String toString(Double valor) {
                                    return valor == null ? "" :
                                            String.format(
                                                    java.util.Locale.forLanguageTag("es-CL"),
                                                    "$%,.0f", valor);
                                }

                                @Override
                                public Double fromString(String texto) {
                                    return super.fromString(
                                            texto.replace("$", "")
                                                    .replace(".", "")
                                                    .trim());
                                }
                            }));

            colPrecio.setOnEditCommit(event -> {
                event.getRowValue().setPrecio(event.getNewValue());
            });

            colStock.setCellFactory(
                    TextFieldTableCell.forTableColumn(
                            new IntegerStringConverter()));

            colStock.setOnEditCommit(event -> {
                event.getRowValue().setStock(event.getNewValue());
            });

            System.out.println(tablaTallas != null);

            for (String talla : Prenda.TALLAS) {
                tablaTallas.getItems().add(new DetalleTalla(talla, 0, 0));
            }

            if (prendaEnEdicion != null) {
                TextField txtCodigo = (TextField) loader.getNamespace().get("txtCodigo");
                txtCodigo.setText(prendaEnEdicion.getCodigo());
                txtnombre.setText(prendaEnEdicion.getNombre());
                cmbTipo.getSelectionModel().select(
                        cmbTipo.getItems().indexOf(prendaEnEdicion.getClass().getSimpleName()));

                cmbTipo.fireEvent(new javafx.event.ActionEvent());

                cmbTela.getSelectionModel().select(
                        cmbTela.getItems().indexOf(prendaEnEdicion.getTipoTela()));
                String clienteGuardado = prendaEnEdicion.getInstitucion();

                if (!cmbCliente.getItems().contains(clienteGuardado)) {
                    cmbCliente.getItems().add(clienteGuardado);
                }

                cmbCliente.getSelectionModel().select(
                        cmbCliente.getItems().indexOf(clienteGuardado));
                tablaTallas.getItems().clear();

                if (prendaEnEdicion instanceof Polera) {
                    Polera polera = (Polera) prendaEnEdicion;

                    cmbCaracteristica1.getSelectionModel().select(
                            cmbCaracteristica1.getItems().indexOf(polera.getTipoManga()));

                    cmbCaracteristica2.getSelectionModel().select(
                            cmbCaracteristica2.getItems().indexOf(polera.getTipoCuello()));
                }

                else if (prendaEnEdicion instanceof Pantalon) {
                    Pantalon pantalon = (Pantalon) prendaEnEdicion;

                    cmbCaracteristica1.getSelectionModel().select(
                            cmbCaracteristica1.getItems().indexOf(pantalon.getTipoCorte()));
                    cmbCaracteristica2.getSelectionModel().select(
                            cmbCaracteristica2.getItems().indexOf(pantalon.getTipoCintura()));
                } else if (prendaEnEdicion instanceof Poleron) {
                    Poleron poleron = (Poleron) prendaEnEdicion;

                    cmbCaracteristica1.getSelectionModel().select(
                            cmbCaracteristica1.getItems().indexOf(poleron.getTipoCierre()));
                    cmbCaracteristica2.getSelectionModel().select(
                            cmbCaracteristica2.getItems().indexOf(poleron.getTipoCapucha()));
                }

                for (DetalleTalla detalle : prendaEnEdicion.getDetallesTallas()) {
                    tablaTallas.getItems().add(new DetalleTalla(
                            detalle.getTalla(), detalle.getPrecio(), detalle.getStock()));
                }
            }

            Button btnGuardar = (Button)
                    loader.getNamespace().get("btnGuardar");

            if (btnGuardar != null) {
                btnGuardar.setOnAction(event -> {
                    if (txtnombre.getText().trim().isEmpty()) {
                        Alert alerta = new Alert(Alert.AlertType.WARNING);
                        alerta.setTitle("Datos incompletos");
                        alerta.setHeaderText(null);
                        alerta.setContentText("Ingrese el nombre de la prenda.");
                        alerta.showAndWait();
                        return;
                    }
                    if (cmbTipo.getValue() == null ||
                            cmbCliente.getValue() == null ||
                            cmbTela.getValue() == null ||
                            cmbCaracteristica1.getValue() == null ||
                            cmbCaracteristica2.getValue() == null) {

                        Alert alerta = new Alert(Alert.AlertType.WARNING);
                        alerta.setTitle("Datos incompletos");
                        alerta.setHeaderText(null);
                        alerta.setContentText("Complete todos los campos del formulario.");
                        alerta.showAndWait();
                        return;
                    }
                    for (DetalleTalla detalle : tablaTallas.getItems()) {
                        if (detalle.getPrecio() < 0 ||
                                detalle.getStock() < 0 ||
                                (detalle.getStock() > 0 && detalle.getPrecio() == 0)) {

                            Alert alerta = new Alert(Alert.AlertType.WARNING);
                            alerta.setTitle("Datos incorrectos");
                            alerta.setHeaderText(null);
                            alerta.setContentText(
                                    "Revise el precio y stock de la talla "
                                            + detalle.getTalla());

                            alerta.showAndWait();
                            return;
                        }
                    }
                    String nombre = txtnombre.getText().trim();
                    String tipo = cmbTipo.getValue().toString();
                    String tela = cmbTela.getValue().toString();
                    String institucion = cmbCliente.getValue();
                    String caracteristica1 = cmbCaracteristica1.getValue();
                    String caracteristica2 = cmbCaracteristica2.getValue();

                    List<DetalleTalla> detalles = new ArrayList<>();
                    Map<String, Integer> stockPorTalla = new HashMap<>();

                    for (DetalleTalla fila : tablaTallas.getItems()) {
                        detalles.add(new DetalleTalla(
                                fila.getTalla(), fila.getPrecio(), fila.getStock()));
                        stockPorTalla.put(fila.getTalla(), fila.getStock());
                    }

                    int stockS = stockPorTalla.getOrDefault("S", 0);
                    int stockM = stockPorTalla.getOrDefault("M", 0);
                    int stockL = stockPorTalla.getOrDefault("L", 0);
                    int stockXL = stockPorTalla.getOrDefault("XL", 0);
                    int stock2XL = stockPorTalla.getOrDefault("2XL", 0);
                    if (prendaEnEdicion != null) {
                        prendaEnEdicion.setNombre(nombre);
                        prendaEnEdicion.setInstitucion(institucion);
                        prendaEnEdicion.setTipoTela(tela);

                        if (prendaEnEdicion instanceof Polera) {
                            Polera polera = (Polera) prendaEnEdicion;
                            polera.setTipoManga(caracteristica1);
                            polera.setTipoCuello(caracteristica2);
                            polera.setStockS(stockS);
                            polera.setStockM(stockM);
                            polera.setStockL(stockL);
                            polera.setStockXL(stockXL);
                            polera.setStock2XL(stock2XL);
                        } else if (prendaEnEdicion instanceof Pantalon) {
                            Pantalon pantalon = (Pantalon) prendaEnEdicion;
                            pantalon.setTipoCorte(caracteristica1);
                            pantalon.setTipoCintura(caracteristica2);
                            pantalon.setStockS(stockS);
                            pantalon.setStockM(stockM);
                            pantalon.setStockL(stockL);
                            pantalon.setStockXL(stockXL);
                            pantalon.setStock2XL(stock2XL);
                        } else if (prendaEnEdicion instanceof Poleron) {
                            Poleron poleron = (Poleron) prendaEnEdicion;
                            poleron.setTipoCierre(caracteristica1);
                            poleron.setTipoCapucha(caracteristica2);
                            poleron.setStockS(stockS);
                            poleron.setStockM(stockM);
                            poleron.setStockL(stockL);
                            poleron.setStockXL(stockXL);
                            poleron.setStock2XL(stock2XL);
                        }

                        prendaEnEdicion.setDetallesTallas(detalles);
                        cambiarEscena("Inventario.fxml");
                        return;
                    }
                    switch (tipo) {
                        case "Polera":
                            prendasController.registrarPolera(nombre, tela, institucion,
                                    caracteristica1, caracteristica2,
                                    stockS, stockM, stockL, stockXL, stock2XL, detalles);
                            break;
                        case "Pantalon":
                            prendasController.registrarPantalon(nombre, tela, institucion,
                                    caracteristica1, caracteristica2,
                                    stockS, stockM, stockL, stockXL, stock2XL, detalles);
                            break;
                        case "Poleron":
                            prendasController.registrarPoleron(nombre, tela, institucion,
                                    caracteristica1, caracteristica2,
                                    stockS, stockM, stockL, stockXL, stock2XL, detalles);
                            break;
                        default:
                            new Alert(Alert.AlertType.WARNING, "Seleccione un tipo de prenda válido.")
                                    .showAndWait();
                            return;
                    }

                    cambiarEscena("Inventario.fxml");
                });
            }

            if (btnCancelar != null) {
                btnCancelar.setOnAction(event ->
                        cambiarEscena("Inventario.fxml")
                );
            } // Configuracion del boton Nuevo Cliente
            Button btnNuevoCliente = (Button)
                    loader.getNamespace().get("btnNuevoCliente");

            if (btnNuevoCliente != null) {
                btnNuevoCliente.setOnAction(event -> {
                    System.out.println("Nuevo Cliente presionado");

                    TextInputDialog dialogo = new TextInputDialog();
                    dialogo.setTitle("Nuevo Cliente");
                    dialogo.setHeaderText("Registro de cliente");
                    dialogo.setContentText("Nombre del cliente:");
                    dialogo.showAndWait().ifPresent(nombre -> {
                        if (!nombre.trim().isEmpty()) {
                            cmbCliente.getItems().add(nombre.trim());
                            cmbCliente.setValue(nombre.trim());
                        }
                    });
                    });
            }
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}
