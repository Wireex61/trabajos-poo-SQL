package pe.edu.upeu.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    // Instancia única y volátil para asegurar visibilidad entre hilos
    private static volatile DatabaseConnection instance;
    private Connection connection;
    private static final String URL = "jdbc:sqlite:data/padron_db";

    // Constructor privado para evitar instanciación externa
    public DatabaseConnection() {
        try {
            // Cargar el driver (opcional en versiones modernas de JDBC)
            Class.forName("org.sqlite.JDBC");
            this.connection = DriverManager.getConnection(URL);

            // Configuración optimizada para SQLite 3.49
            try (Statement stmt = this.connection.createStatement()) {
                stmt.execute("PRAGMA journal_mode=WAL;"); // Modo Write-Ahead Logging
                stmt.execute("PRAGMA foreign_keys=ON;");  // Activar integridad referencial
            }

            System.out.println("Conexión establecida con padron_db.");
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Error al conectar con SQLite: " + e.getMessage());
        }
    }

    // Método global de acceso con Double-Checked Locking
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                instance = null;
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}