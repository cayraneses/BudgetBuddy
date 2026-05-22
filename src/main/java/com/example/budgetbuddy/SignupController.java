package com.example.budgetbuddy;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SignupController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void handleSignup() {

        try {

            Connection conn = Database.connect();

            String sql =
                    "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            String username =
                    usernameField.getText();

            String password =
                    passwordField.getText();

            // HASH PASSWORD
            String hashedPassword =
                    Passwordutil.hashPassword(password);

            pst.setString(1, username);

            pst.setString(2, hashedPassword);

            pst.executeUpdate();

            Alert alert =
                    new Alert(Alert.AlertType.INFORMATION);

            alert.setContentText("Account Created!");

            alert.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void openLogin() {

        try {

            Parent root =
                    FXMLLoader.load(
                            getClass().getResource("/login.fxml")
                    );

            Stage stage =
                    (Stage) usernameField
                            .getScene()
                            .getWindow();

            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}