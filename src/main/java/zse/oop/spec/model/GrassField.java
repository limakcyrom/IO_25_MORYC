package zse.oop.spec.model;

import java.util.*;

public class GrassField extends AbstractWorldMap {
    private final Map<Vector2d, Grass> grasses = new HashMap<>();

    public GrassField(int count) {
        int maxRange = (int) Math.sqrt(count * 10);
        RandomPositionGenerator gen = new RandomPositionGenerator(maxRange + 1, maxRange + 1, count);
        for (Vector2d pos : gen) {
            grasses.put(pos, new Grass(pos));
        }
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        return !animals.containsKey(position); // trawa nie blokuje
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        Animal a = animals.get(position);
        if (a != null) return a;
        return grasses.get(position);
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position) || grasses.containsKey(position);
    }

    @Override
    protected void addSubclassElements(List<WorldElement> list) {
        for (Grass g : grasses.values()) {
            if (!animals.containsKey(g.getPosition())) {
                list.add(g);
            }
        }
    }

    @Override
    public Boundary getCurrentBounds() {
        if (getElements().isEmpty()) {
            return new Boundary(new Vector2d(0, 0), new Vector2d(0, 0));
        }

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;

        for (WorldElement el : getElements()) {
            Vector2d p = el.getPosition();
            minX = Math.min(minX, p.x);
            minY = Math.min(minY, p.y);
            maxX = Math.max(maxX, p.x);
            maxY = Math.max(maxY, p.y);
        }

        return new Boundary(new Vector2d(minX, minY), new Vector2d(maxX, maxY));
    }
}