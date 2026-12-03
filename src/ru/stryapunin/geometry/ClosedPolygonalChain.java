package ru.stryapunin.geometry;

public class ClosedPolygonalChain extends PolygonalChain {

    public ClosedPolygonalChain(Point... points) {
        super(points);
    }

    @Override
    // длина обычной ломаной + последнее звено до первой точки
    public double getLength() {
        double length = super.getLength();
        if (getPointsCount() > 1) {
            Point first = getPoint(0);
            Point last = getPoint(getPointsCount() - 1);
            length += last.distanceTo(first);
        }
        return length;
    }

    @Override
    public String toString() {
        String text = "Замкнутая ломаная " + pointsToString();
        if (getPointsCount() > 0) {
            text += " -> " + getPoint(0);
        }
        return text;
    }
}
