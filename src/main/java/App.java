import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        URL fxmlUrl = App.class.getResource("/view/principal-view.fxml");
        if (fxmlUrl == null) {
            throw new IllegalStateException("No se encontró /view/principal-view.fxml en resources.");
        }

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Scene scene = new Scene(loader.load());
        stage.setTitle("MemoriaAustral1880 — Archivo Histórico y Memoria Indígena");
        stage.setScene(scene);
        stage.show();
    }
}
