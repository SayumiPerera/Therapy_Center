package lk.ijse.therapy_center;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.stage.Stage;
import lk.ijse.therapy_center.bo.BOFactory;
import lk.ijse.therapy_center.bo.custom.UserBO;
import lk.ijse.therapy_center.config.FactoryConfiguration;
import org.hibernate.annotations.Parent;

import java.io.IOException;
import java.util.Objects;

public class App extends Application {

    UserBO userBO = BOFactory.getBoFactory().getBO(BOFactory.BOTypes.USER);

    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) {

        try {

            FactoryConfiguration.getInstance().getSession();
            userBO.initializeDefaultUsers();
            FXMLLoader loader = new FXMLLoader(App.class.getResource("login.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

