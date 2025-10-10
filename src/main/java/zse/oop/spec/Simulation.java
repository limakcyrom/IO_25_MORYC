package zse.oop.spec;

import zse.oop.spec.model.Animal;
import zse.oop.spec.model.MoveDirection;
import zse.oop.spec.model.Vector2d;

import java.util.List;
import java.util.ArrayList;

public class Simulation {
    private final List<Animal> animals;
    private final List<MoveDirection> moves;

    public Simulation(List<MoveDirection> moves, List<Vector2d> positions) {
        this.moves = moves;
        this.animals = new ArrayList<>();
        for (Vector2d pos : positions) {
            animals.add(new Animal(pos));
        }
    }

    public void run() {
        int i = 0;
        for (MoveDirection move : moves) {
            Animal current = animals.get(i % animals.size());
            current.move(move);
            System.out.println("Zwierzę " + (i % animals.size()) + ": " + current.getPosition());
            i++;
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }
}
