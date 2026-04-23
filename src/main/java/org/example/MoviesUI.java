package org.example;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;


public class MoviesUI {

    public VBox getView() {
            VBox root = new VBox(15);
            root.setPadding(new Insets(20));
            root.setStyle("-fx-background-color: #f0f4f8;");

            Label title = new Label("Movies");
            title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
            title.setTextFill(Color.web("#2c3e50"));


            HBox genreRow = new HBox(10);
            Label genreLabel = new Label("Genre:");
            genreLabel.setPrefWidth(100);
            ComboBox<String> genreCombo = new ComboBox<>();
            genreCombo.setPrefWidth(250);
            genreCombo.setPromptText("Select genre...");
            genreCombo.setOnShowing(e -> genreCombo.getItems().setAll(DataStore.genres));
            genreRow.getChildren().addAll(genreLabel, genreCombo);


            HBox nameRow = new HBox(10);
            Label nameLabel = new Label("Name:");
            nameLabel.setPrefWidth(100);
            TextField nameField = new TextField();
            nameField.setPromptText("Enter movie title...");
            nameField.setPrefWidth(250);
            nameRow.getChildren().addAll(nameLabel, nameField);

            Button saveBtn = new Button("Save Movie");
            saveBtn.setStyle(
                    "-fx-background-color: #27ae60; -fx-text-fill: white;" +
                            "-fx-font-size: 13px; -fx-padding: 8 20 8 20;" +
                            "-fx-border-radius: 5; -fx-background-radius: 5;"
            );

            saveBtn.setOnAction(e -> {
                String genre = genreCombo.getValue();
                String name  = nameField.getText().trim();
                if (genre == null || name.isEmpty()) {
                    showAlert("Select a genre and enter a movie name.");
                    return;
                }

                DataStore.movies.add(genre + ":" + name);
                nameField.clear();
                showAlert("Movie '" + name + "' saved under " + genre + "!");
            });

            Separator sep = new Separator();


            Label regLabel2 = new Label("Registered Movies");
            regLabel2.setFont(Font.font("Arial", FontWeight.BOLD, 14));

            HBox regRow = new HBox(10);
            Label regLabel = new Label("Registered:");
            regLabel.setPrefWidth(100);
            ComboBox<String> moviesCombo = new ComboBox<>();
            moviesCombo.setPrefWidth(250);
            moviesCombo.setPromptText("Select genre first...");


            genreCombo.setOnAction(e -> {
                String selected = genreCombo.getValue();
                moviesCombo.getItems().clear();
                if (selected != null) {
                    for (String m : DataStore.movies) {

                        String[] parts = m.split(":");
                        if (parts[0].equals(selected)) {
                            moviesCombo.getItems().add(parts[1]);
                        }
                    }
                }
            });

            regRow.getChildren().addAll(regLabel, moviesCombo);

            Button removeBtn = new Button("Remove Movie");
            removeBtn.setStyle(
                    "-fx-background-color: #e74c3c; -fx-text-fill: white;" +
                            "-fx-font-size: 13px; -fx-padding: 8 20 8 20;" +
                            "-fx-border-radius: 5; -fx-background-radius: 5;"
            );

            removeBtn.setOnAction(e -> {
                String genre    = genreCombo.getValue();
                String selected = moviesCombo.getValue();
                if (selected == null) { showAlert("Select a movie to remove."); return; }
                DataStore.movies.remove(genre + ":" + selected);
                moviesCombo.getItems().remove(selected);
                moviesCombo.setValue(null);
                showAlert("Movie '" + selected + "' removed.");
            });

            root.getChildren().addAll(
                    title, new Separator(),
                    genreRow, nameRow, saveBtn,
                    sep, regLabel2, regRow, removeBtn
            );
            return root;
        }

        private void showAlert(String msg) {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setHeaderText(null);
            a.setContentText(msg);
            a.showAndWait();
        }
    }

