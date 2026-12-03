package ru.stryapunin.main;

// статические импорты для задачи 7.3
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

import ru.stryapunin.geometry.HasLength;
import ru.stryapunin.geometry.HasPolygonalChain;
import ru.stryapunin.geometry.Point;
import ru.stryapunin.geometry.PolygonalChain;

import java.util.ArrayList;

public class Methods {

    // сумма длин всех объектов
    public static double sumLength(HasLength... items) {
        double sum = 0;
        for (HasLength item : items) {
            sum += item.getLength();
        }
        return sum;
    }

    // склеиваем точки всех ломаных в одну
    public static PolygonalChain unite(HasPolygonalChain... items) {
        ArrayList<Point> all = new ArrayList<>();
        for (HasPolygonalChain item : items) {
            PolygonalChain chain = item.getPolygonalChain();
            for (int i = 0; i < chain.getPointsCount(); i++) {
                all.add(chain.getPoint(i));
            }
        }
        return new PolygonalChain(all.toArray(new Point[0]));
    }

    // x в степени y, числа приходят строками
    public static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    @Override
    public String toString() {
        return "Methods: набор методов из блока 2.5 и задачи 7.3";
    }
}
