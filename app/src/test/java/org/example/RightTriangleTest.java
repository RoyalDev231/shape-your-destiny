package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class RightTriangleTest {
private static final double EPS = 1e-9;


@Test
void areaPerimeterSides_areCorrect() {
RightTriangle t = new RightTriangle(3.0, 4.0);
assertEquals(0.5 * 3.0 * 4.0, t.getArea(), EPS);
assertEquals(3.0 + 4.0 + 5.0, t.getPerimeter(), EPS); // hypot(3,4)=5
assertEquals(3, t.numberOfSides());
}


@Test
void invalidDimensions_throw() {
assertThrows(IllegalArgumentException.class, () -> new RightTriangle(0, 1));
assertThrows(IllegalArgumentException.class, () -> new RightTriangle(1, -2));
}
}