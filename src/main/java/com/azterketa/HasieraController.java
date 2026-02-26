package com.azterketa;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class HasieraController {

    @FXML
    private TextField izenaField;
    @FXML
    private TextField adinaField;
    @FXML
    private TextField postaField;

    @FXML
    private void sartuBotoiaSakatu(ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("panela.fxml"));
            Parent root = loader.load();

            PanelaController controller = loader.getController();
            controller.datuakKargatu(izenaField.getText());

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 400, 300));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
