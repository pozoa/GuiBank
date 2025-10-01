package application;



import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Clase principal de la aplicación JavaFX.
 * NOTA: Para que este código funcione, debes configurar tu proyecto
 * con las dependencias de JavaFX. (e.g., usando Maven o Gradle).
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. Crear un Componente (Nodo)
        Button helloButton = new Button("¡Hola! Interfaz Básica");
        
        // Opcional: Agregar una acción simple al botón
        helloButton.setOnAction(event -> {
            System.out.println("Botón presionado.");
        });

        // 2. Crear un Contenedor (Layout)
        // Usamos VBox para centrar el botón fácilmente
        VBox root = new VBox(20); // 20px de espaciado
        root.setAlignment(Pos.CENTER);
        root.getChildren().add(helloButton);
        
        // Opcional: Para aplicar estilos futuros
        // root.getStylesheets().add(getClass().getResource("maqueta.css").toExternalForm()); 
        
        // 3. Crear la Escena (Scene)
        // La escena debe ser lo suficientemente grande para llenar la ventana
        Scene scene = new Scene(root, 800, 600); // 800x600 es un tamaño inicial, no importa mucho.

        // 4. Configurar el Escenario (Stage)
        primaryStage.setTitle("Ventana Básica JavaFX");
        
        // Establecer la ventana a pantalla completa (maximizado)
        // Esta es la clave para que ocupe todo el screen
        primaryStage.setMaximized(true);
        
        // Al usar setMaximized(true), la ventana conserva la barra de título
        // con los controles de minimizar y cerrar por defecto.

        // 5. Mostrar la GUI
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Este método lanza la aplicación JavaFX
        launch(args);
    }
}