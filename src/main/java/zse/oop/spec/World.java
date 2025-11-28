    package zse.oop.spec;

    import zse.oop.spec.model.*;

    public class World {
        public static void main(String[] args) {
            System.out.println("Start symulacji");

            MoveDirection[] directions = parseDirections(args);

            WorldMap map = new RectangularMap(5, 5);
            Animal a1 = new Animal(new Vector2d(2, 2));
            Animal a2 = new Animal(new Vector2d(3, 4));

            map.place(a1);
            map.place(a2);

            int i = 0;
            Animal[] animals = {a1, a2};
            for (MoveDirection dir : directions) {
                map.move(animals[i % animals.length], dir, map);
                System.out.println(map.toString());
                System.out.println();
                i++;
            }

            System.out.println("Koniec symulacji");
        }

        private static MoveDirection[] parseDirections(String[] args) {
            MoveDirection[] temp = new MoveDirection[args.length];
            int index = 0;

            for (String arg : args) {
                switch (arg.toLowerCase()) {
                    case "f", "forward" -> temp[index++] = MoveDirection.FORWARD;
                    case "b", "backward" -> temp[index++] = MoveDirection.BACKWARD;
                    case "l", "left" -> temp[index++] = MoveDirection.LEFT;
                    case "r", "right" -> temp[index++] = MoveDirection.RIGHT;
                    default -> System.out.println("Nieznany kierunek: " + arg);
                }
            }

            MoveDirection[] filtered = new MoveDirection[index];
            System.arraycopy(temp, 0, filtered, 0, index);
            return filtered;
        }
    }
