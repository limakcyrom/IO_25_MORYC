package zse.oop.spec.model;

public class Animal {
    private MapDirection orientation = MapDirection.NORTH;
    private Vector2d position;

    public Animal() {
        this.position = new Vector2d(2, 2);
    }

    public Animal(Vector2d position) {
        this.position = position;
    }

    public MapDirection getOrientation() {
        return orientation;
    }

    public Vector2d getPosition() {
        return position;
    }

    public boolean isAt(Vector2d pos) {
        return this.position.equals(pos);
    }

    @Override
    public String toString() {
        return "Animal{" + "pos=" + position + ", dir=" + orientation + '}';
    }

    public void move(MoveDirection direction) {
        switch (direction) {
            case RIGHT -> orientation = orientation.next();
            case LEFT -> orientation = orientation.previous();
            case FORWARD -> {
                Vector2d newPos = position.add(orientation.toUnitVector());
                if (isWithinMap(newPos)) position = newPos;
            }
            case BACKWARD -> {
                Vector2d newPos = position.subtract(orientation.toUnitVector());
                if (isWithinMap(newPos)) position = newPos;
            }
        }
    }

    private boolean isWithinMap(Vector2d pos) {
        return pos.getX() >= 0 && pos.getY() >= 0 && pos.getX() <= 4 && pos.getY() <= 4;
    }
}
