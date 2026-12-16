package org.example.DAO;

import org.example.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // registro de clientes
    public void registrar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO cliente " +
                "(codigo, nombre, tipo_cliente, direccion, telefono) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion_BD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, cliente.getCodigo());
            consulta.setString(2, cliente.getNombre());
            consulta.setString(3, cliente.getTipoCliente());
            consulta.setString(4, cliente.getDireccion());
            consulta.setString(5, cliente.getTelefono());

            consulta.executeUpdate();
        }
    }

    // listado de clientes
    public List<Cliente> listar() throws SQLException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection conexion = Conexion_BD.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                Cliente cliente = new Cliente(
                        resultado.getString("nombre"),
                        resultado.getString("tipo_cliente"),
                        resultado.getString("direccion"),
                        resultado.getString("telefono")
                );

                cliente.setCodigo(resultado.getString("codigo"));

                clientes.add(cliente);
            }
        }

        return clientes;
    }
}
