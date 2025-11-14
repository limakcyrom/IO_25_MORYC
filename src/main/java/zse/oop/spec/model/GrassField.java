package zse.oop.spec.model;

import java.util.*;

public class GrassField extends AbstractWorldMap {

    private final Map<Vector2d, Grass> grasses = new HashMap<>();

    public GrassField(int count) {
        int maxRange = (int) Math.sqrt(count * 10);

        RandomPositionGenerator gen =
                new RandomPositionGenerator(maxRange + 1, maxRange + 1, count);

        for (Vector2d pos : gen) {
            grasses.put(pos, new Grass(pos));
        }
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
    public boolean canMoveTo(Vector2d position) {
        return !animals.containsKey(position); // trawa nie blokuje
    }

    @Override
    protected void addSubclassElements(List<WorldElement> list) {
        for (Grass g : grasses.values()) {
            if (!animals.containsKey(g.getPosition())) {
                list.add(g);
            }
        }
    }
}
