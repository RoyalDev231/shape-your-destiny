package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class IsoscelesRightTriangleTest {
private static final double EPS = 1e-9;


@Test
void areaPerimeterSides_areCorrect() {
IsoscelesRightTriangle t = new IsoscelesRightTriangle(5.0);
assertEquals(0.5 * 5.0 * 5.0, t.getArea(), EPS);
assertEquals(5.0 + 5.0 + Math.hypot(5.0, 5.0), t.getPerimeter(), EPS);
assertEquals(3, t.numberOfSides());
}


@Test
void invalidDimension_throws() {
assertThrows(IllegalArgumentException.class, () -> new IsoscelesRightTriangle(0));
assertThrows(IllegalArgumentException.class, () -> new IsoscelesRightTriangle(-1));
}
}