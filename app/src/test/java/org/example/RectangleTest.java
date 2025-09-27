package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class RectangleTest {
private static final double EPS = 1e-9;


@Test
void areaPerimeterSides_areCorrect() {
Rectangle r = new Rectangle(4.0, 5.0);
assertEquals(20.0, r.getArea(), EPS);
assertEquals(18.0, r.getPerimeter(), EPS);
assertEquals(4, r.numberOfSides());
}


@Test
void invalidDimensions_throw() {
assertThrows(IllegalArgumentException.class, () -> new Rectangle(0, 1));
assertThrows(IllegalArgumentException.class, () -> new Rectangle(1, 0));
}
}