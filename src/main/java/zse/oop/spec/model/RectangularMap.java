package zse.oop.spec.model;
import zse.oop.spec.model.util.MapVisualizer;
import java.util.HashMap;
import java.util.Map;

public class RectangularMap implements WorldMap {
    private final int width;
    private final int height;
    private final Map<Vector2d, Animal> animals = new HashMap<>();
    private final MapVisualizer visualizer;

    public RectangularMap(int width, int height) {
        this.width = width;
        this.height = height;
        this.visualizer = new MapVisualizer(this);
    }

    private boolean withinBounds(Vector2d pos) {
        return pos.x >= 0 && pos.x < width && pos.y >= 0 && pos.y < height;
    }

    @Override
    public boolean place(Animal animal) {
        Vector2d pos = animal.getPosition();
        if (isOccupied(pos) || !withinBounds(pos)) return false;
        animals.put(pos, animal);
        return true;
    }

    @Override
    public void move(Animal animal, MoveDirection direction) {
        Vector2d oldPos = animal.getPosition();
        animal.move(direction, this);
        Vector2d newPos = animal.getPosition();
        if (!oldPos.equals(newPos)) {
            animals.remove(oldPos);
            animals.put(newPos, animal);
        }
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        return withinBounds(position) && !isOccupied(position);
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position);
    }

    @Override
    public Animal objectAt(Vector2d position) {
        return animals.get(position);
    }

    @Override
    public String toString() {
        return visualizer.draw(new Vector2d(0, 0), new Vector2d(width - 1, height - 1));
    }
}
