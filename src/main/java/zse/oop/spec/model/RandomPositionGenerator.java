package zse.oop.spec.model;

import java.util.*;

public class RandomPositionGenerator implements Iterable<Vector2d> {

    private final List<Vector2d> positions;

    public RandomPositionGenerator(int width, int height, int count) {

        List<Vector2d> all = new ArrayList<>();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                all.add(new Vector2d(x, y));
            }
        }

        Collections.shuffle(all);

        this.positions = all.subList(0, Math.min(count, all.size()));
    }

    @Override
    public Iterator<Vector2d> iterator() {
        return positions.iterator();
    }
}
