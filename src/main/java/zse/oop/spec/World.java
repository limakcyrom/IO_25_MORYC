package zse.oop.spec;

import zse.oop.spec.model.*;

public class World {
    public static void main(String[] args) {
        System.out.println("Start symulacji");

        try {
            var directions = OptionsParser.parse(args);

            WorldMap map = new GrassField(15);
            // WorldMap map = new RectangularMap(6, 6); // prostokont

            map.addObserver(new ConsoleMapDisplay());

            try { map.place(new Animal(new Vector2d(2, 2))); }
            catch (PositionAlreadyOccupiedException e) { System.out.println("Pominięto: " + e.getMessage()); }

            try { map.place(new Animal(new Vector2d(2, 2))); }
            catch (PositionAlreadyOccupiedException e) { System.out.println("Pominięto: " + e.getMessage()); }

            try { map.place(new Animal(new Vector2d(5, 8))); }
            catch (PositionAlreadyOccupiedException e) { System.out.println("Pominięto: " + e.getMessage()); }

            System.out.println(map);

            var animalList = map.getElements().stream()
                    .filter(e -> e instanceof Animal)
                    .map(e -> (Animal) e)
                    .toList();

            int index = 0;
            for (MoveDirection dir : directions) {
                if (!animalList.isEmpty()) {
                    Animal animal = animalList.get(index % animalList.size());
                    map.move(animal, dir, map);
                    index++;
                }
            }

        } catch (IllegalArgumentException ex) {
            System.out.println("Błąd argumentów: " + ex.getMessage());
            System.out.println("Program zakończony.");
            return;
        }

        System.out.println("Koniec symulacji");
    }
}