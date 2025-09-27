package org.example;

public class Rectangle extends Shape implements Polygon {
private final double length;
private final double width;


public Rectangle(double length, double width) {
if (length <= 0 || width <= 0) throw new IllegalArgumentException("length and width must be > 0");
this.length = length;
this.width = width;
}


public double getLength() { return length; }
public double getWidth() { return width; }


@Override
public double getArea() {
return length * width; // A = l * w
}


@Override
public double getPerimeter() {
return 2 * (length + width); // P = 2(l + w)
}


@Override
public int numberOfSides() {
return 4;
}
}
