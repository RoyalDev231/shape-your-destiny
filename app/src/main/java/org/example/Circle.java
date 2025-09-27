package org.example;


public class Circle extends Shape {
private final double radius;


public Circle(double radius) {
if (radius <= 0) throw new IllegalArgumentException("radius must be > 0");
this.radius = radius;
}


public double getRadius() { return radius; }


@Override
public double getArea() {
return Math.PI * radius * radius; // A = πr^2
}


@Override
public double getPerimeter() {
return 2 * Math.PI * radius; // C = 2πr
}
}
