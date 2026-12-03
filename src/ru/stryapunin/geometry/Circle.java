package ru.stryapunin.geometry;

public class Circle extends Shape {
    private Point center;
    private double radius;

    public Circle(Point center, double radius) {
        super("Круг");
        if (center == null) {
            throw new IllegalArgumentException("Центр круга не может быть null");
        }
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше нуля, а получено: " + radius);
        }
        this.center = center.clone();
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Круг с центром " + center + " и радиусом " + radius;
    }
}
