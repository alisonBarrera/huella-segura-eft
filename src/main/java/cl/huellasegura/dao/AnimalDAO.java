package cl.huellasegura.dao;

import cl.huellasegura.model.Animal;
import java.sql.SQLException;
import java.util.List;

public interface AnimalDAO {
    void insertar(Animal animal) throws SQLException;
    List<Animal> listarTodos() throws SQLException;
    void actualizar(Animal animal) throws SQLException;
    void eliminar(int id) throws SQLException;
}
