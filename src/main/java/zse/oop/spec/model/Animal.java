package zse.oop.spec.model;

public class Animal implements WorldElement {

    private Vector2d position;
    private MapDirection direction = MapDirection.NORTH;

    public Animal(Vector2d position) {
        this.position = position;
    }

    @Override
    public Vector2d getPosition() {
        return position;
    }

    public void setPosition(Vector2d position) {
        this.position = position;
    }

    public MapDirection getDirection() {
        return direction;
    }

    public void move(MoveDirection move, WorldMap map) {
        switch (move) {
            case LEFT -> direction = direction.previous();
            case RIGHT -> direction = direction.next();
            case FORWARD -> position = position.add(direction.toUnitVector());
            case BACKWARD -> position = position.subtract(direction.toUnitVector());
        }
    }

    @Override
    public String toString() {
        return switch (direction) {
            case NORTH -> "N";
            case SOUTH -> "S";
            case EAST -> "E";
            case WEST -> "W";
        };
    }
}
