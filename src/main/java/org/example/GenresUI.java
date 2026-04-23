package org.example;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class GenresUI {
    public VBox getView() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-backgroud-color: #f0f4f8;");

        Label title = new Label("Genres");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#2c3e50"));

        Separator sep = new Separator();

        Label addLabel = new Label("Add New Genre");
        addLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        addLabel.setTextFill(Color.web("#34495e"));

        HBox nameRow = new HBox(10);
        Label nameLabel = new Label("Name:");
        nameLabel.setPrefWidth(100);
        nameLabel.setFont(Font.font("Arial", 13));

        TextField nameField = new TextField();
        nameField.setPromptText("Enter genre name...");
        nameField.setPrefWidth(250);
        nameField.setStyle("-fx-border-radius:5; -fx-background-radius:5;");

        nameRow.getChildren().addAll(nameLabel, nameField);

        Button saveBtn = getButton(nameField);

        Separator sep2 = new Separator();

        Label removeLabel = new Label("Remove a Genre");
        removeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        removeLabel.setTextFill(Color.web("#34495e"));

        HBox regRow = new HBox(10);
        Label regLabel = new Label("Registered:");
        regLabel.setPrefWidth(100);
        regLabel.setFont(Font.font("Arial", 13));


        ComboBox<String> genreCombo = new ComboBox<>();
        genreCombo.setPrefWidth(250);
        genreCombo.setPromptText("Select a genre...");


        genreCombo.setOnShowing(e -> {
            genreCombo.getItems().setAll(DataStore.genres);
        });

        regRow.getChildren().addAll(regLabel, genreCombo);

        Button removeBtn = new Button("Remove Genre");
        removeBtn.setStyle(
                "-fx-background-color: #e74c3c;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-padding: 8 20 8 20;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-radius: 5;"
        );

        removeBtn.setOnAction(e -> {
            String selected = genreCombo.getValue();
            if (selected == null) {
                showAlert("Please select a genre to remove.");
                return;
            }
            DataStore.genres.remove(selected);
            genreCombo.getItems().remove(selected);
            genreCombo.setValue(null); // clear selection
            showAlert("Genre '" + selected + "' removed.");
        });


        root.getChildren().addAll(
                title, sep,
                addLabel, nameRow, saveBtn,
                sep2,
                removeLabel, regRow, removeBtn
        );

        return root;
         }

    private Button getButton(TextField nameField) {
        Button saveBtn = new Button("Save Genre");
        saveBtn.setStyle(
                "-fx-background-color: #2980b9;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 13px;" +
                        "-fx-padding: 8 20 8 20;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-radius: 5;"
        );

        saveBtn.setOnAction(e -> {
            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                showAlert("Please enter a genre name.");
                return; // stop here — do not save
            }

            if (DataStore.genres.contains(name)) {
                showAlert("Genre already exists.");
                return;
            }

            DataStore.genres.add(name);
            nameField.clear();
            showAlert("Genre '" + name + "' saved!");
        });
        return saveBtn;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
        }
    }

