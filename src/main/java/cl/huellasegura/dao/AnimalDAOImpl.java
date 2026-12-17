package cl.huellasegura.dao;

import cl.huellasegura.database.DatabaseConnection;
import cl.huellasegura.model.Animal;
import cl.huellasegura.model.Gato;
import cl.huellasegura.model.Perro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAOImpl implements AnimalDAO {

    @Override
    public void insertar(Animal animal) throws SQLException {
        String sql = """
                INSERT INTO mascotas
                (especie, nombre, edad_meses, fecha_ingreso, estado_salud, estado_adopcion,
                 tamano, requiere_paseo, es_indoor, esterilizado)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, animal);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Animal> listarTodos() throws SQLException {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM mascotas ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearResultSet(rs));
            }
        }
        return lista;
    }

    @Override
    public void actualizar(Animal animal) throws SQLException {
        String sql = """
                UPDATE mascotas
                SET especie = ?, nombre = ?, edad_meses = ?, fecha_ingreso = ?,
                    estado_salud = ?, estado_adopcion = ?,
                    tamano = ?, requiere_paseo = ?, es_indoor = ?, esterilizado = ?
                WHERE id = ?
                """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, animal);
            ps.setInt(11, animal.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM mascotas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private void cargarParametros(PreparedStatement ps, Animal animal) throws SQLException {
        ps.setString(1, animal.getEspecie());
        ps.setString(2, animal.getNombre());
        ps.setInt(3, animal.getEdadMeses());
        ps.setDate(4, Date.valueOf(animal.getFechaIngreso()));
        ps.setString(5, animal.getEstadoSalud());
        ps.setString(6, animal.getEstadoAdopcion());

        if (animal instanceof Perro perro) {
            ps.setString(7, perro.getTamano());
            ps.setInt(8, perro.isRequierePaseoDiario() ? 1 : 0);
            ps.setNull(9, Types.NUMERIC);
            ps.setNull(10, Types.NUMERIC);
        } else if (animal instanceof Gato gato) {
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.NUMERIC);
            ps.setInt(9, gato.isEsIndoor() ? 1 : 0);
            ps.setInt(10, gato.isEsterilizado() ? 1 : 0);
        }
    }

    private Animal mapearResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String especie = rs.getString("especie");
        String nombre = rs.getString("nombre");
        int edadMeses = rs.getInt("edad_meses");
        var fechaIngreso = rs.getDate("fecha_ingreso").toLocalDate();
        String estadoSalud = rs.getString("estado_salud");
        String estadoAdopcion = rs.getString("estado_adopcion");

        if ("PERRO".equalsIgnoreCase(especie)) {
            return new Perro(id, nombre, edadMeses, fechaIngreso, estadoSalud, estadoAdopcion,
                    rs.getString("tamano"), rs.getInt("requiere_paseo") == 1);
        } else {
            return new Gato(id, nombre, edadMeses, fechaIngreso, estadoSalud, estadoAdopcion,
                    rs.getInt("es_indoor") == 1, rs.getInt("esterilizado") == 1);
        }
    }
}
