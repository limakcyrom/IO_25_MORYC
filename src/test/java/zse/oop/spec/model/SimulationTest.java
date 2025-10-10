package zse.oop.spec.model;

import org.junit.jupiter.api.Test;
import zse.oop.spec.OptionsParser;
import zse.oop.spec.Simulation;
import zse.oop.spec.model.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SimulationTest {

    @Test
    void testAnimalsMovementAndBoundaries() {
        List<MoveDirection> directions = OptionsParser.parse(new String[]{"f", "b", "r", "l", "f", "f"});
        List<Vector2d> positions = List.of(new Vector2d(2,2), new Vector2d(3,4));
        Simulation simulation = new Simulation(directions, positions);

        simulation.run();
        Animal a1 = simulation.getAnimals().get(0);
        Animal a2 = simulation.getAnimals().get(1);

        assertTrue(a1.getPosition().getX() >= 0 && a1.getPosition().getX() <= 4);
        assertTrue(a1.getPosition().getY() >= 0 && a1.getPosition().getY() <= 4);
        assertTrue(a2.getPosition().getX() >= 0 && a2.getPosition().getX() <= 4);
        assertTrue(a2.getPosition().getY() >= 0 && a2.getPosition().getY() <= 4);
    }
}
