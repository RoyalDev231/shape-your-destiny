package org.example;

public class RightTriangle extends Shape implements Polygon {
private final double legA; // ℓ
private final double legB; // w


public RightTriangle(double legA, double legB) {
if (legA <= 0 || legB <= 0) throw new IllegalArgumentException("legs must be > 0");
this.legA = legA;
this.legB = legB;
}


public double getLegA() { return legA; }
public double getLegB() { return legB; }


@Override
public double getArea() {
return 0.5 * legA * legB; // A = 1/2 * ℓ * w
}


@Override
public double getPerimeter() {
// P = ℓ + w + √(ℓ^2 + w^2)
return legA + legB + Math.hypot(legA, legB);
}


@Override
public int numberOfSides() {
return 3;
}
}