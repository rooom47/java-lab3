package ru.stryapunin.geometry;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // у каждой фигуры своя площадь
    public abstract double getArea();

    @Override
    public String toString() {
        return name;
    }
}
