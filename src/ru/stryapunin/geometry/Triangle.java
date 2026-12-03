package ru.stryapunin.geometry;

public class Triangle extends Shape implements HasPolygonalChain {
    private Point a;
    private Point b;
    private Point c;

    public Triangle(Point a, Point b, Point c) {
        super("Треугольник");
        if (a == null || b == null || c == null) {
            throw new IllegalArgumentException("Вершины треугольника не могут быть null");
        }
        this.a = a.clone();
        this.b = b.clone();
        this.c = c.clone();
        // площадь 0 - значит точки на одной прямой
        if (doubledArea() == 0) {
            throw new IllegalArgumentException("Три точки лежат на одной прямой - треугольника нет");
        }
    }

    // удвоенная площадь по координатам
    private int doubledArea() {
        return a.getX() * (b.getY() - c.getY())
                + b.getX() * (c.getY() - a.getY())
                + c.getX() * (a.getY() - b.getY());
    }

    @Override
    public double getArea() {
        return Math.abs(doubledArea()) / 2.0;
    }

    @Override
    public PolygonalChain getPolygonalChain() {
        return new ClosedPolygonalChain(a, b, c);
    }

    @Override
    public String toString() {
        return "Треугольник с вершинами " + a + ", " + b + ", " + c;
    }
}
