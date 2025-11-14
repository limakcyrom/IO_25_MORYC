package zse.oop.spec.model;
import zse.oop.spec.*;
import zse.oop.spec.model.Vector2d;
import zse.oop.spec.model.util.MapVisualizer;
import java.util.*;

public abstract class AbstractWorldMap implements WorldMap {

    protected final Map<Vector2d, Animal> animals = new HashMap<>();

    @Override
    public boolean place(Animal animal) {
        if (!canMoveTo(animal.getPosition())) return false;
        animals.put(animal.getPosition(), animal);
        return true;
    }

    @Override
    public void move(Animal animal, MoveDirection direction) {
        Vector2d oldPos = animal.getPosition();
        animal.move(direction);
        Vector2d newPos = animal.getPosition();

        if (!canMoveTo(newPos)) {
            animal.setPosition(oldPos);
            return;
        }

        animals.remove(oldPos);
        animals.put(newPos, animal);
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return objectAt(position) != null;
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        return animals.get(position);
    }

    @Override
    public Collection<WorldElement> getElements() {
        List<WorldElement> list = new ArrayList<>(animals.values());
        addSubclassElements(list);
        return list;
    }

    protected void addSubclassElements(List<WorldElement> list) {
    }

    @Override
    public String toString() {
        Collection<WorldElement> els = getElements();

        if (els.isEmpty()) {
            return new MapVisualizer(this).draw(new Vector2d(0, 0), new Vector2d(0, 0));
        }

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;

        for (WorldElement e : els) {
            Vector2d p = e.getPosition();
            minX = Math.min(minX, p.x);
            minY = Math.min(minY, p.y);
            maxX = Math.max(maxX, p.x);
            maxY = Math.max(maxY, p.y);
        }

        return new MapVisualizer(this)
                .draw(new Vector2d(minX, minY), new Vector2d(maxX, maxY));
    }
}
