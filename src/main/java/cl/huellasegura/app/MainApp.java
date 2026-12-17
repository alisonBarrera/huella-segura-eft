package cl.huellasegura.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/huellasegura/view/main-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Huella Segura - GestiÃ³n de Refugio de Mascotas");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
