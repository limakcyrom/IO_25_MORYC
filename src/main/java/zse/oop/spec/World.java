package zse.oop.spec;

import zse.oop.spec.model.*;

import java.util.ArrayList;
import java.util.List;

public class World {
    public static void main(String[] args) {
        System.out.println("Start symulacji");

        try {
            var directions = OptionsParser.parse(args);

            List<Simulation> simulations = new ArrayList<>();
            for (int i = 0; i < 1000; i++) {
                WorldMap map = (i % 2 == 0) ? new RectangularMap(5, 5) : new GrassField(10);
                map.addObserver(new ConsoleMapDisplay());
                List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 3));
                simulations.add(new Simulation(directions, map, positions));
            }

            SimulationEngine engine = new SimulationEngine(simulations);

            engine.runAsyncInThreadPool();
            engine.awaitSimulationsEnd();

        } catch (IllegalArgumentException ex) {
            System.out.println("Błąd argumentów: " + ex.getMessage());
            System.out.println("Program zakończony.");
            return;
        } catch (InterruptedException e) {
            System.out.println("Przerwano oczekiwanie na symulacje.");
        }

        System.out.println("Koniec symulacji");
    }
}