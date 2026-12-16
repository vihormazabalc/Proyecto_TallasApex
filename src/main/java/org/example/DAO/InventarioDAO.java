
package org.example.DAO;

import org.example.model.Prenda;
import org.example.model.Polera;
import org.example.model.Pantalon;
import org.example.model.Poleron;
import org.example.model.Cliente;
import org.example.model.TallaDetalles;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InventarioDAO {

    public List<Prenda> listarPrendas() {

        Map<String, Prenda> prendas = new LinkedHashMap<>();

        String sql =

                "SELECT p.codigo, p.nombre, p.tipo_prenda, " +
                        "p.tipo_tela, p.caracteristica1, p.caracteristica2, " +
                        "p.estado AS estado, " +
                        "c.codigo AS codigo_cliente, c.nombre AS nombre_cliente, " +
                        "c.tipo_cliente, c.direccion, c.telefono, " +
                        "t.talla, t.precio, t.stock " +
                        "FROM prenda p " +
                        "LEFT JOIN cliente c ON p.codigo_cliente = c.codigo " +
                        "LEFT JOIN talla_prenda t ON p.codigo = t.codigo_prenda " +
                        "ORDER BY p.nombre";
        try (Connection conexion = Conexion_BD.obtenerConexion()) {
            ResultSet columnas = conexion.getMetaData()
                    .getColumns(null, null, "prenda", "estado");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        try (Connection conexion = Conexion_BD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                String codigo = resultado.getString("codigo");

                Prenda prenda = prendas.get(codigo);

                if (prenda == null) {

                    String nombre = resultado.getString("nombre");
                    String tipo = resultado.getString("tipo_prenda");
                    String tela = resultado.getString("tipo_tela");
                    String caracteristica1 = resultado.getString("caracteristica1");
                    String caracteristica2 = resultado.getString("caracteristica2");

                    switch (tipo) {

                        case "Polera":
                            prenda = new Polera(
                                    nombre, tela, "Independiente",
                                    caracteristica1, caracteristica2
                            );
                            break;

                        case "Pantalon":
                            prenda = new Pantalon(
                                    nombre, tela, "Independiente",
                                    caracteristica1, caracteristica2
                            );
                            break;

                        case "Poleron":
                            prenda = new Poleron(
                                    nombre, tela, "Independiente",
                                    caracteristica1, caracteristica2
                            );
                            break;

                        default:
                            System.out.println("Tipo de prenda desconocido: " + tipo);
                            continue;
                    }

                    prenda.setCodigo(codigo);

                    // Cargar estado
                    prenda.setEstado(resultado.getString("estado"));

                    // Cargar cliente
                    String codigoCliente = resultado.getString("codigo_cliente");

                    if (codigoCliente != null) {

                        Cliente cliente = new Cliente(
                                resultado.getString("nombre_cliente"),
                                resultado.getString("tipo_cliente"),
                                resultado.getString("direccion"),
                                resultado.getString("telefono")
                        );

                        cliente.setCodigo(codigoCliente);
                        prenda.setCliente(cliente);
                    }

                    prendas.put(codigo, prenda);
                }

                // Agregar tallas, precios y stock
                String talla = resultado.getString("talla");

                if (talla != null) {

                    TallaDetalles detalle = new TallaDetalles(
                            talla,
                            resultado.getDouble("precio"),
                            resultado.getInt("stock")
                    );

                    prenda.agregarDetalleTalla(detalle);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Error al cargar el inventario: " + e.getMessage(), e
            );
        }

        return new ArrayList<>(prendas.values());
    }
}