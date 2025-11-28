package zse.oop.spec.model;

public class PositionAlreadyOccupiedException extends RuntimeException {
    public PositionAlreadyOccupiedException(Vector2d position) {
        super("Position " + position + " is already occupied");
    }
}