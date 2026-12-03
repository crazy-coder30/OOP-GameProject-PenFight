package com.penfight.model;

// The rectangular arena for pens
public class Table {

    public static final double DEFAULT_WIDTH = 1000;
    public static final double DEFAULT_HEIGHT = 560;

    private final double width;
    private final double height;

    public Table(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth()  { return width; }
    public double getHeight() { return height; }

}
