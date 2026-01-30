package zse.oop.presenter;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import zse.oop.spec.OptionsParser;
import zse.oop.spec.Simulation;
import zse.oop.spec.model.*;

import java.util.List;


public class SimulationPresenter implements MapChangeListener {

    private WorldMap worldMap;

    @FXML
    private GridPane mapGrid;

    @FXML
    private TextField movesTextField;

    @FXML
    private Label moveDescriptionLabel;

    public void setWorldMap(WorldMap worldMap) {
        this.worldMap = worldMap;
    }

    @FXML
    public void onSimulationStartClicked() {
        String movesInput = movesTextField.getText();
        String[] movesArgs = movesInput.split(" ");
        List<MoveDirection> directions;
        try {
            directions = OptionsParser.parse(movesArgs);
        } catch (IllegalArgumentException e) {
            return;
        }

        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 3));
        Simulation simulation = new Simulation(directions, worldMap, positions);
        new Thread(simulation).start();
    }

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        Platform.runLater(() -> {
            moveDescriptionLabel.setText(message);
            drawMap();
        });
    }

    public void drawMap() {
        clearGrid();

        Boundary bounds = worldMap.getCurrentBounds();
        int minX = bounds.lowerLeft().getX();
        int minY = bounds.lowerLeft().getY();
        int maxX = bounds.upperRight().getX();
        int maxY = bounds.upperRight().getY();

        int width = maxX - minX + 1;
        int height = maxY - minY + 1;

        mapGrid.add(createLabel("y\\x"), 0, 0);

        for (int x = minX; x <= maxX; x++) {
            Label label = createLabel(Integer.toString(x));
            mapGrid.add(label, x - minX + 1, 0);
            mapGrid.getColumnConstraints().add(new ColumnConstraints(30));
        }

        for (int y = maxY; y >= minY; y--) {
            Label label = createLabel(Integer.toString(y));
            mapGrid.add(label, 0, maxY - y + 1);
            mapGrid.getRowConstraints().add(new RowConstraints(30));
        }

        mapGrid.getColumnConstraints().add(0, new ColumnConstraints(30));
        mapGrid.getRowConstraints().add(0, new RowConstraints(30));

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                Vector2d pos = new Vector2d(x, y);
                WorldElement elem = (WorldElement) worldMap.objectAt(pos);
                String text = (elem != null) ? elem.toString() : " ";
                Label label = createLabel(text);
                GridPane.setHalignment(label, HPos.CENTER);
                mapGrid.add(label, x - minX + 1, maxY - y + 1);
            }
        }
    }

    private Label createLabel(String text) {
        Label label = new Label(text);
        label.setMinWidth(30);
        label.setMinHeight(30);
        label.setAlignment(javafx.geometry.Pos.CENTER);
        return label;
    }

    private void clearGrid() {
        mapGrid.getChildren().retainAll(mapGrid.getChildren().get(0));
        mapGrid.getColumnConstraints().clear();
        mapGrid.getRowConstraints().clear();
    }
}