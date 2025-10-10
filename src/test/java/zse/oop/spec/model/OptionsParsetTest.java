package zse.oop.spec.model;

import org.junit.jupiter.api.Test;
import zse.oop.spec.OptionsParser;
import zse.oop.spec.model.MoveDirection;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OptionsParserTest {

    @Test
    void testParseValidAndInvalid() {
        String[] args = {"f", "b", "r", "l", "x", "forward", "backward"};
        List<MoveDirection> result = OptionsParser.parse(args);
        assertEquals(List.of(
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD,
                MoveDirection.RIGHT,
                MoveDirection.LEFT,
                MoveDirection.FORWARD,
                MoveDirection.BACKWARD
        ), result);
    }
}
