package org.example;
import java.util.List;
import org.example.model.Prenda;

public interface PrendaDAO {

    List<Prenda> listar();
    void registrar(Prenda prenda);
    void editar(Prenda prenda);
    void eliminar(String codigo);

}
