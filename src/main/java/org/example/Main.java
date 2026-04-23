package org.example;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;


public class Main extends Application{


    @Override
    public void start(Stage stage) throws Exception {
        TabPane tabpane = new TabPane();

        Tab genreTab = new Tab("Genres", new GenresUI().getView());
        Tab movieTab = new Tab("Movies", new MoviesUI().getView());
        Tab customerTab = new Tab("Customers", new CustomerUI().getView());
        Tab rentalTab = new Tab("Rentals", new RentalsUI().getView());

        tabpane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        tabpane.getTabs().addAll(genreTab, movieTab, customerTab, rentalTab);

        Parent tabPane = null;
        Scene scene = new Scene(null, 650, 500);

        stage.setTitle("Video Library System");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
