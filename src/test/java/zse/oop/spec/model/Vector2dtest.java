package zse.oop.spec.model;

import org.junit.jupiter.api.Test;
import zse.oop.spec.model.Vector2d;

import static org.junit.jupiter.api.Assertions.*;

class Vector2dTest {

    @Test
    void testEqualsAndToString() {
        Vector2d v1 = new Vector2d(1,2);
        Vector2d v2 = new Vector2d(1,2);
        assertEquals(v1, v2);
        assertEquals("(1,2)", v1.toString());
    }

    @Test
    void testPrecedesAndFollows() {
        Vector2d v1 = new Vector2d(1,2);
        Vector2d v2 = new Vector2d(2,3);
        assertTrue(v1.precedes(v2));
        assertTrue(v2.follows(v1));
    }

    @Test
    void testAddSubtract() {
        Vector2d v1 = new Vector2d(1,2);
        Vector2d v2 = new Vector2d(3,4);
        assertEquals(new Vector2d(4,6), v1.add(v2));
        assertEquals(new Vector2d(-2,-2), v1.subtract(v2));
    }

    @Test
    void testUpperRightLowerLeft() {
        Vector2d v1 = new Vector2d(1,5);
        Vector2d v2 = new Vector2d(3,2);
        assertEquals(new Vector2d(3,5), v1.upperRight(v2));
        assertEquals(new Vector2d(1,2), v1.lowerLeft(v2));
    }

    @Test
    void testOpposite() {
        Vector2d v = new Vector2d(2,-3);
        assertEquals(new Vector2d(-2,3), v.opposite());
    }
}
