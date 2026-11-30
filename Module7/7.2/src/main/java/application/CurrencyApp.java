package application;

import controller.CurrencyController;
import datasource.MariaDbConnection;
import javafx.application.Application;
import javafx.stage.Stage;
import view.CurrencyView;

public class CurrencyApp extends Application {

    @Override
    public void start(Stage stage) {
        CurrencyController controller = new CurrencyController();
        new CurrencyView(controller).show(stage);
    }

    @Override
    public void stop() {
        MariaDbConnection.terminate();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
