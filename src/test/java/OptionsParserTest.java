import zse.oop.spec.*;

import org.junit.jupiter.api.Test;
import zse.oop.spec.model.MoveDirection;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OptionsParserTest {

    @Test
    void parseAcceptsValidArguments() {
        String[] args = {"f", "forward", "b", "backward", "r", "right", "l", "left"};
        List<MoveDirection> result = OptionsParser.parse(args);

        assertEquals(8, result.size());
        assertTrue(result.contains(MoveDirection.FORWARD));
        assertTrue(result.contains(MoveDirection.BACKWARD));
        assertTrue(result.contains(MoveDirection.RIGHT));
        assertTrue(result.contains(MoveDirection.LEFT));
    }

    @Test
    void parseThrowsOnInvalidArgument() {
        String[] args = {"f", "xyz", "l"};

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> OptionsParser.parse(args)
        );

        assertTrue(exception.getMessage().contains("xyz is not legal move specification"));
    }

    @Test
    void parseIgnoresCase() {
        String[] args = {"F", "Forward", "B", "RIGHT", "LeFt"};
        List<MoveDirection> result = OptionsParser.parse(args);
        assertEquals(5, result.size());
    }
}