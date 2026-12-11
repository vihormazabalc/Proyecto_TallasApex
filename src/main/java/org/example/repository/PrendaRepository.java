package org.example.repository;

import java.util.List;
import org.example.DAO.PrendaDAO;
import org.example.model.Prenda;

public class PrendaRepository {

    private PrendaDAO dao;

    public PrendaRepository(PrendaDAO dao) {
        this.dao = dao;
    }

    public List<Prenda> listar() {
        return dao.listar();
    }

    public void registrar(Prenda prenda) {
        dao.registrar(prenda);
    }

    public void editar(Prenda prenda) {
        dao.editar(prenda);
    }

    public void eliminar(String codigo) {
        dao.eliminar(codigo);
    }
}
