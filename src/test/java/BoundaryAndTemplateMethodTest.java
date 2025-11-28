import zse.oop.spec.model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoundaryAndTemplateMethodTest {

    @Test
    void rectangularMapHasCorrectBounds() {
        RectangularMap map = new RectangularMap(5, 4);
        Boundary bounds = map.getCurrentBounds();

        assertEquals(new Vector2d(0, 0), bounds.lowerLeft());
        assertEquals(new Vector2d(4, 3), bounds.upperRight());
    }

    @Test
    void grassFieldBoundsIncludeAnimalsAndGrass() throws PositionAlreadyOccupiedException {
        GrassField map = new GrassField(1); // 1 trawa
        map.place(new Animal(new Vector2d(10, 10)));

        Boundary bounds = map.getCurrentBounds();

        assertTrue(bounds.lowerLeft().x <= 10 && bounds.lowerLeft().y <= 10);
        assertTrue(bounds.upperRight().x >= 10 && bounds.upperRight().y >= 10);
    }

    @Test
    void toStringUsesTemplateMethod() {
        WorldMap map = new RectangularMap(3, 3);
        String visualization = map.toString();

        assertNotNull(visualization);
        assertTrue(visualization.contains("N")); // domyślne zwierzę
        assertFalse(visualization.isEmpty());
    }
}