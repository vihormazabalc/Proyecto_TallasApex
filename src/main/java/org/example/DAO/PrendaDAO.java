package org.example.DAO;

import org.example.model.Prenda;

import java.util.List;

public interface PrendaDAO {

    List<Prenda> listar();
    void registrar(Prenda prenda);
    void editar(Prenda prenda);
    void eliminar(String codigo);


}
