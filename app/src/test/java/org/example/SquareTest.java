package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class SquareTest {
private static final double EPS = 1e-9;


@Test
void areaPerimeterSides_areCorrect() {
Square s = new Square(6.0);
assertEquals(36.0, s.getArea(), EPS);
assertEquals(24.0, s.getPerimeter(), EPS);
assertEquals(4, s.numberOfSides());
}


@Test
void invalidDimension_throws() {
assertThrows(IllegalArgumentException.class, () -> new Square(0));
assertThrows(IllegalArgumentException.class, () -> new Square(-3));
}
}
