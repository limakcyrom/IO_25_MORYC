package zse.oop.spec.model;

public class Animal {
    private Vector2d position;
    private MapDirection orientation = MapDirection.NORTH;

    public Animal(Vector2d start) {
        this.position = start;
    }

    public Vector2d getPosition() {
        return position;
    }

    public void move(MoveDirection direction, MoveValidator validator) {
        switch (direction) {
            case RIGHT -> orientation = orientation.next();
            case LEFT -> orientation = orientation.previous();
            case FORWARD, BACKWARD -> {
                Vector2d step = orientation.toUnitVector();
                if (direction == MoveDirection.BACKWARD)
                    step = new Vector2d(-step.x, -step.y);
                Vector2d newPos = position.add(step);
                if (validator.canMoveTo(newPos)) {
                    position = newPos;
                }
            }
        }
    }

    @Override
    public String toString() {
        return switch (orientation) {
            case NORTH -> "^";
            case SOUTH -> "v";
            case EAST -> ">";
            case WEST -> "<";
        };
    }
}
