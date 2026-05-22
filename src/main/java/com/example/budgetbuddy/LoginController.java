package com.example.budgetbuddy;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void handleLogin() {

        String username = usernameField.getText();

        String password = passwordField.getText();

        try {

            Connection conn = Database.connect();

            // CHECK USERNAME ONLY
            String sql =
                    "SELECT * FROM users WHERE username=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, username);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                // GET HASHED PASSWORD
                String storedHash =
                        rs.getString("password");

                // VERIFY PASSWORD
                boolean isMatch =
                        Passwordutil.verifyPassword(
                                password,
                                storedHash
                        );

                if (isMatch) {

                    FXMLLoader loader =
                            new FXMLLoader(
                                    getClass().getResource(
                                            "/Dashboard.fxml"
                                    )
                            );

                    Parent root = loader.load();

                    Stage stage =
                            (Stage) usernameField
                                    .getScene()
                                    .getWindow();

                    stage.setScene(new Scene(root));

                } else {

                    Alert alert =
                            new Alert(Alert.AlertType.ERROR);

                    alert.setContentText("Wrong Password");

                    alert.show();
                }

            } else {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setContentText("User Not Found");

                alert.show();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void openSignup() {

        try {

            Parent root =
                    FXMLLoader.load(
                            getClass().getResource(
                                    "/Signup.fxml"
                            )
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