package ru.stryapunin.geometry;

public class Line implements HasLength, HasPolygonalChain {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Начало и конец линии не могут быть null");
        }
        // копии, чтоб две линии не делили одну точку
        this.start = start.clone();
        this.end = end.clone();
    }

    public Line(int x1, int y1, int x2, int y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    public Point getStart() {
        return start.clone();
    }

    public Point getEnd() {
        return end.clone();
    }

    @Override
    public double getLength() {
        return start.distanceTo(end);
    }

    @Override
    public PolygonalChain getPolygonalChain() {
        return new PolygonalChain(start, end);
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
