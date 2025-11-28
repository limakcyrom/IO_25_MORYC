import zse.oop.spec.model.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class ObserverTest {

    @Test
    void observerIsNotifiedOnPlaceAndMove() throws PositionAlreadyOccupiedException {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        WorldMap map = new RectangularMap(5, 5);
        ConsoleMapDisplay display = new ConsoleMapDisplay();
        map.addObserver(display);

        Animal animal = new Animal(new Vector2d(2, 2));
        map.place(animal);
        map.move(animal, MoveDirection.FORWARD, map);

        String output = outContent.toString();

        assertTrue(output.contains("Zwierzę umieszczone"));
        assertTrue(output.contains("Zwierzę przesunięte"));
        assertTrue(output.contains("Mapa zaktualizowana po raz: 1"));
        assertTrue(output.contains("Mapa zaktualizowana po raz: 2"));

        System.setOut(System.out);
    }
}