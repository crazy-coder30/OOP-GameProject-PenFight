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

}
