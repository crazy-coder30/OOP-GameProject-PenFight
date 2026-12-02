package com.penfight.model;

// fix vector can not override
public final class Vector2D {
  private static final Vector2D ZERO = new Vector2D(0, 0);
  private final double x;
  private final double y;

  public Vector2D(double x, double y) {
    this.x = x;
    this.y = y;
  }

  // convert into radian
  public static Vector2D fromAngle(double a) {
    return new Vector2D(Math.cos(a), Math.sin(a));
  }

  public double getX() {
    return x;
  }

  public double getY() {
    return y;
  }

  public Vector2D add(Vector2D other) {
    return new Vector2D(x + other.x, y + other.y);
  }

  public Vector2D substract(Vector2D other) {
    return new Vector2D(x - other.x, y - other.y);
  }

  public Vector2D scale(double k) {
    return new Vector2D(x * k, y * k);
  }

  public Vector2D dot(Vector2D other) {
    return new Vector2D(x * other.x, y * other.y);
  }

  // z component of the 3D cross product
  public Vector2D cross(Vector2D other) {
    return new Vector2D(x * other.y, y * other.x);
  }

  public Vector2D perpendicular() {
    return new Vector2D(-y, x);
  }

  public double length() {
    return Math.hypot(x, y);
  }

  public double distanceTo(Vector2D other) {
    return substract(other).length();
  }

  public double angle() {
    return Math.atan2(y, x);
  }

  public Vector2D normalize() {
    double length = length();
    return length < 1e-9 ? ZERO : new Vector2D(x / length, y / length);
  }

  @Override
  public String toString() {
    return String.format("(%.1f, %.1f)", x, y);
  }
}
