package ru.stryapunin.geometry;

public class Rectangle extends Shape {
    private Point topLeft;
    private int width;
    private int height;

    public Rectangle(Point topLeft, int width, int height) {
        super("Прямоугольник");
        if (topLeft == null) {
            throw new IllegalArgumentException("Точка левого верхнего угла не может быть null");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Стороны прямоугольника должны быть больше нуля");
        }
        this.topLeft = topLeft.clone();
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return "Прямоугольник в точке " + topLeft + " со сторонами " + width + " и " + height;
    }
}
