package zse.oop.spec;

import zse.oop.spec.model.MoveDirection;
import java.util.ArrayList;
import java.util.List;

public class OptionsParser {
    public static List<MoveDirection> parse(String[] args) {
        List<MoveDirection> result = new ArrayList<>();
        for (String arg : args) {
            result.add(switch (arg.toLowerCase()) {
                case "f", "forward"  -> MoveDirection.FORWARD;
                case "b", "backward" -> MoveDirection.BACKWARD;
                case "r", "right"    -> MoveDirection.RIGHT;
                case "l", "left"     -> MoveDirection.LEFT;
                default -> throw new IllegalArgumentException(arg + " is not legal move specification");
            });
        }
        return result;
    }
}