package zse.oop.spec.model.util;

import zse.oop.spec.model.Animal;
import zse.oop.spec.model.Vector2d;
import zse.oop.spec.model.WorldMap;
import zse.oop.spec.model.*;

public class MapVisualizer {
    private final WorldMap map;

    public MapVisualizer(WorldMap map) {
        this.map = map;
    }

    public String draw(Vector2d lowerLeft, Vector2d upperRight) {
        StringBuilder sb = new StringBuilder();
        for (int y = upperRight.y; y >= lowerLeft.y; y--) {
            for (int x = lowerLeft.x; x <= upperRight.x; x++) {
                Vector2d pos = new Vector2d(x, y);
                WorldElement element = map.objectAt(pos);

                if (element instanceof Animal animal) {
                    sb.append(animal.toString());
                } else {
                    sb.append(".");
                }
            }
            if (y != lowerLeft.y) sb.append("\n");
        }
        return sb.toString();
    }

}
