package daw.tema8;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Esta es la clase principal, la que arranca la aplicación.
// Tiene que extender de Application para que JavaFX la pueda lanzar.
// El nombre Ejemplo1 lo dejo así porque es el que viene en el build.gradle.kts.
public class Ejemplo1 extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Cargo el FXML que está en la carpeta resources, en el mismo paquete que esta clase.
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ventana.fxml"));
        Parent raiz = loader.load();

        Scene escena = new Scene(raiz);

        stage.setTitle("Lista de Videojuegos");
        stage.setScene(escena);
        stage.setResizable(false); // así nadie cambia el tamaño y me descuadra todo
        stage.show();
    }

    // El main de toda la vida. Solo llama a launch que es el método de Application
    // que internamente acaba llamando a start().
    public static void main(String[] args) {
        launch(args);
    }
}
