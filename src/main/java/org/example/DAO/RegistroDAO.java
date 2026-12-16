package org.example.DAO;

import org.example.model.Prenda;
import org.example.model.TallaDetalles;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegistroDAO {

    // registrar prendas
    public void registrar(Prenda prenda, String tipoPrenda,
                          String caracteristica1, String caracteristica2)
            throws SQLException {

        int stockTotal = 0;

        for (TallaDetalles talla : prenda.getDetallesTalla()) {
            stockTotal += talla.getStock();
        }

        prenda.actualizarEstadoPorStock(stockTotal);

        String sql = "INSERT INTO prenda " +
                "(codigo, nombre, tipo_prenda, tipo_tela, caracteristica1, caracteristica2, codigo_cliente, estado) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        String sqlTalla = "INSERT INTO talla_prenda " +
                "(codigo_prenda, talla, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion_BD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {

                PreparedStatement ps = conexion.prepareStatement(sql);

                ps.setString(1, prenda.getCodigo());
                ps.setString(2, prenda.getNombre());
                ps.setString(3, tipoPrenda);
                ps.setString(4, prenda.getTipoTela());
                ps.setString(5, caracteristica1);
                ps.setString(6, caracteristica2);
                ps.setString(7, prenda.getCliente().getCodigo());
                ps.setString(8, prenda.getEstado());

                ps.executeUpdate();

                PreparedStatement psTalla = conexion.prepareStatement(sqlTalla);

                for (TallaDetalles talla : prenda.getDetallesTalla()) {

                    psTalla.setString(1, prenda.getCodigo());
                    psTalla.setString(2, talla.getTalla());
                    psTalla.setDouble(3, talla.getPrecio());
                    psTalla.setInt(4, talla.getStock());

                    psTalla.addBatch();
                }

                psTalla.executeBatch();

                conexion.commit();

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }
        }
    }


    // editar prendas
    public void editar(Prenda prenda, String tipo,
                       String caracteristica1, String caracteristica2)
            throws SQLException {

        String sql = "UPDATE prenda SET " +
                "nombre = ?, " +
                "tipo_prenda = ?, " +
                "tipo_tela = ?, " +
                "caracteristica1 = ?, " +
                "caracteristica2 = ?, " +
                "codigo_cliente = ?, " +
                "estado = ? " +
                "WHERE codigo = ?";

        String eliminarTallas =
                "DELETE FROM talla_prenda WHERE codigo_prenda = ?";

        String insertarTalla = "INSERT INTO talla_prenda " +
                "(codigo_prenda, talla, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion_BD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {

                PreparedStatement ps = conexion.prepareStatement(sql);

                ps.setString(1, prenda.getNombre());
                ps.setString(2, tipo);
                ps.setString(3, prenda.getTipoTela());
                ps.setString(4, caracteristica1);
                ps.setString(5, caracteristica2);
                ps.setString(6, prenda.getCliente().getCodigo());
                ps.setString(7, prenda.getEstado());
                ps.setString(8, prenda.getCodigo());

                ps.executeUpdate();

                PreparedStatement psEliminar =
                        conexion.prepareStatement(eliminarTallas);

                psEliminar.setString(1, prenda.getCodigo());
                psEliminar.executeUpdate();

                PreparedStatement psTalla =
                        conexion.prepareStatement(insertarTalla);

                for (TallaDetalles talla : prenda.getDetallesTalla()) {

                    psTalla.setString(1, prenda.getCodigo());
                    psTalla.setString(2, talla.getTalla());
                    psTalla.setDouble(3, talla.getPrecio());
                    psTalla.setInt(4, talla.getStock());

                    psTalla.addBatch();
                }

                psTalla.executeBatch();

                conexion.commit();

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }
        }
    }


    // eliminar prendas
    public void eliminar(String codigo) throws SQLException {

        String sqlTallas =
                "DELETE FROM talla_prenda WHERE codigo_prenda = ?";

        String sqlPrenda =
                "DELETE FROM prenda WHERE codigo = ?";

        try (Connection conexion = Conexion_BD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {

                PreparedStatement psTallas =
                        conexion.prepareStatement(sqlTallas);

                psTallas.setString(1, codigo);
                psTallas.executeUpdate();

                PreparedStatement psPrenda =
                        conexion.prepareStatement(sqlPrenda);

                psPrenda.setString(1, codigo);
                psPrenda.executeUpdate();

                conexion.commit();

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }
        }
    }
}
