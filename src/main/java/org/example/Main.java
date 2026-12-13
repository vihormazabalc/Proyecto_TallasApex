package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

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

            Button btnRegistrar = (Button)
                    loader.getNamespace().get("btnRegistrar");

            if (btnRegistrar != null) {
                btnRegistrar.setOnAction(event ->
                        cambiarEscena("FormularioPrenda.fxml")
                );
            }
        }

        if (nombreVista.equals("FormularioPrenda.fxml")) {

            Button btnCancelar = (Button)
                    loader.getNamespace().get("btnCancelar");

            if (btnCancelar != null) {
                btnCancelar.setOnAction(event ->
                        cambiarEscena("Inventario.fxml")
                );
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
