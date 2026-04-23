package org.example;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;

public class RentalsUI {

    public VBox getView() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f0f4f8;");

        Label title = new Label("Rentals");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#2c3e50"));


        HBox custRow = new HBox(10);
        Label custLabel = new Label("Customer:");
        custLabel.setPrefWidth(100);
        ComboBox<String> custCombo = new ComboBox<>();
        custCombo.setPrefWidth(250);
        custCombo.setPromptText("Select customer...");
        custCombo.setOnShowing(e -> {
            custCombo.getItems().clear();
            for (String c : DataStore.customers)
                custCombo.getItems().add(c.split("\\|")[0]);
        });
        custRow.getChildren().addAll(custLabel, custCombo);


        HBox genreRow = new HBox(10);
        Label genreLabel = new Label("Genre:");
        genreLabel.setPrefWidth(100);
        ComboBox<String> genreCombo = new ComboBox<>();
        genreCombo.setPrefWidth(250);
        genreCombo.setPromptText("Select genre...");
        genreCombo.setOnShowing(e -> genreCombo.getItems().setAll(DataStore.genres));
        genreRow.getChildren().addAll(genreLabel, genreCombo);


        HBox movieRow = new HBox(10);
        Label movieLabel = new Label("Movies:");
        movieLabel.setPrefWidth(100);
        ComboBox<String> movieCombo = new ComboBox<>();
        movieCombo.setPrefWidth(250);
        movieCombo.setPromptText("Select genre first...");
        genreCombo.setOnAction(e -> {
            String g = genreCombo.getValue();
            movieCombo.getItems().clear();
            if (g != null)
                for (String m : DataStore.movies)
                    if (m.startsWith(g + ":"))
                        movieCombo.getItems().add(m.split(":")[1]);
        });
        movieRow.getChildren().addAll(movieLabel, movieCombo);

        Button saveRentalBtn = new Button("Save Rental");
        saveRentalBtn.setStyle(
                "-fx-background-color: #2980b9; -fx-text-fill: white;" +
                        "-fx-font-size: 13px; -fx-padding: 8 20 8 20;" +
                        "-fx-border-radius: 5; -fx-background-radius: 5;"
        );


        HBox borrowedRow = new HBox(10);
        Label borrowedLabel = new Label("Borrowed:");
        borrowedLabel.setPrefWidth(100);
        ComboBox<String> borrowedCombo = new ComboBox<>();
        borrowedCombo.setPrefWidth(250);
        borrowedCombo.setPromptText("Select customer first...");
        borrowedRow.getChildren().addAll(borrowedLabel, borrowedCombo);

        Button returnBtn = new Button("Return Movie");
        returnBtn.setStyle(
                "-fx-background-color: #e67e22; -fx-text-fill: white;" +
                        "-fx-font-size: 13px; -fx-padding: 8 20 8 20;" +
                        "-fx-border-radius: 5; -fx-background-radius: 5;"
        );


        HBox returnedRow = new HBox(10);
        Label returnedLabel = new Label("Returned:");
        returnedLabel.setPrefWidth(100);
        ComboBox<String> returnedCombo = new ComboBox<>();
        returnedCombo.setPrefWidth(250);
        returnedCombo.setPromptText("Returned movies appear here...");
        returnedRow.getChildren().addAll(returnedLabel, returnedCombo);


        Runnable refreshLists = () -> {
            String cust = custCombo.getValue();
            borrowedCombo.getItems().clear();
            returnedCombo.getItems().clear();
            if (cust == null) return;
            for (String r : DataStore.rentals) {
                // Rental stored as "Customer|Movie|false" or "Customer|Movie|true"
                String[] p = r.split("\\|");
                if (p[0].equals(cust)) {
                    if (p[2].equals("false")) borrowedCombo.getItems().add(p[1]);
                    else                      returnedCombo.getItems().add(p[1]);
                }
            }
        };


        custCombo.setOnAction(e -> refreshLists.run());


        saveRentalBtn.setOnAction(e -> {
            String cust  = custCombo.getValue();
            String movie = movieCombo.getValue();
            if (cust == null || movie == null) {
                showAlert("Select a customer and a movie."); return;
            }

            DataStore.rentals.add(cust + "|" + movie + "|false");
            refreshLists.run();
            showAlert(movie + " rented to " + cust + "!");
        });


        returnBtn.setOnAction(e -> {
            String cust  = custCombo.getValue();
            String movie = borrowedCombo.getValue();
            if (movie == null) { showAlert("Select a borrowed movie."); return; }

            DataStore.rentals.replaceAll(r -> {
                if (r.equals(cust + "|" + movie + "|false"))
                    return cust + "|" + movie + "|true";
                return r;
            });
            refreshLists.run();
            showAlert(movie + " marked as returned.");
        });

        root.getChildren().addAll(
                title, new Separator(),
                custRow, genreRow, movieRow, saveRentalBtn,
                new Separator(),
                borrowedRow, returnBtn,
                new Separator(),
                returnedRow
        );
        return root;
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null); a.setContentText(msg); a.showAndWait();
    }
}
