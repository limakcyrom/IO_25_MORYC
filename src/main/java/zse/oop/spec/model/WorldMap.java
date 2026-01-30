package zse.oop.spec.model;

import java.util.Collection;

public interface WorldMap extends MoveValidator {
    boolean place(Animal animal);
    void move(Animal animal, MoveDirection direction, WorldMap map);
    boolean isOccupied(Vector2d position);
    WorldElement objectAt(Vector2d position);
    Collection<WorldElement> getElements();

    void addObserver(MapChangeListener listener);
    void removeObserver(MapChangeListener listener);

    String getId();
    Boundary getCurrentBounds();
}