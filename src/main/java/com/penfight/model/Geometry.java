package com.penfight.model;

//  geometry helpers for capsule shaped pens
public final class Geometry {

  private static final double EPSILON = 1e-9;

  private Geometry() {
  }

  public record ClosestPoints(Vector2D pointA, Vector2D pointB, double distance) {
  }

  public static double clamp(double value, double min, double max) {
    return Math.max(min, Math.min(max, value));
  }

  // Point on segment a-b that is nearest to p
  public static Vector2D closestPointOnSegment(Vector2D p, Vector2D a, Vector2D b) {
    Vector2D ab = b.subtract(a);
    double lengthSquared = ab.dot(ab);
    if (lengthSquared < EPSILON) {
      return a;
    }
    double t = clamp(p.subtract(a).dot(ab) / lengthSquared, 0, 1);
    return a.add(ab.scale(t));
  }
}