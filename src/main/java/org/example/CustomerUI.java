package org.example;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

public class CustomerUI {
    public VBox getView() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f0f4f8;");

        Label title = new Label("Customers");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#2c3e50"));


        HBox nameRow  = makeRow("Name:",  new TextField());
        HBox phoneRow = makeRow("Phone:", new TextField());
        HBox emailRow = makeRow("Email:", new TextField());


        TextField nameF  = (TextField) nameRow.getChildren().get(1);
        TextField phoneF = (TextField) phoneRow.getChildren().get(1);
        TextField emailF = (TextField) emailRow.getChildren().get(1);

        nameF.setPromptText("Full name...");
        phoneF.setPromptText("Phone number...");
        emailF.setPromptText("Email address...");

        Button saveBtn = new Button("Save Customer");
        saveBtn.setStyle(
                "-fx-background-color: #8e44ad; -fx-text-fill: white;" +
                        "-fx-font-size: 13px; -fx-padding: 8 20 8 20;" +
                        "-fx-border-radius: 5; -fx-background-radius: 5;"
        );

        saveBtn.setOnAction(e -> {
            String name  = nameF.getText().trim();
            String phone = phoneF.getText().trim();
            String email = emailF.getText().trim();
            if (name.isEmpty()) { showAlert("Name is required."); return; }


            DataStore.customers.add(name + "|" + phone + "|" + email);
            nameF.clear(); phoneF.clear(); emailF.clear();
            showAlert("Customer '" + name + "' saved!");
        });

        Separator sep = new Separator();
        Label regTitle = new Label("Registered Customers");
        regTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        HBox regRow = new HBox(10);
        Label regLabel = new Label("Registered:");
        regLabel.setPrefWidth(100);
        ComboBox<String> custCombo = new ComboBox<>();
        custCombo.setPrefWidth(250);
        custCombo.setOnShowing(e -> {
            custCombo.getItems().clear();
            for (String c : DataStore.customers) {
                // Customer stored as "Name|Phone|Email" — show only Name
                custCombo.getItems().add(c.split("\\|")[0]);
            }
        });
        regRow.getChildren().addAll(regLabel, custCombo);

        Button removeBtn = new Button("Remove Customer");
        removeBtn.setStyle(
                "-fx-background-color: #e74c3c; -fx-text-fill: white;" +
                        "-fx-font-size: 13px; -fx-padding: 8 20 8 20;" +
                        "-fx-border-radius: 5; -fx-background-radius: 5;"
        );

        removeBtn.setOnAction(e -> {
            String selected = custCombo.getValue();
            if (selected == null) { showAlert("Select a customer."); return; }

            DataStore.customers.removeIf(c -> c.startsWith(selected + "|"));
            custCombo.getItems().remove(selected);
            custCombo.setValue(null);
            showAlert("Customer '" + selected + "' removed.");
        });

        root.getChildren().addAll(
                title, new Separator(),
                nameRow, phoneRow, emailRow, saveBtn,
                sep, regTitle, regRow, removeBtn
        );
        return root;
    }


    private HBox makeRow(String labelText, TextField field) {
        HBox row = new HBox(10);
        Label lbl = new Label(labelText);
        lbl.setPrefWidth(100);
        lbl.setFont(Font.font("Arial", 13));
        field.setPrefWidth(250);
        row.getChildren().addAll(lbl, field);
        return row;
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null); a.setContentText(msg); a.showAndWait();
    }
}

