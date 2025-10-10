package zse.oop.spec;

public class World {
    public static void main(String[] args) {
        System.out.println("Start");

        Direction[] directions = new Direction[args.length];
        int index = 0;
        for (String arg : args) {
            Direction dir = Direction.fromString(arg);
            if (dir != null) {
                directions[index++] = dir;
            }
        }

        Direction[] filtered = new Direction[index];
        System.arraycopy(directions, 0, filtered, 0, index);

        run(filtered);

        System.out.println("Stop");
    }

    public static void run(Direction[] moves) {
        for (Direction move : moves) {
            switch (move) {
                case FORWARD -> System.out.println("Zwierzak idzie do przodu");
                case BACKWARD -> System.out.println("Zwierzak idzie do tyłu");
                case RIGHT -> System.out.println("Zwierzak skręca w prawo");
                case LEFT -> System.out.println("Zwierzak skręca w lewo");
            }
        }
    }
}