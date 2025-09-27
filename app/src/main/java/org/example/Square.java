package org.example;

public class Square extends Rectangle {
private final double side;


public Square(double side) {
super(side, side);
if (side <= 0) throw new IllegalArgumentException("side must be > 0");
this.side = side;
}


public double getSide() { return side; }
// getArea/getPerimeter inherited from Rectangle are correct
}
