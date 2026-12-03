package ru.stryapunin.geometry;

import java.util.ArrayList;

public class PolygonalChain implements HasLength, HasPolygonalChain {
    private ArrayList<Point> points = new ArrayList<>();

    public PolygonalChain(Point... newPoints) {
        for (Point p : newPoints) {
            if (p == null) {
                throw new IllegalArgumentException("Точка ломаной не может быть null");
            }
            // храним копии, чтоб снаружи точки нельзя было поменять
            points.add(p.clone());
        }
    }

    public int getPointsCount() {
        return points.size();
    }

    public Point getPoint(int index) {
        return points.get(index).clone();
    }

    public void setPoint(int index, Point point) {
        if (point == null) {
            throw new IllegalArgumentException("Точка ломаной не может быть null");
        }
        points.set(index, point.clone());
    }

    @Override
    // длина = сумма всех звеньев
    public double getLength() {
        double length = 0;
        for (int i = 1; i < points.size(); i++) {
            length += points.get(i - 1).distanceTo(points.get(i));
        }
        return length;
    }

    @Override
    public PolygonalChain getPolygonalChain() {
        return this;
    }

    @Override
    // ломаные равны, если все точки совпадают
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PolygonalChain other = (PolygonalChain) o;
        return points.equals(other.points);
    }

    @Override
    public int hashCode() {
        return points.hashCode();
    }

    protected String pointsToString() {
        String result = "";
        for (int i = 0; i < points.size(); i++) {
            if (i > 0) {
                result += " -> ";
            }
            result += points.get(i);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Ломаная " + pointsToString();
    }
}
