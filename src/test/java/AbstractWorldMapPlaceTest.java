import zse.oop.spec.model.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AbstractWorldMapPlaceTest {

    @Test
    void placeThrowsWhenPositionOccupied_RectangularMap() {
        WorldMap map = new RectangularMap(4, 4);
        Animal animal1 = new Animal(new Vector2d(2, 2));

        assertDoesNotThrow(() -> map.place(animal1));

        Animal animal2 = new Animal(new Vector2d(2, 2));

        PositionAlreadyOccupiedException exception = assertThrows(
                PositionAlreadyOccupiedException.class,
                () -> map.place(animal2)
        );

        assertEquals("Position (2,2) is already occupied", exception.getMessage());
    }

    @Test
    void placeThrowsWhenPositionOccupied_GrassField() {
        WorldMap map = new GrassField(10);
        Animal animal1 = new Animal(new Vector2d(1, 1));

        assertDoesNotThrow(() -> map.place(animal1));

        Animal animal2 = new Animal(new Vector2d(1, 1));

        PositionAlreadyOccupiedException exception = assertThrows(
                PositionAlreadyOccupiedException.class,
                () -> map.place(animal2)
        );

        assertTrue(exception.getMessage().contains("(1,1)"));
    }

    @Test
    void placeReturnsTrueOnSuccess() throws PositionAlreadyOccupiedException {
        WorldMap map = new RectangularMap(5, 5);
        Animal animal = new Animal(new Vector2d(3, 3));

        boolean result = map.place(animal);
        assertTrue(result);
        assertTrue(map.isOccupied(new Vector2d(3, 3)));
    }
}