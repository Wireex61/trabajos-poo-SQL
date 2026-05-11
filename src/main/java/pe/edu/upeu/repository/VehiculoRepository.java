package pe.edu.upeu.repository;

import pe.edu.upeu.config.DatabaseConnection;
import pe.edu.upeu.enums.EstadoCaso;
import pe.edu.upeu.model.Vehiculo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoRepository {

    private static VehiculoRepository instance;
    private final Connection con;

    // Constructor privado: obtenemos la conexión del Singleton de configuración
    private VehiculoRepository() {
        this.con = DatabaseConnection.getInstance().getConnection();
        crearTablaSiNoExiste();
    }

    public static synchronized VehiculoRepository getInstance() {
        if (instance == null) {
            instance = new VehiculoRepository();
        }
        return instance;
    }

    private void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS vehiculos (" +
                "placa TEXT PRIMARY KEY, " +
                "marca TEXT, " +
                "modelo TEXT, " +
                "denuncia TEXT, " +
                "estado TEXT)";
        try (Statement stmt = con.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error al crear tabla: " + e.getMessage());
        }
    }

    // CREATE: Guardar en la base de datos
    public void save(Vehiculo v) {
        String sql = "INSERT INTO vehiculos (placa, marca, modelo, denuncia, estado) VALUES (?,?,?,?,?)";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, v.getPlaca());
            pstmt.setString(2, v.getMarca());
            pstmt.setString(3, v.getModelo());
            pstmt.setString(4, v.getDenuncia());
            pstmt.setString(5, v.getEstado().name());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }

    // READ: Obtener todos los registros
    public List<Vehiculo> findAll() {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Vehiculo v = new Vehiculo(
                        rs.getString("placa"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("denuncia"),
                        EstadoCaso.valueOf(rs.getString("estado"))
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // UPDATE: Actualizar por placa (más seguro que por índice en SQL)
    public void update(Vehiculo v, String placa) {
        String sql = "UPDATE vehiculos SET marca=?, modelo=?, denuncia=?, estado=? WHERE placa=?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, v.getMarca());
            pstmt.setString(2, v.getModelo());
            pstmt.setString(3, v.getDenuncia());
            pstmt.setString(4, v.getEstado().name());
            pstmt.setString(5, v.getPlaca());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE: Eliminar por placa
    public void delete(String placa) {
        String sql = "DELETE FROM vehiculos WHERE placa = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, placa);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }

    // Cargar datos de prueba iniciales
    public void cargarDatos() {
        if (findAll().isEmpty()) {
            save(new Vehiculo("ABC-123", "Toyota", "Yaris", "DEN-001", EstadoCaso.EN_INVESTIGACION));
            save(new Vehiculo("xyz-789", "Nissan", "Frontier", "DEN-002", EstadoCaso.RECUPERADO));
            save(new Vehiculo("WQH-456", "Hyundai", "Elantra", "DEN-003", EstadoCaso.CERRADO));
            System.out.println("Datos de prueba cargados.");
        }
    }
}