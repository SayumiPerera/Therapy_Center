package lk.ijse.therapy_center.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lk.ijse.therapy_center.bo.BOFactory;
import lk.ijse.therapy_center.bo.custom.UserBO;
import lk.ijse.therapy_center.entity.User;
import lk.ijse.therapy_center.util.PasswordUtil;

import java.io.IOException;
import java.net.URL;

public class LoginController {

    @FXML
    private AnchorPane root;

    @FXML
    private TextField  TxtUserName;

    @FXML
    private PasswordField TxtPassword;

    @FXML
    private Button BtnSignIn;

    private final UserBO userBO = (UserBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.USER);

    // Login

    @FXML
    void BtnSignInOnAction(ActionEvent event) {
        try {
            String username = TxtUserName.getText().trim();
            String password = TxtPassword.getText();

            if (username.isEmpty() || password.isEmpty()) {
                showAlert(Alert.AlertType.WARNING,
                        "Validation Error", "Please enter username and password.");
                return;
            }

            User user = userBO.searchUserByEmail(username);
            if (user == null) {
                showAlert(Alert.AlertType.ERROR,
                        "Login Failed", "User not found.");
                return;
            }

            if (!PasswordUtil.verifyPassword(password, user.getPassword())) {
                showAlert(Alert.AlertType.ERROR,
                        "Login Failed", "Incorrect password.");
                TxtPassword.clear();
                TxtPassword.requestFocus();
                return;
            }

            loadDashboard(user);

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR,
                    "System Error", "Something went wrong: " + e.getMessage());
        }
    }

    // Enter key navigation

    @FXML
    void txtUsername(ActionEvent event) {
        TxtPassword.requestFocus();
    }

    @FXML
    void txtPassword(ActionEvent event) {
        BtnSignInOnAction(event);
    }

    private void loadDashboard(User user) throws IOException {
        System.out.println(getClass().getResource("mainLayout.fxml"));
        URL url = getClass().getResource("/lk/ijse/therapy_center/mainLayout.fxml");
        System.out.println("URL = " + url);

        if (url == null) {
            throw new RuntimeException("mainLayout.fxml not found");
        }

        FXMLLoader loader = new FXMLLoader(url);
        Parent rootNode = loader.load();

        MainLayoutController controller = loader.getController();
        controller.setLoggedInUser(user);

        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootNode));
        stage.setTitle("Mental Health Therapy Center");
        stage.centerOnScreen();
        stage.show();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}