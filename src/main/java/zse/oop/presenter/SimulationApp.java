package zse.oop.presenter;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import zse.oop.spec.Simulation;
import zse.oop.spec.model.Animal;
import zse.oop.spec.model.GrassField;
import zse.oop.spec.model.Vector2d;
import zse.oop.spec.model.WorldMap;

import java.io.IOException;
import java.util.List;

public class SimulationApp extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getClassLoader().getResource("simulation.fxml"));
        BorderPane viewRoot = loader.load();
        SimulationPresenter presenter = loader.getController();

        WorldMap map = new GrassField(10);
        presenter.setWorldMap(map);

        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 3));
        Animal animal1 = new Animal(positions.get(0));
        Animal animal2 = new Animal(positions.get(1));
        map.place(animal1);
        map.place(animal2);
        map.addObserver(presenter);

        configureStage(primaryStage, viewRoot);
        primaryStage.show();
    }

    private void configureStage(Stage primaryStage, BorderPane viewRoot) {
        var scene = new Scene(viewRoot);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Simulation app");
        primaryStage.minWidthProperty().bind(viewRoot.minWidthProperty());
        primaryStage.minHeightProperty().bind(viewRoot.minHeightProperty());
    }
}