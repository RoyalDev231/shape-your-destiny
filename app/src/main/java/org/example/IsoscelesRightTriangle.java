package org.example;

public class IsoscelesRightTriangle extends RightTriangle {
private final double leg;


public IsoscelesRightTriangle(double leg) {
super(leg, leg);
if (leg <= 0) throw new IllegalArgumentException("leg must be > 0");
this.leg = leg;
}


public double getLeg() { return leg; }
// Area/Perimeter are inherited via RightTriangle
}
