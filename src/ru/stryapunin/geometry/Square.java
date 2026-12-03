package ru.stryapunin.geometry;

public class Square extends Shape implements HasPolygonalChain {
    private Point topLeft;
    private int side;

    public Square(Point topLeft, int side) {
        super("Квадрат");
        if (topLeft == null) {
            throw new IllegalArgumentException("Точка левого верхнего угла не может быть null");
        }
        checkSide(side);
        this.topLeft = topLeft.clone();
        this.side = side;
    }

    public Square(int x, int y, int side) {
        this(new Point(x, y), side);
    }

    public int getSide() {
        return side;
    }

    // проверка та же, что и при создании
    public void setSide(int side) {
        checkSide(side);
        this.side = side;
    }

    public Point getTopLeft() {
        return topLeft.clone();
    }

    // сторона должна быть больше нуля, иначе ошибка
    private void checkSide(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException(
                    "Сторона квадрата должна быть больше нуля, а получено: " + side);
        }
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    // новая ломаная по 4 углам
    public PolygonalChain getPolygonalChain() {
        int x = topLeft.getX();
        int y = topLeft.getY();
        return new PolygonalChain(
                new Point(x, y),
                new Point(x + side, y),
                new Point(x + side, y + side),
                new Point(x, y + side));
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }
}
