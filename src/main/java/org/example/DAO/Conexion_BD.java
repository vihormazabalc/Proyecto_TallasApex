package org.example.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion_BD {

    //demo_personas es el nombre de la base de datos.
    //Por ahora esa corriendo en localhost
    private static String url =
            "jdbc:mysql://localhost:3306/tallas_apex";

    private static String usuario = "root";

    private static String contrasena = "";

    /*
     * Abre y devuelve una conexión con MySQL.
     */
    public static Connection obtenerConexion()
            throws SQLException {

        return DriverManager.getConnection(
                url,
                usuario,
                contrasena
        );
    }
}