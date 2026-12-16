package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.controller.FormularioController;
import org.example.controller.StockController;

import java.io.IOException;


public class Main extends Application {



    private static Stage escenario;

    @Override
    public void start(Stage stage) {
        escenario = stage;
        escenario.setTitle("TallasApex");

        cambiarEscena("Inventario.fxml");

        escenario.show();
    }

    // cargado y cambio de escenas
    public static void cambiarEscena(String nombreVista) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    Main.class.getResource("/Views/" + nombreVista)
            );

            Parent vista = loader.load();
            Scene escena = new Scene(vista);

            configurarNavegacion(loader, nombreVista);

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
            FXMLLoader loader, String nombreVista) {

        if (nombreVista.equals("Inventario.fxml")) {

            Button botonRegistrar = (Button)
                    loader.getNamespace().get("botonRegistrar");


            if (botonRegistrar != null) {

                botonRegistrar.setOnAction(event -> {

                    // Limpiar cualquier edición anterior
                    FormularioController.setPrendaEditar(null);

                    // Abrir formulario vacío
                    cambiarEscena("FormularioPrenda.fxml");
                });
            }


            StockController controlador =
                    loader.getController();

            Button botonEditar = (Button)
                    loader.getNamespace().get("botonEditar");

            Button botonEliminar = (Button)
                    loader.getNamespace().get("botonEliminar");

            if (botonEditar != null) {
                botonEditar.setOnAction(event ->
                        controlador.editarSeleccionada()
                );
            }

            if (botonEliminar != null) {
                botonEliminar.setOnAction(event ->
                        controlador.eliminarSeleccionada()
                );
            }
        }

        if (nombreVista.equals("FormularioPrenda.fxml")) {

            Button botonCancelar = (Button)
                    loader.getNamespace().get("botonCancelar");

            if (botonCancelar != null) {
                botonCancelar.setOnAction(event ->
                        cambiarEscena("Inventario.fxml")
                );
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
