package pe.edu.upeu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX; // Importación para los estilos
import pe.edu.upeu.config.DatabaseConnection;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        try {
            // 1. Cargamos el archivo FXML
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/main_vehiculo.fxml"));

            if (fxmlLoader.getLocation() == null) {
                System.err.println("¡ERROR: No se encontró el archivo FXML en /view/main_vehiculo.fxml!");
                return;
            }

            Parent root = fxmlLoader.load();

            // 2. Creamos la escena con el tamaño que ya definiste
            Scene scene = new Scene(root, 900, 600);

            // 3. Agregamos BootstrapFX (Esto hará que tus botones se vean profesionales)
            scene.getStylesheets().add(BootstrapFX.bootstrapFXStylesheet());

            // 4. Configuración final de la ventana
            stage.setTitle("Padrón de Vehículos Robados - Gestión");
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            System.err.println("Error al cargar la interfaz: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Importante: launch llama internamente al metodo start
        launch(args);

    }
}
