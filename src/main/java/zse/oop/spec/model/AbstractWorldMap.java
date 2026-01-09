package zse.oop.spec.model;

import zse.oop.spec.model.util.MapVisualizer;
import java.util.*;

public abstract class AbstractWorldMap implements WorldMap {
    protected final Map<Vector2d, Animal> animals = new HashMap<>();
    private final List<MapChangeListener> observers = new ArrayList<>();
    private final MapVisualizer visualizer = new MapVisualizer(this);
    protected final String id = UUID.randomUUID().toString();

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void addObserver(MapChangeListener listener) {
        observers.add(listener);
    }

    @Override
    public void removeObserver(MapChangeListener listener) {
        observers.remove(listener);
    }

    protected void mapChanged(String message) {
        for (MapChangeListener listener : new ArrayList<>(observers)) {
            listener.mapChanged(this, message);
        }
    }

    public abstract Boundary getCurrentBounds();

    @Override
    public final String toString() {
        Boundary b = getCurrentBounds();
        return visualizer.draw(b.lowerLeft(), b.upperRight());
    }

    @Override
    public boolean place(Animal animal) {
        if (!canMoveTo(animal.getPosition())) {
            throw new PositionAlreadyOccupiedException(animal.getPosition());
        }
        animals.put(animal.getPosition(), animal);
        mapChanged("Zwierzę umieszczone na pozycji " + animal.getPosition());
        return true;
    }

    @Override
    public void move(Animal animal, MoveDirection direction, WorldMap map) {
        Vector2d oldPos = animal.getPosition();
        animal.move(direction, map);
        Vector2d newPos = animal.getPosition();

        if (!oldPos.equals(newPos) && canMoveTo(newPos)) {
            animals.remove(oldPos);
            animals.put(newPos, animal);
            mapChanged("Zwierzę przesunięte z " + oldPos + " na " + newPos);
        }
    }

    @Override public boolean isOccupied(Vector2d position) { return objectAt(position) != null; }
    @Override public WorldElement objectAt(Vector2d position) { return animals.get(position); }

    @Override
    public Collection<WorldElement> getElements() {
        List<WorldElement> list = new ArrayList<>(animals.values());
        addSubclassElements(list);
        return list;
    }

    protected void addSubclassElements(List<WorldElement> list) {}
}