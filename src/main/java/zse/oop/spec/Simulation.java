package zse.oop.spec;

import zse.oop.spec.model.*;

import java.util.ArrayList;
import java.util.List;

public class Simulation implements Runnable {
    private final List<Animal> animals;
    private final List<MoveDirection> moves;
    private final WorldMap map;

    public Simulation(List<MoveDirection> moves, WorldMap map, List<Vector2d> positions) {
        this.moves = moves;
        this.map = map;
        this.animals = new ArrayList<>();
        for (Vector2d pos : positions) {
            Animal animal = new Animal(pos);
            try {
                map.place(animal);
            } catch (PositionAlreadyOccupiedException e) {
            }
            animals.add(animal);
        }
    }

    public void run() {
        int i = 0;
        for (MoveDirection move : moves) {
            Animal current = animals.get(i % animals.size());
            map.move(current, move, map);
            i++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
        }
    }
}